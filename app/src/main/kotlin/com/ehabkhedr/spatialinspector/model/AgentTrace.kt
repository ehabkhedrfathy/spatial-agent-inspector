package com.ehabkhedr.spatialinspector.model

enum class AgentRole {
    PLANNER,
    WORKER,
    VERIFIER,
    TOOL_GATE
}

enum class NodeStatus {
    COMPLETED,
    RUNNING,
    WAITING_APPROVAL,
    FLAGGED,
    REJECTED
}

enum class RiskLevel {
    LOW,
    MEDIUM,
    HIGH
}

enum class GateDecision {
    PENDING,
    APPROVED,
    REJECTED
}

data class AgentNode(
    val id: String,
    val label: String,
    val role: AgentRole,
    val status: NodeStatus,
    val summary: String
)

data class ToolEdge(
    val fromNodeId: String,
    val toNodeId: String,
    val toolName: String,
    val riskLevel: RiskLevel,
    val payloadPreview: String
)

data class ApprovalGate(
    val gateId: String,
    val nodeId: String,
    val toolName: String,
    val riskLevel: RiskLevel,
    val policyRule: String,
    val decision: GateDecision = GateDecision.PENDING,
    val operatorNote: String = ""
)

data class AgentTraceSession(
    val sessionId: String,
    val title: String,
    val createdAt: String,
    val nodes: List<AgentNode>,
    val edges: List<ToolEdge>,
    val gates: List<ApprovalGate>
)
