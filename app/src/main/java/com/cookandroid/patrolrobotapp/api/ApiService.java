package com.cookandroid.patrolrobotapp.api;

import com.cookandroid.patrolrobotapp.model.CommandRequest;
import com.cookandroid.patrolrobotapp.model.LoginRequest;
import com.cookandroid.patrolrobotapp.model.LoginResponse;
import com.cookandroid.patrolrobotapp.model.RobotStatusResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    /*@FormUrlEncoded // 폼 인코딩을 사용하겠다고 선언
    @POST("login")
    Call<LoginResponse> login(
            // 2. @Field로 각 인자를 서버가 기대하는 필드 이름으로 보냅니다.
            @Field("employee_number") String employeeNumber,
            @Field("username") String username,
            @Field("password") String password
    );*/

    /*@POST("api/login") // JSON 요청을 보내는 서버 엔드포인트
    Call<LoginResponse> login(@Body LoginRequest loginRequest);*/

    @POST("api/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    @GET("api/robot/status")
    Call<RobotStatusResponse> getRobotStatus();

    @POST("api/robot/control")
    Call<Void> controlRobot(@Body CommandRequest command);
}