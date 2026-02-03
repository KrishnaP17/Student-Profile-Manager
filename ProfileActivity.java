package com.example.assignment4;

import static com.example.assignment4.MainActivity.STUDENT;
import static com.example.assignment4.SelectAvatarActivity.SELECTED_AVATAR;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    //Assignment 4.
    //File Name: ProfileActivity.
    //Krishna Patel.
    TextView name, email, studentId, department;
    ImageView avatar;
    Student student;

    public static final String STTUDENT_INFO = STUDENT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Upon clicking the save button, there will be an intent sent by the MainActivity that sends the student object. The ProfileActivity is supposed to display the values
        avatar = findViewById(R.id.imageViewProfile);
        name = findViewById(R.id.nameValueProfile);
        email = findViewById(R.id.emailValueProfile);
        studentId = findViewById(R.id.studentIdValueProfile);
        department = findViewById(R.id.departmentValueProfile);

        if(getIntent() != null && getIntent().getExtras() != null && getIntent().hasExtra(MainActivity.STUDENT)){
            //receive object created from MainActivity
            student = (Student)getIntent().getSerializableExtra(STUDENT);
            avatar.setImageResource(student.avatarId);
            name.setText(student.name);
            email.setText(student.email);
            studentId.setText(String.valueOf(student.id));  //this was parsed into an int. The id was initially a string that was parsed into an int
            department.setText(student.department);

        }



        //UPDATE PROFILE (ProfileActivity and UpdateProfile Link)
        //clicking UPDATE button should launch for result the Edit Profile Activity
        //UpdateProfileActivity receives the student object from ProfileActivity and sets the fields accordingly
        //clicking on the avatar should bring up the SelectAvatarActivity page

        ActivityResultLauncher<Intent> startUpdateProfileActivity = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if(result.getResultCode() == RESULT_OK && result.getData() != null && result.getData().getSerializableExtra(UpdateProfileActivity.STUDENT_INFO_UPDATED) != null){
                    student = (Student)result.getData().getSerializableExtra(UpdateProfileActivity.STUDENT_INFO_UPDATED);
                    avatar.setImageResource(student.avatarId);
                    name.setText(student.name);
                    email.setText(student.email);
                    studentId.setText(String.valueOf(student.id));  //this was parsed into an int. The id was initially a string that was parsed into an int
                    department.setText(student.department);
                }
            }
        });

        findViewById(R.id.updateButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, UpdateProfileActivity.class);
                intent.putExtra(STTUDENT_INFO, student);
                startUpdateProfileActivity.launch(intent);
            }
        });
    }
}