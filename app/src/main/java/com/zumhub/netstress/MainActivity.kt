package com.zumhub.netstress

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {

    private val executor = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())

    private lateinit var urlInput: EditText
    private lateinit var runButton: Button
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val padding = (16 * resources.displayMetrics.density).toInt()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val title = TextView(this).apply {
            text = getString(R.string.app_name)
            textSize = 24f
        }

        urlInput = EditText(this).apply {
            hint = getString(R.string.url_hint)
            setText("https://www.google.com")
        }

        runButton = Button(this).apply {
            text = getString(R.string.run_test)
            setOnClickListener { runTest() }
        }

        resultText = TextView(this).apply {
            text = getString(R.string.result_idle)
        }

        layout.addView(title)
        layout.addView(urlInput)
        layout.addView(runButton)
        layout.addView(resultText)

        setContentView(layout)
    }

    private fun runTest() {
        val rawUrl = urlInput.text.toString().trim()
        if (rawUrl.isEmpty()) {
            resultText.text = getString(R.string.result_empty_url)
            return
        }

        runButton.isEnabled = false
        resultText.text = getString(R.string.result_running)

        executor.execute {
            var message: String
            try {
                val url = if (rawUrl.startsWith("http")) rawUrl else "https://$rawUrl"
                val start = System.nanoTime()
                val connection = (URL(url).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 10_000
                    readTimeout = 10_000
                }
                val code = connection.responseCode
                connection.disconnect()
                val elapsedMs = (System.nanoTime() - start) / 1_000_000

                message = getString(R.string.result_ok, code, elapsedMs)
            } catch (e: Exception) {
                message = getString(R.string.result_error, e.message ?: "unknown error")
            }

            mainHandler.post {
                resultText.text = message
                runButton.isEnabled = true
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdownNow()
    }
}
