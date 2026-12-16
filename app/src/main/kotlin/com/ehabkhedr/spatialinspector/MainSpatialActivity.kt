package com.ehabkhedr.spatialinspector

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ehabkhedr.spatialinspector.data.TraceLoader
import com.ehabkhedr.spatialinspector.model.GateDecision
import com.ehabkhedr.spatialinspector.spatial.SpatialGraphScene
import com.ehabkhedr.spatialinspector.ui.ApprovalGateController

/**
 * Entry Activity for PICO OS 6 Shared Space.
 * Loads the synthetic multi-agent trace fixture, initializes the deterministic
 * ApprovalGateController, and prepares the PICO Spatial SDK ECS SpatialGraphScene.
 */
class MainSpatialActivity : AppCompatActivity() {

    private lateinit var gateController: ApprovalGateController
    private lateinit var spatialGraphScene: SpatialGraphScene

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rawJson = assets.open("synthetic_trace_01.json")
            .bufferedReader()
            .use { it.readText() }

        val session = TraceLoader.parse(rawJson)
        gateController = ApprovalGateController(session)
        spatialGraphScene = SpatialGraphScene(session)

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val header = TextView(this).apply {
            textSize = 22f
            text = "Spatial Agent Inspector — ${session.title}"
        }

        val summary = TextView(this).apply {
            textSize = 15f
            text = buildString {
                appendLine("Session: ${session.sessionId}")
                appendLine("Nodes: ${session.nodes.size} | Tool Edges: ${session.edges.size}")
                appendLine("Pending Approval Gates: ${gateController.pendingGates().size}")
                gateController.pendingGates().forEach { gate ->
                    appendLine("• [${gate.riskLevel}] ${gate.toolName} — ${gate.policyRule}")
                }
            }
        }

        container.addView(header)
        container.addView(summary)
        setContentView(container)
    }

    fun onOperatorGateDecision(gateId: String, decision: GateDecision, note: String = "") {
        val updatedSession = gateController.decide(gateId, decision, note)
        updatedSession.nodes.forEach { spatialGraphScene.refreshNodeStatus(it) }
    }
}
