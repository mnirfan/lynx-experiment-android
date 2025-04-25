package com.nurulirfan.experiments.helpers

import com.lynx.tasm.resourceprovider.LynxResourceCallback
import com.lynx.tasm.resourceprovider.LynxResourceRequest
import com.lynx.tasm.resourceprovider.LynxResourceResponse
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult
import retrofit2.http.GET

class MyTemplateResourceFetcher: LynxTemplateResourceFetcher() {
    override fun fetchTemplate(
        p0: LynxResourceRequest?,
        p1: LynxResourceCallback<TemplateProviderResult>?
    ) {
        print("LynxResourceRequest: ")
        println(p0?.url)
        println(p0?.resourceType?.name)
        println(p0?.params.toString())

        val url = p0?.url

        if (!url.isNullOrEmpty() && (p1 != null)) {
            fetchRawBytes(url, { byte -> p1.onResponse(LynxResourceResponse.onSuccess(TemplateProviderResult.fromBinary(byte))) })
        }
    }

    override fun fetchSSRData(p0: LynxResourceRequest?, p1: LynxResourceCallback<ByteArray>?) {
        TODO("Not yet implemented")
    }

    fun onSuccess(byte: ByteArray) {

    }
}