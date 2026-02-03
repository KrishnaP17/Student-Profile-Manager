package com.example.assignment4;

import static com.example.assignment4.MainActivity.STUDENT;
import static com.example.assignment4.SelectAvatarActivity.SELECTED_AVATAR;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

public class UpdateProfileActivity extends AppCompatActivity {

    //Assignment 4.
    //File Name: UpdateProfileActivity.
    //Krishna Patel.

    EditText name, email, studentId;
    RadioGroup radioGroup;
    RadioButton cs, sis, bio, other;
    ImageView avatar;
    private int selectedAvatarId;
    private String selectedRadioButton;
    public static final String STUDENT_INFO_UPDATED = STUDENT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //clicking UPDATE button should launch for result the Edit Profile Activity
        //UpdateProfileActivity receives the student object from ProfileActivity and sets the fields accordingly
        name = findViewById(R.id.nameValueUpdate);
        email = findViewById(R.id.emailValueUpdate);
        studentId = findViewById(R.id.studentIdValueUpdate);

        radioGroup = findViewById(R.id.radioGroupUpdate);
        cs = findViewById(R.id.radioBtnUpdateCS);
        sis = findViewById(R.id.radioBtnUpdateSIS);
        bio = findViewById(R.id.radioBtnUpdateBIO);
        other = findViewById(R.id.radioBtnUpdateOther);

        avatar = findViewById(R.id.avatarUpdate);
        selectedAvatarId = avatar.getId();

        if(getIntent() != null && getIntent().getExtras() != null && getIntent().hasExtra(ProfileActivity.STTUDENT_INFO)){
            Student student = (Student) getIntent().getSerializableExtra(ProfileActivity.STTUDENT_INFO);
            avatar.setImageResource(student.avatarId);
            name.setText(student.name);
            email.setText(student.email);
            studentId.setText(String.valueOf(student.id));

            //based on the department string, set the radio button
            if(student.department.equals("CS")){
                cs.setChecked(true);
            }else if(student.department.equals("SIS")){
                sis.setChecked(true);
            }else if(student.department.equals("BIO")){
                bio.setChecked(true);
            }else{
                other.setChecked(true);
            }


            //clicking the avatar image view should launch SelectAvatarActivity.
            //launch for result the selectAvatarActivity, which should send back the selected avatar.
            ActivityResultLauncher<Intent> startSelectAvatarActivity = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if(result.getResultCode() == RESULT_OK && result.getData() != null){
                        int avatarId = result.getData().getIntExtra(SELECTED_AVATAR, -1);  //this is the avatarId that the selectAvatarActivity class sent back
                        if(avatarId != -1){
                            avatar.setImageResource(avatarId);
                            selectedAvatarId = avatarId;
                        }


                    }
                }
            });

            avatar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(UpdateProfileActivity.this, SelectAvatarActivity.class);
                    startSelectAvatarActivity.launch(intent);
                }
            });

            //upon save,
            findViewById(R.id.saveUpdateButton).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String nameValue = name.getText().toString().trim();
                    String emailValue = email.getText().toString().trim();
                    String studentIdStr = studentId.getText().toString().trim();

                    //get the value for the buttons
                    int selectedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                    if(selectedRadioButtonId == cs.getId()){
                        selectedRadioButton = "CS";
                    }else if(selectedRadioButtonId == sis.getId()){
                        selectedRadioButton = "SIS";
                    }else if(selectedRadioButtonId == bio.getId()){
                        selectedRadioButton = "BIO";
                    }else{
                        selectedRadioButton = "OTHER";
                    }
                    //parse studentID to an int
                    int studentIdValue;
                    try{
                        studentIdValue = Integer.parseInt(studentIdStr);
                    }catch(NumberFormatException e){
                        Toast.makeText(UpdateProfileActivity.this, "Please enter valid format", Toast.LENGTH_LONG).show();
                        return;
                    }


                    if(nameValue.isEmpty() || emailValue.isEmpty() || studentIdStr.isEmpty() || selectedRadioButtonId == -1 || selectedAvatarId == -1){
                        Toast.makeText(UpdateProfileActivity.this, "Please enter all the valid information", Toast.LENGTH_LONG).show();
                    }else{
                        Intent intent = new Intent(UpdateProfileActivity.this, ProfileActivity.class);
                        intent.putExtra(STUDENT_INFO_UPDATED, new Student(nameValue, emailValue, selectedRadioButton, selectedAvatarId, studentIdValue));
                        setResult(RESULT_OK, intent);
                        finish();
                    }
                }
            });

            findViewById(R.id.cancelUpdateButton).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });




        }



    }
}