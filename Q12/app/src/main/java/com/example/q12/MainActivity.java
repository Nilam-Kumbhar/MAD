package com.example.q12;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btn;
    EditText name,email;
    RadioButton male,female;
    CheckBox checkBox1,checkBox2;
    ToggleButton togglebtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn=findViewById(R.id.btn);
        name=findViewById(R.id.name);
        email=findViewById(R.id.email);
        male=findViewById(R.id.radioButton1);
        female=findViewById(R.id.radioButton2);
        checkBox1=findViewById(R.id.checkBox1);
        checkBox2=findViewById(R.id.checkBox2);
        togglebtn=findViewById(R.id.togglebtn);
        
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name1=name.getText().toString();
                String email1=email.getText().toString();
                String gender;
                if(male.isChecked()){
                    gender="Male";
                }
                else{
                    gender="Female";
                }
                String course = "";
                if(checkBox1.isChecked()){
                    course +="MCA";
                }
                if(checkBox2.isChecked()){
                    course +="BCA";
                }
                String status;
                if(togglebtn.isChecked()){
                    status="Active";
                }
                else{
                    status="Inactive";
                }

                String result="Name: "+name1+"\nEmail: "+email1+"\nGender: "+gender+"\nCourse: "+course+"\nStatus: "+status;
                Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
                
            }
        }); 
    }
}