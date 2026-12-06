package com.gigles.fpsbooster

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(28))
            setBackgroundColor(0xFF101820.toInt())
        }
        scroll.addView(page)
        setContentView(scroll)

        fun text(value: String, size: Float, color: Int, bold: Boolean = false) {
            page.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, Typeface.BOLD)
                setPadding(0, dp(8), 0, dp(8))
            })
        }

        fun action(label: String, onClick: () -> Unit) {
            page.addView(Button(this).apply {
                text = label
                isAllCaps = false
                setOnClickListener { onClick() }
            }, LinearLayout.LayoutParams(-1, dp(54)).apply {
                topMargin = dp(8)
                bottomMargin = dp(6)
            })
        }

        text("MINECRAFT FPS HELPER", 24f, 0xFF80CBC4.toInt(), true)
        text("Safe optimization guide • No root required", 14f, 0xFFE0E0E0.toInt())
        text("This app does not modify Minecraft files or force hidden performance settings. Use the checklist below to tune the game safely.", 15f, 0xFFFFFFFF.toInt())

        text("IN-GAME SETTINGS TO TRY", 18f, 0xFF80CBC4.toInt(), true)
        val tips = listOf(
            "• Set Render Distance lower (try 6–8 chunks).",
            "• Turn off Fancy Graphics and Fancy Leaves.",
            "• Turn off beautiful skies and smooth lighting if available.",
            "• Reduce simulation distance if your version offers it.",
            "• Keep the normal texture pack; avoid high-resolution packs.",
            "• Close background apps and let the phone cool before playing.",
            "• Keep some free storage and use the phone's normal performance mode."
        )
        tips.forEach { text(it, 15f, 0xFFFFFFFF.toInt()) }

        text("QUICK ACTIONS", 18f, 0xFF80CBC4.toInt(), true)
        action("Open Android app settings") {
            try {
                startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.parse("package:com.mojang.minecraftpe")))
            } catch (_: Exception) {
                Toast.makeText(this, "Minecraft app settings could not be opened.", Toast.LENGTH_SHORT).show()
            }
        }
        action("Open Android battery settings") {
            try { startActivity(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)) }
            catch (_: Exception) {
                Toast.makeText(this, "Battery settings unavailable.", Toast.LENGTH_SHORT).show()
            }
        }
        action("Check off-screen: close background apps") {
            Toast.makeText(this, "Close apps you are not using, then reopen Minecraft.", Toast.LENGTH_LONG).show()
        }

        text("IMPORTANT", 18f, 0xFFFFCC80.toInt(), true)
        text("Results depend on your device temperature, Minecraft version, world, and settings. This helper cannot guarantee an FPS increase or change Minecraft's rendering engine.", 14f, 0xFFE0E0E0.toInt())
        text("Minecraft is a trademark of Mojang. This is an independent community utility and is not affiliated with Mojang or Microsoft.", 12f, 0xFFB0BEC5.toInt())
    }
}
