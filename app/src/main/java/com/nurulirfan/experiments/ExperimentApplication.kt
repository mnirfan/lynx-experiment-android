package com.nurulirfan.experiments

import android.app.Application
import com.facebook.drawee.backends.pipeline.Fresco
import com.facebook.imagepipeline.core.ImagePipelineConfig
import com.facebook.imagepipeline.memory.PoolConfig
import com.facebook.imagepipeline.memory.PoolFactory
import com.lynx.service.http.LynxHttpService
import com.lynx.service.image.LynxImageService
import com.lynx.service.log.LynxLogService
import com.lynx.tasm.service.LynxServiceCenter

import com.lynx.tasm.LynxEnv
import com.lynx.tasm.behavior.Behavior
import com.lynx.tasm.behavior.LynxContext
import com.nurulirfan.lynx.accessibilityelements.Button
import com.nurulirfan.lynx.accessibilityelements.CheckBox
import com.nurulirfan.lynx.accessibilityelements.PlainView
import com.nurulirfan.lynx.accessibilityelements.RadioButton
import com.nurulirfan.lynx.components.PDPProductPrice

class ExperimentApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initLynxService()
        initLynxEnv()
    }

    private fun initLynxService() {
        // init Fresco which is needed by LynxImageService
        val factory = PoolFactory(PoolConfig.newBuilder().build())
        val builder = ImagePipelineConfig.newBuilder(applicationContext).setPoolFactory(factory)
        Fresco.initialize(applicationContext, builder.build())

        LynxServiceCenter.inst().registerService(LynxImageService.getInstance())
        LynxServiceCenter.inst().registerService(LynxLogService)
        LynxServiceCenter.inst().registerService(LynxHttpService)
    }

    private fun initLynxEnv() {
        LynxEnv.inst().addBehavior(object : Behavior("radio") {
            override fun createUI(context: LynxContext): RadioButton {
                return RadioButton(context)
            }
        })

        LynxEnv.inst().addBehavior(object : Behavior("checkbox") {
            override fun createUI(context: LynxContext): CheckBox {
                return CheckBox(context)
            }
        })

        LynxEnv.inst().addBehavior(object : Behavior("a11y-button") {
            override fun createUI(context: LynxContext): Button {
                return Button(context)
            }
        })

        LynxEnv.inst().addBehavior(object : Behavior("plain-view") {
            override fun createUI(context: LynxContext): PlainView {
                return PlainView(context)
            }
        })

        LynxEnv.inst().addBehavior(object: Behavior("product-price") {
            override fun createUI(context: LynxContext): PDPProductPrice {
                return PDPProductPrice(context)
            }
        })

        LynxEnv.inst().init(
            this,
            null,
            null,
            null
        )
    }
}