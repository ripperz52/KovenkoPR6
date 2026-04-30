package com.example.kovenkopr6;

import android.content.Intent;
import android.os.Bundle;
import android.service.autofill.OnClickAction;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;


public class OnBoard1 extends AppCompatActivity implements View.OnClickListener {
    private GestureDetectorCompat lSwipeDetector;

    RelativeLayout main_layout;
    TextView tvTxt;

    TextView tvTxt1;


    ImageView ivIllustration; // Объявите в начале класса

    ImageView ivPoints;
    int i = 0;

    String[] stringListNames = {"Анализы", "Уведомления", "Мониторинг"};

    String[] stringListText = {"Экспресс сбор и получение проб", "Вы быстро узнаете о результатах", "Наши врачи всегда наблюдают  за вашими показателями здоровья"};
    // Массив с ID ресурсов картинок
    int[] imageListIllustration = {R.drawable.illustration_1, R.drawable.illustration_2, R.drawable.illustration_3};
    int[] imageListPoint = {R.drawable.group_2, R.drawable.group_2_1, R.drawable.group_2_2};

    private static final int SWIPE_MIN_DISTANCE = 130;
    private static final int SWIPE_MAX_DISTANCE = 300;
    private static final int SWIPE_MIN_VELOCITY = 200;

    TextView button_skip;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_on_board1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lSwipeDetector = new GestureDetectorCompat(this, new MyGestureListener());
        main_layout = (RelativeLayout) findViewById(R.id.main_layout);

        tvTxt = (TextView) findViewById(R.id.textView3);
        tvTxt.setText(stringListText[0]);

        tvTxt1 = (TextView) findViewById(R.id.textView2);
        tvTxt1.setText(stringListNames[0]);

        ivIllustration = findViewById(R.id.ivImage);
        ivIllustration.setImageResource(imageListIllustration[0]); // Устанавливаем первую картинку

        ivPoints = findViewById(R.id.imageView2);
        ivPoints.setImageResource(imageListPoint[0]); // Устанавливаем первую картинку

        button_skip = findViewById(R.id.textView);
        button_skip.setOnClickListener(this);

        main_layout.setOnTouchListener((v, event) -> lSwipeDetector.onTouchEvent(event));
    }

    private class MyGestureListener extends GestureDetector.SimpleOnGestureListener{
        @Override
        public boolean onDown(MotionEvent e) {
            return true;
        }
        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY){
            if (Math.abs(e1.getY() - e2.getY()) > SWIPE_MAX_DISTANCE)
                return false;
            if (e2.getX() - e1.getX() > SWIPE_MIN_DISTANCE && Math.abs(velocityX) > SWIPE_MIN_VELOCITY) {
                i++;
                if (i==3)
                {
                    i = 0;
                }
                tvTxt1.setText(stringListNames[i]);
                tvTxt.setText(stringListText[i]);
                ivIllustration.setImageResource(imageListIllustration[i]); // Меняем картинку по тому же индексу
                ivPoints.setImageResource(imageListPoint[i]);
            }
            return false;
        }
    }



    @Override
    public void onClick(View v) {
        Intent intent = new Intent(this, RegistrationApp.class);
        startActivity(intent);

    }
}