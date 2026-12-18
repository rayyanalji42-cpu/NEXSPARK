
package com.nexspark.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 16, 30)
    private val purple = Color.rgb(137, 99, 255)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "NEXSPARK"
            textSize = 30f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "Turn ideas into action."
            textSize = 15f
            setTextColor(Color.LTGRAY)
        }
        layout.addView(subtitle)

        addSpace(layout, 35)

        val heading = TextView(this).apply {
            text = "What's your next big goal?"
            textSize = 23f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
        }
        layout.addView(heading)

        addSpace(layout, 15)

        val goalInput = EditText(this).apply {
            hint = "Enter something you want to achieve..."
            setHintTextColor(Color.GRAY)
            setTextColor(white)
            textSize = 15f
            setPadding(16, 14, 16, 14)
            setBackgroundColor(Color.rgb(35, 39, 58))
        }
        layout.addView(goalInput)

        addSpace(layout, 14)

        val result = TextView(this).apply {
            text = "Your next step will appear here."
            textSize = 16f
            setTextColor(white)
            setPadding(18, 22, 18, 22)
            setBackgroundColor(Color.rgb(35, 39, 58))
        }
        layout.addView(result)

        addSpace(layout, 14)

        val button = Button(this).apply {
            text = "FIND MY NEXT STEP"
            setTextColor(white)
            setBackgroundColor(purple)
            setOnClickListener {
                val goal = goalInput.text.toString().trim()

                result.text = if (goal.isEmpty()) {
                    "Please enter a goal first."
                } else {
                    "YOUR GOAL\n\n$goal\n\nFIRST STEP\n\nBreak your goal into three small actions. Start by identifying the easiest action you can complete."
                }
            }
        }
        layout.addView(button)

        addSpace(layout, 35)

        val footer = TextView(this).apply {
            text = "YOUR JOURNEY STARTS HERE"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }
        layout.addView(footer)

        setContentView(layout)
    }

    private fun addSpace(layout: LinearLayout, height: Int) {
        layout.addView(android.view.View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1,
                height
            )
        })
    }
}
