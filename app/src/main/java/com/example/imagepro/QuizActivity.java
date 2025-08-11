package com.example.imagepro;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.content.SharedPreferences;

import android.widget.Button;

import com.example.imagepro.RecyclerAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class QuizActivity extends AppCompatActivity {

    // RecyclerView to display trivia questions
    private RecyclerView recyclerView;
    // Adapter to manage data and bind it to RecyclerView
    private RecyclerAdapter recyclerAdapter;
    // List to hold trivia questions
    public ArrayList<TriviaEntries> questionsList = new ArrayList<>();








    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);



        // Set up the button to close the current activity and open the main activity
        Button button = findViewById(R.id.closeRecycler);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(QuizActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Find RecyclerView by its ID
        recyclerView = findViewById(R.id.RecyclerView);

        // Load JSON data from the asset file
        String jsonContent = loadJSONFromAsset();

        // Set up the RecyclerView with a LinearLayoutManager
        recyclerView.setLayoutManager(new LinearLayoutManager(QuizActivity.this));

        try {
            // Parse JSON array from the loaded JSON content
            JSONArray jsonArray = new JSONArray(jsonContent);

            // Extract a sample question from a specific index (for debugging purposes)
            String sampleQuestion = jsonArray.getJSONObject(10).getString("question");
            System.out.println("Before trivia setup");
            System.out.println(sampleQuestion);

            // Populate the trivia questions list
            setUpTriviaArrays(jsonArray);
            System.out.println("After trivia array setup");

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        // Set up the RecyclerView adapter with the questions list
        recyclerAdapter = new RecyclerAdapter(questionsList, QuizActivity.this);
        recyclerView.setAdapter(recyclerAdapter);
    }

    // Method to populate the trivia questions array from JSON array
    private void setUpTriviaArrays(JSONArray jsonArray) throws JSONException {
        // Iterate through the JSON array
        for (int i = 0; i < jsonArray.length(); i++) {
            // Get each JSON object representing a trivia question
            JSONObject questionObject = jsonArray.getJSONObject(i);
            // Add a new TriviaEntries object to the questions list
            questionsList.add(new TriviaEntries(
                    questionObject.getString("A"),        // Option A
                    questionObject.getString("B"),        // Option B
                    questionObject.getString("C"),        // Option C
                    questionObject.getString("D"),        // Option D
                    questionObject.getString("answer"),   // Correct answer
                    questionObject.getString("question")  // Question text
            ));
        }
    }

    // Method to load JSON content from the asset file
    public String loadJSONFromAsset() {
        String json;
        try {
            // Read the JSON file from the assets folder
            InputStream inputStream = getAssets().open("million.json");
            // Determine the size of the file
            int size = inputStream.available();
            // Create a buffer to hold the file content
            byte[] buffer = new byte[size];
            // Read the file content into the buffer
            inputStream.read(buffer);
            // Close the input stream
            inputStream.close();
            // Convert the buffer to a String
            json = new String(buffer, "UTF-8");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return json;
    }
}
