package com.example.a_2026042402;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1. UI 컴포넌트를 관리할 객체 변수 선언
    EditText editNumber1, editNumber2;
    Spinner spinner;
    Button btnGetResult;
    TextView textShowResult;

    // 액티비티 이동을 위한 객체 변수 선언
    ActivityResultLauncher<Intent> launcher;


    // Spinner 컴포넌트에서 사용할 데이터 목록
    ArrayList<String> operator = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI 관리용 객체 변수 초기화
        editNumber1 = findViewById(R.id.editNumber1);
        editNumber2 = findViewById(R.id.editNumber2);
        spinner = findViewById(R.id.spinner);
        btnGetResult = findViewById(R.id.btnGetResult);
        textShowResult = findViewById(R.id.textShowResult);

        launcher = registerForActivityResult(
                // 두가지 인수 사용
                new ActivityResultContracts.StartActivityForResult(),  // 첫 번째 인수의 의미는 어떤 작업을 실행해서 결과를 받을지 계약을 생성한다.
                new ActivityResultCallback<ActivityResult>() {

                    @Override
                    public void onActivityResult(ActivityResult result) {  // 이동한 액티비티로부터 데이터를 가지고 돌아올 때의 모든 내용이 result
                                                    // 이전 이동 방법에서는 requestCode, resultCode, data의 세가지 내용이 돌아온다.
                                                    // requestCode가 빠지고, resultCode의 data를 합해서 result로 내용이 돌아온다.
                        if(result.getResultCode() == RESULT_OK){
                            // RESULT_OK로 돌아온 경우
                            Intent data = result.getData();
                            if(data != null){
                                // 데이터를 가지고 온 경우
                                String value = data.getStringExtra("result");
                                textShowResult.setText(value);
                            }
                            else{
                                // 데이터를 못 가지고 온 경우
                                textShowResult.setText("가지고 온 데이터 없음");
                            }
                        }
                        else{
                            // RESULT_CANCELED로 돌아온 경우
                            if(result.getData() != null){
                                String value = result.getData().getStringExtra("error");
                                textShowResult.setText(value);
                            }
                            else {
                                textShowResult.setText("가지고 온 데이터 없음");

                            }
                        }
                    }
                }
        );

        // Spinner 컴포넌트 설정 - 선택할 목록을 설정
        initSpinner();  // Spinner 컴포넌트를 초기화 하는 사용자 정의 메서드

        // 버튼에 이벤트핸들러 설정
        btnGetResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkInputData();  // 입력 데이터를 확인하고 액티비티 이동을 수행할 사용자 정의 매서드

            }
        });
    }

    private void checkInputData() {
        // 이 매서드의 목적 : 입력 데이터를 확인하고 액티비티 이동을 수행할 사용자 정의 매서드
        // 데이터가 입력 되었는지 확인할 필요가 있다.
        if(editNumber1.getText().toString().isEmpty() ||
                editNumber2.getText().toString().isEmpty() ||
                spinner.getSelectedItem().toString().isEmpty()){
            // 데이터가 입력되지 않은 경우
            Toast.makeText(this, "연산에 필요한 데이터가 입력되지 않았습니다.", Toast.LENGTH_SHORT).show();
        }
        else {
            // 액티비티 이동
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            // intent 객체에 가지고 갈 데이터를 설정
            intent.putExtra("number1", editNumber1.getText().toString());
            intent.putExtra("number2", editNumber2.getText().toString());
            intent.putExtra("operator", spinner.getSelectedItem().toString());  //spinner에서 선택된 항목 확인
            // startActivity(intent);  // 빈손으로 이동할 때, 데이터를 가지고 이동
            // 받아올 데이터가 있는 경우는 startActivityForResult() 사용해야 한다.
            //startActivityForResult(intent, 100);  // 두 번째 인자인 requestCode는 일단 임의의 숫자
                                                            // 누가 호출하는 것인지, 돌아올 때 누구의 호출로 이동했다가 돌아오는 것인지 구분하는 값이 requestcode
            // deprecated 메서드이다.
            // 새로운 액티비티 이동 방법
            launcher.launch(intent);
        }
    }

    // startActivityForResult() 메서드를 사용해서 Activity 이동하면, 돌아올 때는 곳(돌아올 때 실행할 매서드)이 정해져 있다.
    // startActivityForResult()로 액티비티 이동하면 돌아올 때는 반드시 onActivityResult() 매서드로 돌아온다.
    /*@Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        // 3가지 값을 가지고 돌아온다. 1. requestCode : 호출할 때 사용한 request code
        //                         2. resultCode : RESULT_OK, RESULT_CANCELED 값을 구분한다.
        //                         3. SecondActivity에서 intent에 저장한 데이터
        if(requestCode == 100){
            if(resultCode == RESULT_OK){
                // RESULT_OK로 돌아온 경우
                String result = data.getStringExtra("result");
                textShowResult.setText(result);
            }
            else{
                // RESULT_CANCELED로 돌아온 경우
                String result = data.getStringExtra("error");
                textShowResult.setText(result);
            }
        }
    }*/

    private void initSpinner() {
        // 이 메서드 목적 : Spinner 컴포넌트를 초기화 한다.
        // Spinner에서 사용할 연산자 목록을 ArrayList에 추가
        operator.add("+");
        operator.add("-");
        operator.add("*");
        operator.add("/");
        // ArrayList를 단순 배열로 변환
        String [] operators = operator.toArray(new String[operator.size()]);
        // Spinner는 Adapter를 사용한다.
        //ArrayAdapter<String> adapter =
        //        new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, operators);
                // ArrayAdpter의 첫 번째 인수는 adapter를 사용하는 위치
                //               두 번째 인수는 spinner의 모양을 결정한다.
                //               세 번째 인수는 spinner에서 사용할 예정
                // adapter는 spinner에서 사용할 데이터와 모습을 가지고 있다.
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, R.layout.spinner_layout, operators);
        spinner.setAdapter(adapter);
    }
}