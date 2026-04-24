package com.example.shualeduri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment


class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_input, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etIncome: EditText = view.findViewById(R.id.gt_ze_et_income)
        val etExpenses: EditText = view.findViewById(R.id.gt_ze_et_expenses)
        val btnSave: Button = view.findViewById(R.id.gt_ze_btn_save)

        btnSave.setOnClickListener {
            val incomeStr = etIncome.text.toString().trim()
            val expensesStr = etExpenses.text.toString().trim()
            var valid = true

            when {
                incomeStr.isEmpty() -> {
                    etIncome.setError("This field is required")
                    valid = false
                }
                incomeStr.toDoubleOrNull() == null -> {
                    etIncome.setError("Please enter a valid number")
                    valid = false
                }
                incomeStr.toDouble() < 0 -> {
                    etIncome.setError("Value cannot be negative")
                    valid = false
                }
                else -> etIncome.error = null
            }

            when {
                expensesStr.isEmpty() -> {
                    etExpenses.setError("This field is required")
                    valid = false
                }
                expensesStr.toDoubleOrNull() == null -> {
                    etExpenses.setError("Please enter a valid number")
                    valid = false
                }
                expensesStr.toDouble() < 0 -> {
                    etExpenses.setError("Value cannot be negative")
                    valid = false
                }
                else -> etExpenses.error = null
            }

            if (valid) {
                parentFragmentManager.setFragmentResult(
                    "wealth_data",
                    bundleOf(
                        "income" to incomeStr.toDouble(),
                        "expenses" to expensesStr.toDouble()
                    )
                )
            }
        }
    }
}
