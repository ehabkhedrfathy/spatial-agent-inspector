package com.ehabkhedr.spatialinspector.data

import com.ehabkhedr.spatialinspector.model.AgentNode
import com.ehabkhedr.spatialinspector.model.AgentRole
import com.ehabkhedr.spatialinspector.model.AgentTraceSession
import com.ehabkhedr.spatialinspector.model.ApprovalGate
import com.ehabkhedr.spatialinspector.model.GateDecision
import com.ehabkhedr.spatialinspector.model.NodeStatus
import com.ehabkhedr.spatialinspector.model.RiskLevel
import com.ehabkhedr.spatialinspector.model.ToolEdge
import org.json.JSONObject

/**
 * Parses synthetic multi-agent trace JSON payloads into strongly typed domain models
 * and validates that every edge and approval gate references a known node.
 */
object TraceLoader {

    fun parse(rawJson: String): AgentTraceSession {
        val root = JSONObject(rawJson)

        val nodesArray = root.getJSONArray("nodes")
        val nodes = buildList(nodesArray.length()) {
            for (i in 0 until nodesArray.length()) {
                val obj = nodesArray.getJSONObject(i)
                add(
                    AgentNode(
                        id = obj.getString("id"),
                        label = obj.getString("label"),
                        role = AgentRole.valueOf(obj.getString("role")),
                        status = NodeStatus.valueOf(obj.getString("status")),
                        summary = obj.getString("summary")
                    )
                )
            }
        }

        val knownNodeIds = nodes.map { it.id }.toSet()

        val edgesArray = root.getJSONArray("edges")
        val edges = buildList(edgesArray.length()) {
            for (i in 0 until edgesArray.length()) {
                val obj = edgesArray.getJSONObject(i)
                val fromId = obj.getString("fromNodeId")
                val toId = obj.getString("toNodeId")
                require(fromId in knownNodeIds && toId in knownNodeIds) {
                    "Edge references unknown node: $fromId -> $toId"
                }
                add(
                    ToolEdge(
                        fromNodeId = fromId,
                        toNodeId = toId,
                        toolName = obj.getString("toolName"),
                        riskLevel = RiskLevel.valueOf(obj.getString("riskLevel")),
                        payloadPreview = obj.getString("payloadPreview")
                    )
                )
            }
        }

        val gatesArray = root.getJSONArray("gates")
        val gates = buildList(gatesArray.length()) {
            for (i in 0 until gatesArray.length()) {
                val obj = gatesArray.getJSONObject(i)
                val nodeId = obj.getString("nodeId")
                require(nodeId in knownNodeIds) {
                    "Approval gate references unknown node: $nodeId"
                }
                add(
                    ApprovalGate(
                        gateId = obj.getString("gateId"),
                        nodeId = nodeId,
                        toolName = obj.getString("toolName"),
                        riskLevel = RiskLevel.valueOf(obj.getString("riskLevel")),
                        policyRule = obj.getString("policyRule"),
                        decision = GateDecision.valueOf(obj.optString("decision", "PENDING"))
                    )
                )
            }
        }

        return AgentTraceSession(
            sessionId = root.getString("sessionId"),
            title = root.getString("title"),
            createdAt = root.getString("createdAt"),
            nodes = nodes,
            edges = edges,
            gates = gates
        )
    }
}
