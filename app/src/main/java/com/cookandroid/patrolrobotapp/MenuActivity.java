package com.cookandroid.patrolrobotapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


public class MenuActivity extends AppCompatActivity {


    Button btnManual, btnDeviceInfo, btnExit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);


        btnManual = findViewById(R.id.btnManual);
        btnDeviceInfo = findViewById(R.id.btnDeviceInfo);
        btnExit = findViewById(R.id.btnExit);


        // 수동제어 누르면 MainActivity로 돌아가면서 수동 모드 플래그 전달
        btnManual.setOnClickListener(v -> {
            Intent it = new Intent(this, MainActivity.class);
            it.putExtra("manualMode", true);
            // 기존 스택을 유지하고 MainActivity가 다시 시작되도록
            startActivity(it);
            finish();
        });


        // 장치정보는 일단 빈 화면(확장 예정)
        btnDeviceInfo.setOnClickListener(v -> {
        // TODO: 장치정보 액티비티로 이동
        // 현재는 토스트로 대체
        // Toast.makeText(this, "장치 정보 페이지는 준비중입니다.", Toast.LENGTH_SHORT).show();
        });


        // 나가기 -> 메인으로 돌아감
        btnExit.setOnClickListener(v -> {
            // 단순히 MainActivity로 돌아감
            Intent it = new Intent(this, MainActivity.class);
            startActivity(it);
            finish();
        });
    }
}