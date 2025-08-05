package com.nurulirfan.experiments.helpers

import com.lynx.tasm.resourceprovider.LynxResourceCallback
import com.lynx.tasm.resourceprovider.LynxResourceRequest
import com.lynx.tasm.resourceprovider.LynxResourceResponse
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult

class MyTemplateResourceFetcher: LynxTemplateResourceFetcher() {
    override fun fetchTemplate(
        request: LynxResourceRequest?,
        resourceCallback: LynxResourceCallback<TemplateProviderResult>?,
    ) {
        print("LynxResourceRequest: ")
        println(request?.url)
        println(request?.resourceType?.name)
        println(request?.params.toString())

        val url = request?.url

        if (!url.isNullOrEmpty() && (resourceCallback != null)) {
            fetchRawBytes(
                url = url,
                onSuccess = { byte ->
                    resourceCallback.onResponse(
                        LynxResourceResponse
                            .onSuccess(TemplateProviderResult.fromBinary(byte))
                    )
                },
                onError = { error ->
                    LynxResourceResponse.onFailed(error)
                }
            )
        }
    }

    override fun fetchSSRData(p0: LynxResourceRequest?, p1: LynxResourceCallback<ByteArray>?) {
        TODO("Not yet implemented")
    }

    fun onSuccess(byte: ByteArray) {

    }
}