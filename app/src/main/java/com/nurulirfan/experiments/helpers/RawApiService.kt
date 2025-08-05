package com.nurulirfan.experiments.helpers

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Url
import retrofit2.Callback
import retrofit2.Response

interface RawApiService {
    @GET
    fun downloadRaw(@Url fileUrl: String): Call<ResponseBody>
}

object RawRetrofitClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://example.com/") // required but overridden by @Url
        .build()

    val api: RawApiService = retrofit.create(RawApiService::class.java)
}

fun fetchRawBytes(url: String, onSuccess: (ByteArray) -> Unit, onError: ((Throwable) -> Unit) = {}) {
    val call = RawRetrofitClient.api.downloadRaw(url)
    call.enqueue(object : Callback<ResponseBody> {
        override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
            if (response.isSuccessful) {
                val bytes = response.body()?.bytes()
                println("Fetched ${bytes?.size} bytes")
                if (bytes != null) {
                    onSuccess(bytes)
                }
            } else {
                println("Error: ${response.code()}")
                onError(Throwable("Error fetching raw bytes: ${response.code()} ${response.message()}"))
            }
        }

        override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
            println("Failed: ${t.message}")
        }
    })
}