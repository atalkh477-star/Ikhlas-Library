
package com.ikhlas.library

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val green = Color.rgb(24, 105, 65)
    private val white = Color.WHITE
    private val dark = Color.rgb(35, 48, 40)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = green
        window.navigationBarColor = green

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(Color.rgb(245, 248, 245))

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(22), dp(18), dp(25))
        }

        scroll.addView(root)

        // Header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(30), dp(18), dp(30))
            background = rounded(green, 22)
        }

        header.addView(makeText("📚", 48, white, true))
        header.addView(makeText("Ikhlas Library", 27, white, true))
        header.addView(makeText("اخلاص کتابتون", 20, white, true))
        header.addView(
            makeText("Your Offline Learning Library", 13, white, false)
        )

        root.addView(header, params(bottom = 20))

        // Welcome
        root.addView(
            makeText(
                "زده کړې په اسانه، هر وخت او هر ځای",
                18, dark, true
            ),
            params(bottom = 8)
        )

        root.addView(
            makeText(
                "د نرسنګ د لومړي سمسټر درسي کتابتون",
                14, dark, false
            ),
            params(bottom = 18)
        )

        // Subjects
        val subjects = listOf(
            "Anatomy 1" to "د بدن جوړښت او هډوکي",
            "Microbiology 1" to "مایکروبیولوژي",
            "Nursing Fundamentals 1" to "د نرسنګ بنسټونه",
            "Community Health 1" to "د ټولنې روغتیا",
            "Applications 1" to "نرسنګ غوښتنلیکونه",
            "Islamic Studies 1" to "اسلامي زده کړې"
        )

        subjects.forEach { (english, pashto) ->

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(17), dp(16), dp(17), dp(16))
                background = rounded(white, 15)
                elevation = dp(3).toFloat()
            }

            card.addView(
                makeText(english, 17, green, true)
            )

            card.addView(
                makeText(pashto, 14, dark, false),
                params(top = 5)
            )

            card.setOnClickListener {
                Toast.makeText(
                    this,
                    "$english - ژر به فعال شي",
                    Toast.LENGTH_SHORT
                ).show()
            }

            root.addView(card, params(bottom = 12))
        }

        // Footer
        val footer = makeText(
            "ترتیب کوونکی: Ikhlas Library",
            12, green, true
        )

        footer.gravity = Gravity.CENTER

        root.addView(footer, params(top = 20))

        setContentView(scroll)
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean
    ): TextView {

        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER

            if (bold) {
                setTypeface(null, Typeface.BOLD)
            }
        }
    }

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {

        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun params(
        top: Int = 0,
        bottom: Int = 0
    ): LinearLayout.LayoutParams {

        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(0, dp(top), 0, dp(bottom))
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density + 0.5f).toInt()
    }
}
