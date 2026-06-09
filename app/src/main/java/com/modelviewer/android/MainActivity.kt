package com.modelviewer.android

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.modelviewer.android.databinding.ActivityMainBinding
import com.modelviewer.android.model.ModelItem
import com.modelviewer.android.view.ModelContainerView
import com.modelviewer.android.view.ModelPickerBottomSheet
import io.github.sceneview.node.ModelNode

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var modelCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.fabAdd.setOnClickListener {
            ModelPickerBottomSheet { model ->
                addModel(model)
            }.show(supportFragmentManager, "picker")
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun addModel(model: ModelItem) {
        binding.tvEmpty.visibility = View.GONE
        val container = ModelContainerView(this)
        binding.modelCanvas.addView(container)
        container.modelName.text = model.name
        container.post {
            val offset = modelCount * 40f
            container.x = offset
            container.y = offset
            modelCount++
        }

        // 3D model loading
        val modelInstance = container.sceneView.modelLoader
            .createModelInstance(model.assetPath)
        val modelNode = ModelNode(
            modelInstance = modelInstance,
            scaleToUnits = 1.0f
        )
        container.sceneView.addChildNode(modelNode)

        container.closeButton.setOnClickListener {
            container.sceneView.destroy()
            binding.modelCanvas.removeView(container)
        }

        // Interact / Done toggle
        container.interactButton.setOnClickListener {
            container.isInteractionMode = !container.isInteractionMode
            container.interactButton.text =
                if (container.isInteractionMode) "Done" else "Interact"
        }
    }
}