package com.exchange.app.network
import com.example.testcoin.data.model.PriceResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST


interface ApiService {
    @FormUrlEncoded
    @POST("regent/version2/get-conversion")
    suspend fun getPrice(
        @Field("input_token_address") input_token_address: String,
        @Field("input_token_amount") input_token_amount: String,
        @Field("output_token_address") output_token_address: String
    ): Response<PriceResponse>
}
