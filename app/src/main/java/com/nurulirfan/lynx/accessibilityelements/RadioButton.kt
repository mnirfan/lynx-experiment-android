package com.nurulirfan.lynx.accessibilityelements

import android.content.Context
import android.view.View
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.lynx.tasm.behavior.LynxContext
import com.lynx.tasm.behavior.LynxProp
import com.lynx.tasm.behavior.ui.view.AndroidView
import com.lynx.tasm.event.LynxCustomEvent
import com.lynx.tasm.behavior.ui.view.UISimpleView

class RadioButton(context: LynxContext) : UISimpleView<AndroidView>(context) {
    var mText: String = ""
    var mChecked: Boolean = false
    var mDisabled: Boolean = false

    override fun createView(context: Context?): AndroidView {
        return AndroidView(context).apply {
            isClickable = true
            isFocusable = true
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES

            setOnClickListener {
                if (mDisabled) {
                    return@setOnClickListener
                }

                val isSelected = !mChecked
                sendAccessibilityEvent(AccessibilityEvent.TYPE_VIEW_SELECTED)

                emitEvent("change", mapOf("checked" to isSelected))
            }

            // Assign the correct accessibility information
            setAccessibilityDelegate(object : View.AccessibilityDelegate() {
                override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(host, info)
                    info.className = "android.widget.RadioButton" // Screen readers recognize it as a radio button
                    info.isEnabled = !mDisabled
                    info.isCheckable = true
                    info.isChecked = mChecked
                    info.text = mText
                }
            })
        }
    }

    private fun emitEvent(name: String, value: Map<String, Any>?) {
        val detail = LynxCustomEvent(sign, name)
        value?.forEach { (key, v) ->
            detail.addDetail(key, v)
        }
        lynxContext.eventEmitter.sendCustomEvent(detail)
    }

    @LynxProp(name = "checked")
    fun setChecked(value: Boolean) {
        mChecked = value
    }

    @LynxProp(name = "disabled")
    fun setDisabled(value: Boolean) {
        mDisabled = value
    }

    @LynxProp(name = "text")
    fun setText(value: String) {
        mText = value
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