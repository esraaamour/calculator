package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.math.BigDecimal
import java.math.MathContext
import kotlin.text.format

class MainActivity : ComponentActivity() {

    private lateinit var preText: TextView
    private lateinit var resultText: TextView

    private var input = ""
    private var firstNumber: BigDecimal? = null
    private var operator: String? = null
    private var isNewInput = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Esraa Amour - Calculator App

        preText= findViewById<TextView>(R.id.textView_prev)
        resultText = findViewById<TextView>(R.id.textView_results)

        var numberButtons = listOf(
            R.id.zero_btn,R.id.numOne_btn,R.id.numberTwo_btn,
            R.id.numberThree_btn,R.id.numberFour_btn,R.id.numberFive_btn,
            R.id.numberSix_btn,R.id.numberSeven_btn,R.id.numberEight_btn,
            R.id.numberNine_btn
        )

        for(number in numberButtons){
            val button = findViewById<Button>(number)
            button.setOnClickListener {
                appendDigit(button.text.toString())
            }
            val operatorButtons = listOf(
                R.id.addition_btn, R.id.subtraction_btn,
                R.id.multiplication_btn, R.id.division_btn
            )

            for (id in operatorButtons) {
                val button = findViewById<Button>(id)
                button.setOnClickListener { chooseOperator(button.text.toString()) }
            }

            findViewById<Button>(R.id.dot_btn).setOnClickListener { appendDot() }
            findViewById<Button>(R.id.equals_btn).setOnClickListener { showResult() }
            findViewById<Button>(R.id.delete_btn).setOnClickListener { deleteLast() }
            findViewById<Button>(R.id.clear_btn).setOnClickListener { clearAll() }




        }






}
    private fun startNewInputNeeded(){
        if(isNewInput){
            input = ""
            isNewInput = false
            if(operator == null) preText.text = ""
        }
    }


    private fun appendDigit(digit: String){
        startNewInputNeeded()
        input = if (input == "0") digit else input + digit
        resultText.text = input
    }

    private fun appendDot(){
        startNewInputNeeded()
        if("." !in input){
            input = if (input.isEmpty()) "0." else "$input."
            resultText.text = input
        }
    }

    private fun chooseOperator(newOperator:String){
        val number = input.toBigDecimalOrNull()

        if(firstNumber == null) {
            firstNumber = number ?: return
        }else if(!isNewInput && number != null){
                val result = calculate(number)?:return
                firstNumber = result
                input = format(result)
                firstNumber = result
                input.format(result)
                resultText.text = input

            }

            operator = newOperator
            isNewInput = true
            preText.text= " ${format(firstNumber!!)} $newOperator"
        } // End chooseOperator fun

    private fun showResult(){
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
    } // End showResult fun

    private fun calculate(second: BigDecimal): BigDecimal?{
        val first = firstNumber?: return null
        val context = MathContext.DECIMAL64

        if(operator == "/" && second.signum() == 0){
            clearAll()
            input = "Error"
            resultText.text = input
            isNewInput = true
            return null

        } // End of if statement

        return when(operator){
            "+" -> first.add(second, context)
            "-" -> first.subtract(second , context)
            "*" -> first.multiply(second,context)
            "/" -> first.divide(second, context)
            else -> null
        }
    }


    private fun format(number: BigDecimal):String =
            number.stripTrailingZeros().toPlainString()

    private fun deleteLast(){
        input = if(isNewInput) "" else input.dropLast(1)
        isNewInput = false
        if(operator == null && input.isEmpty()) preText.text = ""
        resultText.text = input
    } // deleteLast fun

    private fun clearAll(){
        input = ""
        firstNumber = null
        operator = null
        isNewInput = false
        preText.text = ""
        resultText.text = ""
    } // End clearAll fun










}