package com.example.assignment4;

import static com.example.assignment4.SelectAvatarActivity.SELECTED_AVATAR;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //Assignment 4.
    //File Name: MainActivity.
    //Krishna Patel.

    ImageView avatar;
    private int selectedAvatarId;
    private String selectedRadioButton;
    Button saveButton;
    EditText name, email, studentId;
    RadioGroup radioGroup;
    RadioButton cs, sis, bio, other;

    public static final String STUDENT = "Student";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //AVATAR (Mainactivity and selectavatar link)
        avatar = findViewById(R.id.avatarImageDefault);
        selectedAvatarId = R.drawable.select_image;
        //Launch for result the select avatar activity
        //SelectAvatarActivity should send back the selected avatar information
        //Mainactivity receives it and sets the ImageView + Student.avatar
        ActivityResultLauncher<Intent> startSelectAvatarForResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if(result.getResultCode() == RESULT_OK && result.getData() != null){
                    //get the avatar result that user selects in the selectAvatarActivity
                    int avatarId = result.getData().getIntExtra(SELECTED_AVATAR, -1);
                    if(avatarId != -1){
                        avatar.setImageResource(avatarId);  //update imageView
                        selectedAvatarId = avatarId;  //save temporarily
                    }
                }
            }
        });
        avatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SelectAvatarActivity.class);
                startSelectAvatarForResult.launch(intent);
            }
        });


        //SAVE BUTTON (MainActivity and Profile Link)
        saveButton = findViewById(R.id.saveButton);
        name = findViewById(R.id.nameValue);
        email = findViewById(R.id.emailValue);
        studentId = findViewById(R.id.studentIDValue);

        radioGroup = findViewById(R.id.radioGroupSelection);
        cs = findViewById(R.id.radioButtonCS);
        sis = findViewById(R.id.radioButtonSIS);
        bio = findViewById(R.id.radioButtonBIO);
        other = findViewById(R.id.radioButtonOther);


        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //turn name, email into string and studentId to int
                String nameValue = name.getText().toString().trim();
                String emailValue = email.getText().toString().trim();
                String studentIdStr = studentId.getText().toString().trim();

                int studentIdValue; //parse studentId into string for later
                try{
                    studentIdValue = Integer.parseInt(studentIdStr);
                }catch(NumberFormatException e){
                    Toast.makeText(MainActivity.this, "Please enter valid input", Toast.LENGTH_SHORT).show();
                    return;
                }

                //get the selected radio button
                int radioButtonId = radioGroup.getCheckedRadioButtonId();  //get the id of the radio button selected
                if(radioButtonId == cs.getId()){
                    selectedRadioButton = "CS";
                }else if(radioButtonId == sis.getId()){
                    selectedRadioButton = "SIS";
                }else if(radioButtonId == bio.getId()){
                    selectedRadioButton = "BIO";
                }else{
                    selectedRadioButton = "OTHER";
                }

                if(selectedAvatarId == -1 || nameValue.isEmpty() || emailValue.isEmpty() || studentIdStr.isEmpty() || radioButtonId == -1){
                    Toast.makeText(MainActivity.this, "Enter all the valid inputs", Toast.LENGTH_SHORT).show();
                }else{
                    Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                    Student student;
                    intent.putExtra(STUDENT, new Student(nameValue, emailValue, selectedRadioButton, selectedAvatarId, studentIdValue));
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
}