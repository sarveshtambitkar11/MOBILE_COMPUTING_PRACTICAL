package com.example.layout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLinear;
    Button btnRelative;
    Button btnConstraint;
    Button btnFrame;
    Button btnScroll;

    FrameLayout layoutContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect buttons
        btnLinear = findViewById(R.id.btnLinear);
        btnRelative = findViewById(R.id.btnRelative);
        btnConstraint = findViewById(R.id.btnConstraint);
        btnFrame = findViewById(R.id.btnFrame);
        btnScroll = findViewById(R.id.btnScroll);

        // Container
        layoutContainer = findViewById(R.id.layoutContainer);


        // Linear Layout
        btnLinear.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                layoutContainer.removeAllViews();

                getLayoutInflater().inflate(
                        R.layout.layout_linear,
                        layoutContainer,
                        true
                );
            }
        });


        // Relative Layout
        btnRelative.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                layoutContainer.removeAllViews();

                getLayoutInflater().inflate(
                        R.layout.layout_relative,
                        layoutContainer,
                        true
                );
            }
        });


        // Constraint Layout
        btnConstraint.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                layoutContainer.removeAllViews();

                getLayoutInflater().inflate(
                        R.layout.layout_constraint,
                        layoutContainer,
                        true
                );
            }
        });


        // Frame Layout
        btnFrame.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                layoutContainer.removeAllViews();

                getLayoutInflater().inflate(
                        R.layout.layout_frame,
                        layoutContainer,
                        true
                );
            }
        });


        // Scroll View
        btnScroll.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                layoutContainer.removeAllViews();

                getLayoutInflater().inflate(
                        R.layout.layout_scroll,
                        layoutContainer,
                        true
                );
            }
        });
    }
}