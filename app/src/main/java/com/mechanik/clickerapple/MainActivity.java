package com.mechanik.clickerapple;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int ileSekund;
    private TextView czas;
    private TextView punkty;
    private Button start;
    private ImageView zdj1, zdj2, zdj3, zdj4, zdj5, zdj6, zdj7, zdj8, zdj9;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView[] zdj = new ImageView[]{
                zdj1 = findViewById(R.id.imageView1),
                zdj2 = findViewById(R.id.imageView2),
                zdj3 = findViewById(R.id.imageView3),
                zdj4 = findViewById(R.id.imageView4),
                zdj5 = findViewById(R.id.imageView5),
                zdj6 = findViewById(R.id.imageView6),
                zdj7 = findViewById(R.id.imageView7),
                zdj8 = findViewById(R.id.imageView8),
                zdj9 = findViewById(R.id.imageView9)
        };

        punkty = findViewById(R.id.punkty);
        czas = findViewById(R.id.czas);
        start = findViewById(R.id.start);
        ileSekund = 15;

        start.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        uruchomZegar();
                    }
                }
        );
    }




    private void uruchomZegar() {
        countDownTimer = new CountDownTimer(ileSekund*1000, 1000) {
            @Override
            public void onFinish() {

            }

            @Override
            public void onTick(long l) {
                ileSekund = (int) (l/1000);
                czas.setText("Czas: "+ileSekund+" sek");
            }
        };
        countDownTimer.start();
    }

    private void ustawAndroida(){
        Random r = new Random();
        int szukane = (r.nextInt(8));
    }
}