package com.mechanik.clickerapple;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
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

    private int ileSekundnaKlik;
    private TextView czas;
    private TextView punkty;
    private Button start;
    private ImageView zdj1, zdj2, zdj3, zdj4, zdj5, zdj6, zdj7, zdj8, zdj9;
    private CountDownTimer countDownTimer;
    private int punktyy;

    private boolean czyMozna = true;

    private boolean czyDobry;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

                zdj1 = findViewById(R.id.imageView1);
                zdj2 = findViewById(R.id.imageView2);
                zdj3 = findViewById(R.id.imageView3);
                zdj4 = findViewById(R.id.imageView4);
                zdj5 = findViewById(R.id.imageView5);
                zdj6 = findViewById(R.id.imageView6);
                zdj7 = findViewById(R.id.imageView7);
                zdj8 = findViewById(R.id.imageView8);
                zdj9 = findViewById(R.id.imageView9);

        ImageView[] zdj = new ImageView[]{
                zdj1, zdj2, zdj3, zdj4, zdj5, zdj6, zdj7, zdj8, zdj9
        };

        punkty = findViewById(R.id.punkty);
        czas = findViewById(R.id.czas);
        start = findViewById(R.id.start);
        ileSekund = 15;
        punktyy = 0;

        for (int i = 0; i <zdj.length ; i++) {
            int lokalne=i;
            zdj[i].setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (zdj[lokalne].getVisibility() == VISIBLE){
                                if (czyDobry){
                                    punktyy++;
                                    punkty.setText(String.valueOf(punktyy));
                                    ustawAndroida(zdj);
                                }
                                else {
                                    punktyy--;
                                    punkty.setText(String.valueOf(punktyy));
                                    ustawAndroida(zdj);
                                }
                            }
                        }
                    }
            );
        }

        start.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyMozna = true;
                        ileSekund = 15;
                        punktyy = 0;
                        punkty.setText("0");
                        uruchomZegar(zdj);
                        ustawAndroida(zdj);
                        czasNaKlik(zdj);
                        for (int i = 0; i < zdj.length; i++) {
                            zdj[i].setEnabled(true);
                        }
                    }
                }
        );

    }



    private void uruchomZegar(ImageView[] zdj) {
        countDownTimer = new CountDownTimer(ileSekund*1000, 1000) {
            @Override
            public void onFinish() {
                for (int i = 0; i < zdj.length; i++) {
                        zdj[i].setImageResource(R.drawable.ic_launcher_foreground);
                        zdj[i].setVisibility(VISIBLE);
                        zdj[i].setEnabled(false);
                        czyMozna = false;
                }
            }

            @Override
            public void onTick(long l) {
                ileSekund = (int) (l/1000);
                czas.setText("Czas: "+ileSekund+" sek");
            }
        };
        countDownTimer.start();
    }

    private void ustawAndroida(ImageView[] zdj){
        Random r = new Random();
        int szansa = (r.nextInt(5));

        if (szansa == 0 || szansa == 1 || szansa == 2 || szansa == 3){
            czyDobry = true;
            for (int i = 0; i < zdj.length; i++) {
                zdj[i].setVisibility(INVISIBLE);
                zdj[i].setImageResource(R.drawable.ic_launcher_foreground);
            }

            int szukane = (r.nextInt(9));
            zdj[szukane].setVisibility(VISIBLE);
        }
        else {
            czyDobry = false;
            for (int i = 0; i < zdj.length; i++) {
                zdj[i].setVisibility(INVISIBLE);
                zdj[i].setImageResource(R.drawable.ic_launcher_foreground);
            }

            int szukane = (r.nextInt(9));
            zdj[szukane].setImageResource(R.drawable.zly);
            zdj[szukane].setVisibility(VISIBLE);
        }

    }

    private void czasNaKlik(ImageView[] zdj){

        Handler handler = new Handler();
        handler.post(
                new Runnable() {
                    @Override
                    public void run() {
                        if (czyMozna){
                            ustawAndroida(zdj);

                            handler.postDelayed(this, 1000);
                        }


                    }
                }
        );
    }


}