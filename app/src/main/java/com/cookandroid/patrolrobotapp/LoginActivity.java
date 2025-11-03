package com.cookandroid.patrolrobotapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.cookandroid.patrolrobotapp.api.ApiClient;
import com.cookandroid.patrolrobotapp.api.ApiService;
import com.cookandroid.patrolrobotapp.model.LoginRequest;
import com.cookandroid.patrolrobotapp.model.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText etEmployeeNumber, etUsername, etPassword;
    Button btnLogin;
    TextView tvStatus;
    ProgressBar progressBar;

    ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // XML과 연결
        etEmployeeNumber = findViewById(R.id.etEmployeeNumber);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvStatus = findViewById(R.id.tvStatus);
        progressBar = findViewById(R.id.progressBar);

        // Retrofit 클라이언트 생성
        apiService = ApiClient.getClient().create(ApiService.class);

        // 로그인 버튼 클릭 이벤트
        btnLogin.setOnClickListener(v -> {
            String emp = etEmployeeNumber.getText().toString().trim();
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            // 필수 입력 확인
            if (emp.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                tvStatus.setText("⚠ 모든 필드를 입력해주세요.");
                return;
            }

            // UI 상태 변경
            progressBar.setVisibility(View.VISIBLE);
            btnLogin.setEnabled(false);
            tvStatus.setText("⏳ 로그인 중...");

            // 로그인 요청 객체 생성
            LoginRequest loginRequest = new LoginRequest(emp, user, pass);

            // 서버에 로그인 요청
            apiService.login(loginRequest).enqueue(new Callback<LoginResponse>() {
                @Override
                public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                    progressBar.setVisibility(View.GONE);
                    btnLogin.setEnabled(true);

                    if (response.isSuccessful() && response.body() != null) {
                        LoginResponse body = response.body();

                        if (body.isSuccess()) {
                            Toast.makeText(LoginActivity.this,
                                    "환영합니다, " + body.getUsername() + "님!",
                                    Toast.LENGTH_SHORT).show();

                            // 메인 화면으로 이동
                            Intent it = new Intent(LoginActivity.this, MainActivity.class);
                            it.putExtra("userName", body.getUsername());
                            it.putExtra("userRole", body.getRole());
                            startActivity(it);
                            finish();

                        } else {
                            tvStatus.setText("로그인 실패: " + body.getMessage());
                        }
                    } else {
                        // 서버가 JSON을 안 보냈거나 HTTP 오류
                        tvStatus.setText("서버 응답 오류 (" + response.code() + ")");
                        Toast.makeText(LoginActivity.this,
                                "서버 응답 오류: " + response.code(),
                                Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<LoginResponse> call, Throwable t) {
                    progressBar.setVisibility(View.GONE);
                    btnLogin.setEnabled(true);
                    tvStatus.setText("네트워크 오류: " + t.getMessage());
                    Toast.makeText(LoginActivity.this,
                            "인터넷 연결을 확인해주세요.",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}