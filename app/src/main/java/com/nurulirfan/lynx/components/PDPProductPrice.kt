package com.nurulirfan.lynx.components

import android.content.Context
import androidx.compose.ui.platform.ComposeView
import com.lynx.tasm.behavior.LynxContext
import com.lynx.tasm.behavior.ui.view.UISimpleView
import com.nurulirfan.experiments.pdp.ProductPrice

class PDPProductPrice(context: LynxContext) : UISimpleView<ComposeView>(context) {
    override fun createView(context: Context): ComposeView {
        val composeView = ComposeView(context).apply {
            setContent {
                ProductPrice()
            }
        }

        return composeView
    }

    override fun onLayoutUpdated() {
        super.onLayoutUpdated()
        val paddingTop = mPaddingTop + mBorderTopWidth
        val paddingBottom = mPaddingBottom + mBorderBottomWidth
        val paddingLeft = mPaddingLeft + mBorderLeftWidth
        val paddingRight = mPaddingRight + mBorderRightWidth
        mView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom)
    }
}