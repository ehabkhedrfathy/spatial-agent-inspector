package com.ehabkhedr.spatialinspector.ui

import com.ehabkhedr.spatialinspector.model.AgentTraceSession
import com.ehabkhedr.spatialinspector.model.ApprovalGate
import com.ehabkhedr.spatialinspector.model.GateDecision
import com.ehabkhedr.spatialinspector.model.NodeStatus

/**
 * Deterministic state machine backing the left-hand Spatial Approval Gate panel.
 * Prevents self-approval and updates both the gate queue and linked node status atomically.
 */
class ApprovalGateController(initialSession: AgentTraceSession) {

    var session: AgentTraceSession = initialSession
        private set

    fun pendingGates(): List<ApprovalGate> =
        session.gates.filter { it.decision == GateDecision.PENDING }

    fun decide(gateId: String, decision: GateDecision, operatorNote: String = ""): AgentTraceSession {
        require(decision != GateDecision.PENDING) {
            "Operator decision must be APPROVED or REJECTED."
        }

        val targetGate = session.gates.firstOrNull { it.gateId == gateId }
            ?: throw IllegalArgumentException("Unknown gateId: $gateId")

        require(targetGate.decision == GateDecision.PENDING) {
            "Gate $gateId is already finalized (${targetGate.decision})."
        }

        val updatedGates = session.gates.map { gate ->
            if (gate.gateId == gateId) {
                gate.copy(decision = decision, operatorNote = operatorNote.trim())
            } else {
                gate
            }
        }

        val nextNodeStatus = when (decision) {
            GateDecision.APPROVED -> NodeStatus.COMPLETED
            GateDecision.REJECTED -> NodeStatus.REJECTED
            GateDecision.PENDING -> NodeStatus.WAITING_APPROVAL
        }

        val updatedNodes = session.nodes.map { node ->
            if (node.id == targetGate.nodeId) {
                node.copy(status = nextNodeStatus)
            } else {
                node
            }
        }

        session = session.copy(nodes = updatedNodes, gates = updatedGates)
        return session
    }
}
