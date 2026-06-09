package com.modelviewer.android.view

import android.annotation.SuppressLint
import android.app.Dialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.modelviewer.android.adapter.ModelPickerAdapter
import com.modelviewer.android.data.Models
import com.modelviewer.android.databinding.BottomSheetModelsBinding
import com.modelviewer.android.model.ModelItem

class ModelPickerBottomSheet(
    private val onSelected: (ModelItem) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetModelsBinding? = null
    private val binding get() = _binding!!

    @SuppressLint("RestrictedApi")
    override fun setupDialog(
        dialog: Dialog,
        style: Int
    ) {
        super.setupDialog(dialog, style)

        _binding = BottomSheetModelsBinding.inflate(layoutInflater)

        dialog.setContentView(binding.root)

        binding.recyclerModels.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerModels.adapter =
            ModelPickerAdapter(
                Models.models
            ) { item ->

                dismiss()

                onSelected(item)
            }
    }
}