package com.cookandroid.patrolrobotapp;

import android.os.Bundle;
import android.os.Handler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.cookandroid.patrolrobotapp.api.ApiClient;
import com.cookandroid.patrolrobotapp.api.ApiService;
import com.cookandroid.patrolrobotapp.model.CommandRequest;
import com.cookandroid.patrolrobotapp.model.RobotStatusResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity_bak extends AppCompatActivity {

    TextView tvUser, tvBattery, tvDistance, tvTime;
    WebView webView;
    Button btnStart, btnStop, btnReturn, btnCancelReturn;
    ApiService apiService;
    Handler handler = new Handler();
    Runnable statusRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        apiService = ApiClient.getClient().create(ApiService.class);

        tvUser = findViewById(R.id.tvUser);
        tvBattery = findViewById(R.id.tvBattery);
        tvDistance = findViewById(R.id.tvDistance);
        tvTime = findViewById(R.id.tvTime);
        webView = findViewById(R.id.webView);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        btnReturn = findViewById(R.id.btnReturn);
        btnCancelReturn = findViewById(R.id.btnCancelReturn);

        String username = getIntent().getStringExtra("userName");
        tvUser.setText("사용자: " + username + "님");

        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl("http://10.0.2.2:8000/map"); // SLAM 지도 URL

        btnStart.setOnClickListener(v -> sendCommand("start"));
        btnStop.setOnClickListener(v -> sendCommand("stop"));
        btnReturn.setOnClickListener(v -> sendCommand("return"));
        btnCancelReturn.setOnClickListener(v -> sendCommand("cancel_return"));

        startStatusUpdates();
    }

    private void sendCommand(String cmd) {
        CommandRequest request = new CommandRequest(cmd);

        apiService.controlRobot(request).enqueue(new Callback<Void>() {
            // -----------------------------------------------------
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity_bak.this, cmd + " 명령 전송 완료", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity_bak.this, cmd + " 명령 실패: 서버 응답 오류 (" + response.code() + ")", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(MainActivity_bak.this, "명령 전송 실패: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startStatusUpdates() {
        statusRunnable = new Runnable() {
            @Override
            public void run() {
                apiService.getRobotStatus().enqueue(new Callback<RobotStatusResponse>() {
                    @Override
                    public void onResponse(Call<RobotStatusResponse> call, Response<RobotStatusResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            RobotStatusResponse s = response.body();
                            tvBattery.setText("배터리: " + s.getBattery() + "%");
                            tvDistance.setText("거리: " + s.getDistance() + "m");
                            tvTime.setText("시간: " + s.getPatrolTime());
                        }
                    }

                    @Override
                    public void onFailure(Call<RobotStatusResponse> call, Throwable t) {
                        tvBattery.setText("상태 불러오기 실패");
                    }
                });
                handler.postDelayed(this, 3000);
            }
        };
        handler.post(statusRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(statusRunnable);
    }
}