package com.cookandroid.patrolrobotapp.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    // 🔹 EC2 또는 FastAPI 서버 주소로 교체하세요
    private static final String BASE_URL = "http://10.0.2.2:8000";
    // 10.0.2.2 = Android 에뮬레이터에서 로컬호스트(127.0.0.1) 접근용 IP

    private static Retrofit retrofit;

    // static 메서드 반드시 필요
    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}