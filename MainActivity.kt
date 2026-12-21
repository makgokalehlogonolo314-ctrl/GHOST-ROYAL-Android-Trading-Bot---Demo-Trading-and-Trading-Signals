package com.ghostroyal.tradingbot

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var demoBalance = 10000.0
    private lateinit var balanceText: TextView
    private lateinit var signalText: TextView
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 80, 50, 50)
        }

        val titleText = TextView(this).apply {
            text = "👻 GHOST ROYAL\nDemo Trading Bot"
            textSize = 26f
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }

        balanceText = TextView(this).apply {
            text = "Demo Balance: $${demoBalance}"
            textSize = 20f
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }

        signalText = TextView(this).apply {
            text = "Signal: Waiting..."
            textSize = 20f
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }

        resultText = TextView(this).apply {
            text = "DEMO ONLY - No real money"
            textSize = 16f
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }

        val signalButton = Button(this).apply {
            text = "GENERATE SIGNAL"
            setOnClickListener { generateSignal() }
        }

        val buyButton = Button(this).apply {
            text = "DEMO BUY"
            setOnClickListener { demoTrade(true) }
        }

        val sellButton = Button(this).apply {
            text = "DEMO SELL"
            setOnClickListener { demoTrade(false) }
        }

        layout.addView(titleText)
        layout.addView(balanceText)
        layout.addView(signalText)
        layout.addView(resultText)
        layout.addView(signalButton)
        layout.addView(buyButton)
        layout.addView(sellButton)

        setContentView(layout)
    }

    private fun generateSignal() {
        val pairs = listOf("EUR/USD", "GBP/USD", "USD/JPY", "XAU/USD", "BTC/USD")
        val pair = pairs.random()
        val action = if (Random.nextBoolean()) "BUY" else "SELL"
        signalText.text = "Signal: $action $pair"
        resultText.text = "Signal generated. Demo only."
    }

    private fun demoTrade(isBuy: Boolean) {
        val profit = Random.nextDouble(-50.0, 100.0)
        demoBalance += profit
        balanceText.text = "Demo Balance: $${String.format("%.2f", demoBalance)}"
        val type = if (isBuy) "BUY" else "SELL"
        if (profit >= 0) {
            resultText.text = "DEMO $type WIN +$${String.format("%.2f", profit)}"
        } else {
            resultText.text = "DEMO $type LOSS $${String.format("%.2f", profit)}"
        }
    }
}