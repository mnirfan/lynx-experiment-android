package com.nurulirfan.experiments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.internal.ContextUtils.getActivity
import com.lynx.tasm.LynxBooleanOption
import com.lynx.tasm.LynxView
import com.lynx.tasm.LynxViewBuilder
import com.nurulirfan.experiments.helpers.LynxTemplateProvider
import com.nurulirfan.experiments.helpers.MyTemplateResourceFetcher

class LynxNetworkBundle : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val url = intent.getStringExtra(INTENT_EXTRA_URL)

        val lynxView = buildLynxView()
        setContentView(lynxView)
        if (url.isNullOrEmpty()) {
            println("url is empty or null");
            return;
        }

        val statusBarHeight = resources.getDimensionPixelSize(
            resources.getIdentifier("status_bar_height", "dimen", "android")
        ) / resources.getDisplayMetrics().density

        val globalProps = mapOf(
            "status_bar_height" to statusBarHeight,
        )
        lynxView.updateGlobalProps(globalProps)
        lynxView.renderTemplateUrl(url, "");
    }

    private fun buildLynxView(): LynxView {
        val viewBuilder = LynxViewBuilder()
        viewBuilder.setTemplateResourceFetcher(MyTemplateResourceFetcher())
        viewBuilder.setEnableGenericResourceFetcher(LynxBooleanOption.TRUE)
        viewBuilder.setTemplateProvider(LynxTemplateProvider(this))
        return viewBuilder.build(this)
    }

    companion object {
        private const val INTENT_EXTRA_URL = "url"

        fun start(context: Context, url: String) {
            val intent = Intent(context, LynxNetworkBundle::class.java)
            intent.putExtra(INTENT_EXTRA_URL, url)
            context.startActivity(intent)
        }

    }
}