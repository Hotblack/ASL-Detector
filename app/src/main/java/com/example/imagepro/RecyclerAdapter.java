package com.example.imagepro;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

    // List of trivia entries
    private ArrayList<TriviaEntries> triviaEntriesList;

    // Context for accessing resources and views
    private Context context;

    // Constants for option labels
    private static final String OPTION_A = "A";
    private static final String OPTION_B = "B";
    private static final String OPTION_C = "C";
    private static final String OPTION_D = "D";

    // Constructor to initialize the adapter with data and context
    public RecyclerAdapter(ArrayList<TriviaEntries> triviaEntriesList, Context context) {
        this.triviaEntriesList = triviaEntriesList;
        this.context = context;
    }

    // ViewHolder class to hold views for each item
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView; // TextView to display the title
        CardView cardView; // CardView for the item
        Button buttonClose; // Button to close the activity

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize titleTextView
            titleTextView = itemView.findViewById(R.id.textViewName);
            // Initialize cardView
            cardView = itemView.findViewById(R.id.cardView);
            // Initialize buttonClose
            buttonClose = itemView.findViewById(R.id.closeRecycler);
        }
    }

    // Inflates the card view layout when creating a new view holder
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the card design layout
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_card_view, parent, false);
        return new ViewHolder(view); // Return a new ViewHolder with the inflated layout
    }

    // Binds the data to the views in the view holder
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Set the title text to the question from the trivia entry
        holder.titleTextView.setText(triviaEntriesList.get(position).getQuestion());

        // Handle card item click to show question details
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Inflate the question_layout.xml layout
                View questionView = LayoutInflater.from(context).inflate(R.layout.activity_question_layout, null);

                // Set the question text in the dialog
                TextView questionTextView = questionView.findViewById(R.id.questionPopup);
                questionTextView.setText(triviaEntriesList.get(position).getQuestion());

                // Create and show a dialog with the inflated layout
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setView(questionView);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

                // Click listener for the submit button to close the dialog
                Button buttonSubmit = questionView.findViewById(R.id.buttonClose);
                buttonSubmit.setText("Close");
                buttonSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        alertDialog.dismiss();
                    }
                });

                // Set the text for option buttons
                Button button1 = questionView.findViewById(R.id.button);
                button1.setText(triviaEntriesList.get(position).getOptionA());
                Button button2 = questionView.findViewById(R.id.button2);
                button2.setText(triviaEntriesList.get(position).getOptionB());
                Button button3 = questionView.findViewById(R.id.button3);
                button3.setText(triviaEntriesList.get(position).getOptionC());
                Button button4 = questionView.findViewById(R.id.button4);
                button4.setText(triviaEntriesList.get(position).getOptionD());

                // Set click listeners for each option button to check the answer
                button1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (triviaEntriesList.get(position).getCorrectAnswer().equals(OPTION_A)) {
                            Toast.makeText(context, "Correct!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(context, "Wrong!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                button2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (triviaEntriesList.get(position).getCorrectAnswer().equals(OPTION_B)) {
                            Toast.makeText(context, "Correct!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(context, "Wrong!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                button3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (triviaEntriesList.get(position).getCorrectAnswer().equals(OPTION_C)) {
                            Toast.makeText(context, "Correct!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(context, "Wrong!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                button4.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (triviaEntriesList.get(position).getCorrectAnswer().equals(OPTION_D)) {
                            Toast.makeText(context, "Correct!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(context, "Wrong!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });
    }

    // Returns the total number of items in the data set
    @Override
    public int getItemCount() {
        return triviaEntriesList.size();
    }
}
