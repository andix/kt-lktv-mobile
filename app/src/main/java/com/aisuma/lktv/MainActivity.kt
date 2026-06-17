package com.aisuma.lktv

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import androidx.fragment.app.FragmentActivity
import com.aisuma.lktv.databinding.ActivityMainBinding

class MainActivity : FragmentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etUrl.setText(DEFAULT_URL)

        // Navigate to WebView when pressing Enter/D-pad Center on the URL field
        binding.etUrl.setOnEditorActionListener { _, actionId, event ->
            val isDoneAction = actionId == EditorInfo.IME_ACTION_GO ||
                    actionId == EditorInfo.IME_ACTION_DONE
            val isEnterKey = event?.keyCode == KeyEvent.KEYCODE_ENTER &&
                    event.action == KeyEvent.ACTION_DOWN
            if (isDoneAction || isEnterKey) {
                navigateToUrl()
                true
            } else {
                false
            }
        }

        binding.btnGo.setOnClickListener { navigateToUrl() }

        // Focus on URL input at start
        binding.etUrl.requestFocus()
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER) {
            if (binding.etUrl.hasFocus()) {
                navigateToUrl()
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    private fun navigateToUrl() {
        val url = binding.etUrl.text.toString().trim().let {
            if (it.isEmpty()) DEFAULT_URL
            else if (!it.startsWith("http://") && !it.startsWith("https://")) "https://$it"
            else it
        }
        val intent = Intent(this, WebViewActivity::class.java).apply {
            putExtra(WebViewActivity.EXTRA_URL, url)
        }
        startActivity(intent)
    }

    companion object {
        const val DEFAULT_URL = "https://tv3.nontondrama.my/"
    }
}
