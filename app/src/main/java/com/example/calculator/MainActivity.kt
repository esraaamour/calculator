package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.math.BigDecimal
import java.math.MathContext

// Esraa Amour - Calculator App
class MainActivity : ComponentActivity() {

    private lateinit var preText: TextView      // Shows the previous operation
    private lateinit var resultText: TextView   // Shows the current number or result

    private var input = ""                        // Number currently displayed
    private var firstNumber: BigDecimal? = null   // First operand of the operation
    private var operator: String? = null          // Selected operator
    private var isNewInput = false                // True if the next digit starts a new number

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        preText = findViewById(R.id.textView_prev)
        resultText = findViewById(R.id.textView_results)

        // Number buttons
        val numberButtons = listOf(
            R.id.zero_btn, R.id.numOne_btn, R.id.numberTwo_btn,
            R.id.numberThree_btn, R.id.numberFour_btn, R.id.numberFive_btn,
            R.id.numberSix_btn, R.id.numberSeven_btn, R.id.numberEight_btn,
            R.id.numberNine_btn
        )

        for (id in numberButtons) {
            val button = findViewById<Button>(id)
            button.setOnClickListener { appendDigit(button.text.toString()) }
        }

        // Operator buttons
        val operatorButtons = listOf(
            R.id.addition_btn, R.id.subtraction_btn,
            R.id.multiplication_btn, R.id.division_btn
        )

        for (id in operatorButtons) {
            val button = findViewById<Button>(id)
            button.setOnClickListener { chooseOperator(button.text.toString()) }
        }

        // Other buttons
        findViewById<Button>(R.id.dot_btn).setOnClickListener { appendDot() }
        findViewById<Button>(R.id.equals_btn).setOnClickListener { showResult() }
        findViewById<Button>(R.id.delete_btn).setOnClickListener { deleteLast() }
        findViewById<Button>(R.id.clear_btn).setOnClickListener { clearAll() }
    }

    // Clears the old number before typing a new one
    private fun startNewInputNeeded() {
        if (isNewInput) {
            input = ""
            isNewInput = false
            if (operator == null) preText.text = ""
        }
    }

    // Adds a digit and replaces a leading zero
    private fun appendDigit(digit: String) {
        startNewInputNeeded()
        input = if (input == "0") digit else input + digit
        resultText.text = input
    }

    // Adds a decimal point, only once per number
    private fun appendDot() {
        startNewInputNeeded()
        if ("." !in input) {
            input = if (input.isEmpty()) "0." else "$input."
            resultText.text = input
        }
    }

    // Saves the operator and calculates chained operations
    private fun chooseOperator(newOperator: String) {
        val number = input.toBigDecimalOrNull()

        if (firstNumber == null) {
            firstNumber = number ?: return
        } else if (!isNewInput && number != null) {
            val result = calculate(number) ?: return
            firstNumber = result
            input = format(result)
            resultText.text = input
        }

        operator = newOperator
        isNewInput = true
        preText.text = "${format(firstNumber!!)} $newOperator"
    }

    // Calculates and displays the final result
    private fun showResult() {
        val first = firstNumber ?: return
        val second = input.toBigDecimalOrNull() ?: return
        if (isNewInput) return

        val op = operator
        val result = calculate(second) ?: return

        preText.text = "${format(first)} $op ${format(second)} ="
        input = format(result)
        resultText.text = input

        firstNumber = null
        operator = null
        isNewInput = true
    }

    // Performs the math and handles division by zero
    private fun calculate(second: BigDecimal): BigDecimal? {
        val first = firstNumber ?: return null
        val context = MathContext.DECIMAL64

        if (operator == "/" && second.signum() == 0) {
            clearAll()
            input = "Error"
            resultText.text = input
            isNewInput = true
            return null
        }

        return when (operator) {
            "+" -> first.add(second, context)
            "-" -> first.subtract(second, context)
            "*" -> first.multiply(second, context)
            "/" -> first.divide(second, context)
            else -> null
        }
    }

    // Removes trailing zeros and scientific notation
    private fun format(number: BigDecimal): String =
        number.stripTrailingZeros().toPlainString()

    // Deletes the last digit, or the whole result
    private fun deleteLast() {
        input = if (isNewInput) "" else input.dropLast(1)
        isNewInput = false
        if (operator == null && input.isEmpty()) preText.text = ""
        resultText.text = input
    }

    // Resets the calculator
    private fun clearAll() {
        input = ""
        firstNumber = null
        operator = null
        isNewInput = false
        preText.text = ""
        resultText.text = ""
    }
}