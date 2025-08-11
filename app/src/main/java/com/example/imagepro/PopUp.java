package com.example.imagepro;

// Import statements
import static com.example.imagepro.R.drawable.a;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.content.DialogInterface;
import android.widget.Toast;

// Class definition
public class PopUp extends AppCompatActivity {

    // UI components
    public Button confirm; // Button for confirming the entered title
    private Button close;
    private EditText editText; // EditText for entering the title
    public ImageView imageView;
    TextView okay_text, cancel_text;
    private Button back_button;

    // String variables
    private String val; // Unused string variable
    private String temp; // Temporary string variable

    // SharedPreferences variables
    public String prefill; // String to prefill in the EditText
    public SharedPreferences sharedPreferences; // SharedPreferences for saving data
    public String text; // String to store entered text
    Context context; // Application context

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the content view to the activity_title_search.xml layout
        setContentView(R.layout.activity_pop_up);
        loadSavedData();

        // Initialize UI components
        sharedPreferences = getSharedPreferences("saveData", Context.MODE_PRIVATE);
        editText = findViewById(R.id.textInput);
        confirm = findViewById(R.id.confirmButton);
        imageView = findViewById(R.id.imageView2);
        final String[] text = {editText.getText().toString()}; // Unused array for holding text
        editText.setText(prefill);


        back_button=findViewById(R.id.back_Button);

        // Set click listeners for buttons
        back_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CameraActivity
                startActivity(new Intent(PopUp.this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP));
            }
        });

        // Set a click listener for the confirm button
        confirm.setOnClickListener(new View.OnClickListener() {
            //@SuppressLint("ResourceType")

            @Override
            public void onClick(View v) {
                // Get the text entered in the EditText
//                editText.setText(prefill);
                text[0] = editText.getText().toString();
                // Set image based on the first letter of the entered text
                if (text[0].equals("")) {
                    Toast.makeText(PopUp.this, "Please enter a letter", Toast.LENGTH_SHORT).show();
                    setImageBasedOnText("a");
                }
                else{
                    setImageBasedOnText(text[0]);

                }
                saveData(text[0]);

            }
        });
    }

    // Method to set image based on the first letter of the text
    private void setImageBasedOnText(String text) {
        // Map each letter to a corresponding drawable resource
        int resourceId = getResources().getIdentifier(text.substring(0,1).toLowerCase(), "drawable", getPackageName());
        // If a matching resource is found, set the image
        if (resourceId != 0) {
            imageView.setImageResource(resourceId);
        }
    }

    // Update EditText with a hint (Unused method)
    private void updateTextViews(String temp) {
        EditText editText = findViewById(R.id.textInput);
        editText.setText("Previous Text: " + temp);
    }
    // Save entered text to SharedPreferences
    private void saveData(String temp1) {
        SharedPreferences sharedPreferences = getSharedPreferences("TriviaAppPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("text", temp1);
        editor.apply(); // Use apply() for asynchronous saving
    }

    // Load saved game data from SharedPreferences
    private void loadSavedData() {
        SharedPreferences sharedPreferences = getSharedPreferences("TriviaAppPrefs", Context.MODE_PRIVATE);
        String temp = sharedPreferences.getString("text", "FAIL");
        System.out.println(temp);
        // Update the EditText hint with the loaded text
        updateTextViews(temp);
    }
}



