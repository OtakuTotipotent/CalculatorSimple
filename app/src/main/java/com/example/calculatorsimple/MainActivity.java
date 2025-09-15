package com.example.calculatorsimple;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {
    private EditText etFirst, etSecond, etResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Views
        etFirst   = findViewById(R.id.etFirst);
        etSecond  = findViewById(R.id.etSecond);
        etResult  = findViewById(R.id.etResult);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSubtract = findViewById(R.id.btnSubtract);
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDivide = findViewById(R.id.btnDivide);

        // Screen fade-in
        LinearLayout card = findViewById(R.id.cardContainer);
        Animation fadeInScreen = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        card.startAnimation(fadeInScreen);

        // Button press bounce (scale)
        Animation scaleUp   = AnimationUtils.loadAnimation(this, R.anim.scale_up);
        Animation scaleDown = AnimationUtils.loadAnimation(this, R.anim.scale_down);

        View.OnTouchListener bounceTouch = new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN) v.startAnimation(scaleUp);
                if (e.getAction() == MotionEvent.ACTION_UP || e.getAction() == MotionEvent.ACTION_CANCEL) v.startAnimation(scaleDown);
                return false; // allow onClick
            }
        };

        btnAdd.setOnTouchListener(bounceTouch);
        btnSubtract.setOnTouchListener(bounceTouch);
        btnMultiply.setOnTouchListener(bounceTouch);
        btnDivide.setOnTouchListener(bounceTouch);

        // Click listeners
        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSubtract.setOnClickListener(v -> calculate("-"));
        btnMultiply.setOnClickListener(v -> calculate("x"));
        btnDivide.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String op) {
        String a = etFirst.getText().toString().trim();
        String b = etSecond.getText().toString().trim();

        if (a.isEmpty() || b.isEmpty()) {
            toast("Please enter both numbers");
            return;
        }

        double n1, n2;
        try {
            n1 = Double.parseDouble(a);
            n2 = Double.parseDouble(b);
        } catch (NumberFormatException e) {
            toast("Invalid number format");
            return;
        }

        double ans;
        switch (op) {
            case "+": ans = n1 + n2; break;
            case "-": ans = n1 - n2; break;
            case "x": ans = n1 * n2; break;
            case "/":
                if (n2 == 0) { toast("Cannot divide by zero"); return; }
                ans = n1 / n2; break;
            default: return;
        }

        // Show result + pop animation
        etResult.setText(String.valueOf(ans));
        Animation pop = AnimationUtils.loadAnimation(this, R.anim.result_pop);
        etResult.startAnimation(pop);
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}