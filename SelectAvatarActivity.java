package com.example.assignment4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SelectAvatarActivity extends AppCompatActivity {

    //Assignment 4.
    //File Name: SelectAvatarActivity.
    //Krishna Patel.

    ImageView avatarm1, avatarf1, avatarm2, avatarf2, avatarm3, avatarf3;
    Button cancelButton;
    public static final String SELECTED_AVATAR = "selected_avatar";


    //SelectAvatarActivity should send back the selected avatar id
    private void returnAvatar(int avatarId){
        Intent intent = new Intent();  //create an intent
        intent.putExtra(SELECTED_AVATAR, avatarId);  //intent sends back the avatarId of the selected avatar image  SELECTED_AVATER = avatarId
        setResult(RESULT_OK, intent);
        finish();  //close activity
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_select_avatar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        avatarm1 = findViewById(R.id.imageViewAvatar1m);
        avatarf1 = findViewById(R.id.imageViewAvatar1f);
        avatarm2 = findViewById(R.id.imageViewAvatar2m);
        avatarf2 = findViewById(R.id.imageViewAvatar2f);
        avatarm3 = findViewById(R.id.imageViewAvatar3m);
        avatarf3 = findViewById(R.id.imageViewAvatar3f);

        avatarm1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_m_1);
            }
        });

        avatarf1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_f_1);

            }
        });

        avatarm2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_m_2);

            }
        });

        avatarf2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_f_2);

            }
        });

        avatarm3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_m_3);

            }
        });

        avatarf3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnAvatar(R.drawable.avatar_f_3);

            }
        });

        //if the user clicks the Cancel button, finish the intent
        cancelButton = findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });





    }
}