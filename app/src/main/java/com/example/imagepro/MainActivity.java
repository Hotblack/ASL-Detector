package com.example.imagepro;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import org.opencv.android.OpenCVLoader;



// MainActivity class definition
public class MainActivity extends AppCompatActivity {
    //https://github.com/pramod722445/hand_detection.git
// Credit to pramod722445 on Github for opening OpenCV
    static {
        if(OpenCVLoader.initDebug()){
            Log.d("MainActivity: ","Opencv is loaded");
        }
        else {
            Log.d("MainActivity: ","Opencv failed to load");
        }
    }

    private Button camera_button; // Button for camera activity
    private Button combine_letter_button; // Button for combine letter activity

    private Button credits_button;
    private Button library_button;

    private Button quiz_button;

//    private Button quiz2_button;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        camera_button=findViewById(R.id.camera_button);

        combine_letter_button=findViewById(R.id.combine_letter_button);
        credits_button=findViewById(R.id.credits);
        library_button=findViewById(R.id.library);
        quiz_button=findViewById(R.id.quiz);
//        quiz2_button=findViewById(R.id.quiz2);

//        quiz2_button.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                startActivity(new Intent(MainActivity.this, LiveQuizCamera.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP));
//            }
//        });

        // Set click listeners for buttons
        camera_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CameraActivity
                startActivity(new Intent(MainActivity.this,CameraActivity.class));
            }
        });

        combine_letter_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CombineLettersActivity
                startActivity(new Intent(MainActivity.this,CombineLettersActivity.class));
            }
        });
        credits_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CameraActivity
                startActivity(new Intent(MainActivity.this,Credits.class));
            }
        });
        library_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CameraActivity
                startActivity(new Intent(MainActivity.this,PopUp.class));
            }
        });

        quiz_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, QuizActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP));
            }
        });
    }
}
