package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    TextView tvInfo;
    EditText etInput;
    Button bControl;

    int guess;
    boolean gameFinished;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInfo = findViewById(R.id.textView);
        etInput = findViewById(R.id.editText);
        bControl = findViewById(R.id.button);

        guess = (int) (Math.random() * 100) + 1;
        gameFinished = false;
    }

    public void onClick(View v) {
        if (!gameFinished) {
            String inputText = etInput.getText().toString().trim();

            if (inputText.isEmpty()) {
                tvInfo.setText("Введіть число від 1 до 100");
                return;
            }

            try {
                int inp = Integer.parseInt(inputText);

                if (inp < 1 || inp > 100) {
                    tvInfo.setText("Число має бути від 1 до 100");
                    return;
                }

                if (inp > guess) {
                    tvInfo.setText(getResources().getString(R.string.ahead));
                } else if (inp < guess) {
                    tvInfo.setText(getResources().getString(R.string.behind));
                } else {
                    tvInfo.setText(getResources().getString(R.string.hit));
                    bControl.setText(getResources().getString(R.string.play_more));
                    gameFinished = true;
                }
            } catch (NumberFormatException e) {
                tvInfo.setText("Введіть коректне число");
            }
        } else {
            guess = (int) (Math.random() * 100) + 1;
            bControl.setText(getResources().getString(R.string.input_value));
            tvInfo.setText(getResources().getString(R.string.try_to_guess));
            gameFinished = false;
        }
        etInput.setText("");
    }
}
