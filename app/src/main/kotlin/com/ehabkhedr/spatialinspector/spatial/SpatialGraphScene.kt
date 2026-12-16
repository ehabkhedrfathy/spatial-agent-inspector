package com.ehabkhedr.spatialinspector.spatial

import com.ehabkhedr.spatialinspector.model.AgentNode
import com.ehabkhedr.spatialinspector.model.AgentRole
import com.ehabkhedr.spatialinspector.model.AgentTraceSession
import com.ehabkhedr.spatialinspector.model.NodeStatus
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelComponent
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.ecs.resource.MeshResource
import com.pico.spatial.core.ecs.resource.PhysicallyBasedMaterial
import com.pico.spatial.core.math.Color4
import com.pico.spatial.core.math.Transform
import com.pico.spatial.core.math.Vector3

/**
 * PICO Spatial SDK ECS scene builder for Shared Space / Volumetric WindowContainer.
 * Maps each multi-agent AgentNode into a 3D ModelEntity arranged along a horizontal arc
 * with PBR materials color-coded by execution status.
 */
class SpatialGraphScene(private val session: AgentTraceSession) : Entity() {

    private val nodeEntities = mutableMapOf<String, ModelEntity>()

    fun buildGraphEntities(): Map<String, ModelEntity> {
        nodeEntities.clear()
        val count = session.nodes.size.coerceAtLeast(1)
        val spacingMeters = 0.28f
        val startX = -((count - 1) * spacingMeters) / 2f

        session.nodes.forEachIndexed { index, node ->
            val position = Vector3(
                x = startX + (index * spacingMeters),
                y = elevationForRole(node.role),
                z = -1.35f
            )

            val mesh = when (node.role) {
                AgentRole.PLANNER -> MeshResource.createSphere()
                AgentRole.WORKER -> MeshResource.createBox()
                AgentRole.VERIFIER, AgentRole.TOOL_GATE -> MeshResource.createCapsule()
            }

            val material = PhysicallyBasedMaterial().apply {
                baseColor = colorForStatus(node.status)
            }

            val entity = ModelEntity().apply {
                addComponent(ModelComponent(mesh = mesh, materials = listOf(material)))
                addComponent(
                    TransformComponent(
                        transform = Transform(
                            position = position,
                            scale = Vector3(0.12f, 0.12f, 0.12f)
                        )
                    )
                )
            }

            addChild(entity)
            nodeEntities[node.id] = entity
        }

        return nodeEntities
    }

    fun refreshNodeStatus(updatedNode: AgentNode) {
        val entity = nodeEntities[updatedNode.id] ?: return
        val modelComponent = entity.getComponent(ModelComponent::class.java) ?: return
        val updatedMaterial = PhysicallyBasedMaterial().apply {
            baseColor = colorForStatus(updatedNode.status)
        }
        modelComponent.materials = listOf(updatedMaterial)
    }

    private fun elevationForRole(role: AgentRole): Float = when (role) {
        AgentRole.PLANNER -> 0.18f
        AgentRole.WORKER -> 0.0f
        AgentRole.VERIFIER, AgentRole.TOOL_GATE -> -0.16f
    }

    private fun colorForStatus(status: NodeStatus): Color4 = when (status) {
        NodeStatus.COMPLETED -> Color4(0.18f, 0.78f, 0.45f, 1.0f)
        NodeStatus.RUNNING -> Color4(0.20f, 0.60f, 0.95f, 1.0f)
        NodeStatus.WAITING_APPROVAL -> Color4(0.96f, 0.72f, 0.15f, 1.0f)
        NodeStatus.FLAGGED -> Color4(0.92f, 0.26f, 0.22f, 1.0f)
        NodeStatus.REJECTED -> Color4(0.55f, 0.20f, 0.25f, 1.0f)
    }
}
