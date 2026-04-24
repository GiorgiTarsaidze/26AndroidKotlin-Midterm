package com.example.shualeduri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment


class AnalyticsFragment : Fragment() {

    private val wealthManager = WealthManager()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_analytics, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emptyState: View = view.findViewById(R.id.gt_ze_empty_state)
        val dataContainer: View = view.findViewById(R.id.gt_ze_data_container)
        val tvNetBalance: TextView = view.findViewById(R.id.gt_ze_tv_net_balance)
        val tvFinalSavings: TextView = view.findViewById(R.id.gt_ze_tv_final_savings)
        val tvIncomeDisplay: TextView = view.findViewById(R.id.gt_ze_tv_income_display)
        val tvExpensesDisplay: TextView = view.findViewById(R.id.gt_ze_tv_expenses_display)
        val tvFormulaDetail: TextView = view.findViewById(R.id.gt_ze_tv_formula_detail)
        val tvFormulaResult: TextView = view.findViewById(R.id.gt_ze_tv_formula_result)
        val tvRatio: TextView = view.findViewById(R.id.gt_ze_tv_ratio)
        val tvIncomeProgressLabel: TextView = view.findViewById(R.id.gt_ze_tv_income_progress_label)
        val tvExpensesProgressLabel: TextView = view.findViewById(R.id.gt_ze_tv_expenses_progress_label)
        val progressIncome: ProgressBar = view.findViewById(R.id.gt_ze_progress_income)
        val progressExpenses: ProgressBar = view.findViewById(R.id.gt_ze_progress_expenses)

        emptyState.visibility = View.VISIBLE
        dataContainer.visibility = View.GONE

        parentFragmentManager.setFragmentResultListener("wealth_data", viewLifecycleOwner) { _, bundle ->
            val income = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")

            val netBalance = wealthManager.calculateNetBalance(income, expenses)
            val finalSavings = wealthManager.calculateFinalSavings(income, expenses, wealthManager.K)

            tvNetBalance.text = "₾%.2f".format(netBalance)
            tvFinalSavings.text = "₾%.2f".format(finalSavings)
            tvIncomeDisplay.text = "₾%.2f".format(income)
            tvExpensesDisplay.text = "₾%.2f".format(expenses)
            tvIncomeProgressLabel.text = "₾%.2f".format(income)
            tvExpensesProgressLabel.text = "₾%.2f".format(expenses)
            tvFormulaDetail.text = "(%.2f − %.2f) × %.4f".format(income, expenses, wealthManager.K)
            tvFormulaResult.text = "₾%.2f".format(finalSavings)

            if (income > 0) {
                val expenseRatio = ((expenses / income) * 100).toInt().coerceIn(0, 100)
                val savingsRatio = ((netBalance / income) * 100).coerceAtLeast(0.0)
                progressIncome.progress = 100
                progressExpenses.progress = expenseRatio
                tvRatio.text = "%.1f%%".format(savingsRatio)
            } else {
                progressIncome.progress = 0
                progressExpenses.progress = 0
                tvRatio.text = "0.0%"
            }

            emptyState.visibility = View.GONE
            dataContainer.visibility = View.VISIBLE
        }
    }
}
