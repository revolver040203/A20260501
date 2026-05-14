package com.example.a_2026042402;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    // 1. UI 컴포넌트 관리용 객체 변수 선언
    TextView textNumber1, textNumber2, textOperator;
    Button btnReturnResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textNumber1 = findViewById(R.id.textNumber1);
        textNumber2 = findViewById(R.id.textNumber2);
        textOperator = findViewById(R.id.textOperator);
        btnReturnResult = findViewById(R.id.btnReturnResult);

        // UI 컴포넌트 관리용 객체 변수 초기화
        Intent intent = getIntent();  // Activity에는 자신이 사용하는 기본 intent가 있다. 기본 intent를 가져온다.
        textNumber1.setText(intent.getStringExtra("number1"));
        textNumber2.setText(intent.getStringExtra("number2"));
        textOperator.setText(intent.getStringExtra("operator"));

        // 이벤트 핸들러 설정
        btnReturnResult.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // 받아온 문자열을 숫자로 변환해야 한다.
                int number1 = Integer.parseInt(textNumber1.getText().toString());
                int number2 = Integer.parseInt(textNumber2.getText().toString());
                int result = 0;

                switch (textOperator.getText().toString()){
                    case "+": result = number1 + number2; break;
                    case "-": result = number1 - number2; break;
                    case "*": result = number1 * number2; break;
                    case "/": {
                        if(number2 != 0){
                            result = number1 / number2;
                        }
                        else{
                            result = -999999999;  // 약 -21억 ~ +21억
                        }
                    }
                }

                // 결과를 가지고 돌아가야 한다.
                // finish();  // 빈손으로 돌아간다.
                Intent intent = new Intent();
                // intent에 가지고 갈 데이터 넣기

                if(result == -999999999){
                    intent.putExtra("result", String.valueOf(result));
                    intent.putExtra("error", "0으로 나눌 수 없습니다.");
                    setResult(RESULT_CANCELED, intent);
                }
                else{
                    intent.putExtra("result", String.valueOf(result));
                    setResult(RESULT_OK, intent);
                }
                finish();
            }
        });
    }
}