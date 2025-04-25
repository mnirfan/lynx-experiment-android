package com.nurulirfan.lynx.accessibilityelements

import android.content.Context
import android.view.View
import android.view.accessibility.AccessibilityNodeInfo
import com.lynx.tasm.behavior.LynxContext
import com.lynx.tasm.behavior.LynxProp
import com.lynx.tasm.behavior.ui.view.AndroidView
import com.lynx.tasm.behavior.ui.view.UISimpleView

data class ButtonState(
    val isDisabled: Boolean,
    val text: String,
)

class Button(context: LynxContext) : UISimpleView<AndroidView>(context) {
    override fun createView(context: Context?): AndroidView {
        return AndroidView(context).apply {
            isClickable = true
            isFocusable = true
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES
            tag = ButtonState(false, "")

            setOnClickListener {
                val state = tag as? ButtonState ?: ButtonState(false, "")

                if (state.isDisabled) {
                    return@setOnClickListener
                }
            }

            // Assign correct accessibility role
            setAccessibilityDelegate(object : View.AccessibilityDelegate() {
                override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(host, info)
                    val state = tag as? ButtonState ?: ButtonState(false, "")
                    info.className = "android.widget.Button" // Screen readers recognize it as a button
                    info.isClickable = !state.isDisabled
                    info.isEnabled = !state.isDisabled
                    info.text = (tag as? ButtonState)?.text ?: ""
                }
            })
        }
    }

    @LynxProp(name = "disabled")
    fun setDisabled(value: Boolean) {
        val state = mView.tag as? ButtonState ?: ButtonState(false, "")
        mView.tag = state.copy(isDisabled = value)
    }

    @LynxProp(name = "text")
    fun setText(value: String) {
        val state = mView.tag as? ButtonState ?: ButtonState(false, "")
        mView.tag = state.copy(text = value)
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