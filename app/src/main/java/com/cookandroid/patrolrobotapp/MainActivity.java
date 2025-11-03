package com.cookandroid.patrolrobotapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    //private LinearLayout joystickLayout;
    private Button btnToggleMode, btnPatrol, btnStop, btnReturn;
    private SeekBar speedSeekBar;
    private TextView txtSpeed;

    private WebSocket webSocket;
    private float speedValue = 0.5f;
    private boolean isManualMode = false;

    // WebSocket 서버 주소
    private static final String WS_URL = "ws://10.0.2.2:8000/ws/robot";
    // 서버 웹뷰 URL
    private static final String SERVER_BASE_URL = "http://10.0.2.2:8000";

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 뷰 초기화 ---
        webView = findViewById(R.id.webView);
        //joystickLayout = findViewById(R.id.joystickLayout);
        btnToggleMode = findViewById(R.id.btnToggleMode);
        btnPatrol = findViewById(R.id.btnPatrol);
        btnStop = findViewById(R.id.btnStop);
        btnReturn = findViewById(R.id.btnReturn);
        speedSeekBar = findViewById(R.id.speedSeekBar);
        txtSpeed = findViewById(R.id.txtSpeed);

        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);

        // 초기 모드 설정
        toggleMode();

        // WebSocket 연결
        setupWebSocket();

        // --- SeekBar 설정 ---
        speedSeekBar.setMax(100);
        speedSeekBar.setProgress((int)(speedValue * 100));
        txtSpeed.setText("속도: " + (int)(speedValue * 100) + "%");
        speedSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                speedValue = progress / 100f;
                txtSpeed.setText("속도: " + (int)(speedValue * 100) + "%");
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // --- 버튼 리스너 ---
        btnToggleMode.setOnClickListener(v -> toggleMode());
        btnPatrol.setOnClickListener(v -> sendCommand("patrol"));
        btnStop.setOnClickListener(v -> sendCommand("stop"));
        btnReturn.setOnClickListener(v -> sendCommand("return"));
    }

    private void setupWebSocket() {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(WS_URL).build();
        webSocket = client.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(WebSocket ws, okhttp3.Response response) {
                runOnUiThread(() -> sendCommand("connect"));
            }

            @Override
            public void onMessage(WebSocket ws, String text) {
                runOnUiThread(() -> {
                    // 로봇 상태 메시지 처리 가능
                });
            }

            @Override
            public void onMessage(WebSocket ws, ByteString bytes) {
                // 필요시 처리
            }

            @Override
            public void onClosing(WebSocket ws, int code, String reason) {
                ws.close(code, reason);
            }

            @Override
            public void onFailure(WebSocket ws, Throwable t, okhttp3.Response response) {
                t.printStackTrace();
            }
        });
    }

    private void toggleMode() {
        isManualMode = !isManualMode;
        if (isManualMode) {
            // 수동 모드: 웹캠 표시, 조이스틱 보여줌
            webView.loadUrl(SERVER_BASE_URL + "/camera");
            //joystickLayout.setVisibility(View.VISIBLE);
            btnToggleMode.setText("지도 모드");
        } else {
            // 지도 모드: SLAM 맵 표시, 조이스틱 숨김
            webView.loadUrl(SERVER_BASE_URL + "/slam-map");
            //joystickLayout.setVisibility(View.GONE);
            btnToggleMode.setText("수동 제어");
        }
    }

    private void sendCommand(String command) {
        if (webSocket != null) {
            String message = String.format("{\"command\":\"%s\", \"speed\":%.2f}", command, speedValue);
            webSocket.send(message);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (webSocket != null) {
            webSocket.close(1000, "Activity destroyed");
        }
    }
}

