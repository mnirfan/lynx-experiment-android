package com.nurulirfan.lynx.accessibilityelements

import android.content.Context
import android.view.View
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.lynx.tasm.behavior.LynxContext
import com.lynx.tasm.behavior.LynxProp
import com.lynx.tasm.behavior.ui.view.AndroidView
import com.lynx.tasm.behavior.ui.view.UISimpleView
import com.lynx.tasm.event.LynxCustomEvent


data class CheckboxState(
    val isChecked: Boolean,
    val isDisabled: Boolean,
    val text: String
)

class CheckBox(context: LynxContext) : UISimpleView<AndroidView>(context) {
    override fun createView(context: Context?): AndroidView {
        return AndroidView(context).apply {
            isClickable = true
            isFocusable = true
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES
            tag = CheckboxState(false, false, "")

            setOnClickListener {
                val state = tag as? CheckboxState ?: CheckboxState(false, false, "")

                if (state.isDisabled) {
                    return@setOnClickListener
                }

                val isChecked = !state.isChecked
                tag = state.copy(isChecked = isChecked)

                sendAccessibilityEvent(AccessibilityEvent.TYPE_VIEW_SELECTED)
                emitEvent("change", mapOf("checked" to isChecked))
            }

            setAccessibilityDelegate(object : View.AccessibilityDelegate() {
                override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(host, info)
                    val state = tag as? CheckboxState ?: CheckboxState(false, false, "")
                    info.className = "android.widget.CheckBox"
                    info.isCheckable = !state.isDisabled
                    info.isEnabled = !state.isDisabled
                    info.isChecked = (tag as? CheckboxState)?.isChecked ?: false
                    info.text = (tag as? CheckboxState)?.text ?: ""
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
        val state = mView.tag as? CheckboxState ?: CheckboxState(false, false, "")
        if (value != state.isChecked) {
            mView.tag = state.copy(isChecked = value)
        }
    }

    @LynxProp(name = "disabled")
    fun setDisabled(value: Boolean) {
        val state = mView.tag as? CheckboxState ?: CheckboxState(false, false, "")
        mView.tag = state.copy(isDisabled = value)
    }

    @LynxProp(name = "text")
    fun setText(value: String) {
        val state = mView.tag as? CheckboxState ?: CheckboxState(false, false, "")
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