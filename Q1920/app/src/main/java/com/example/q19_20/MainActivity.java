package com.example.q19_20;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;



public class MainActivity extends AppCompatActivity {

    SQLiteDatabase db;
    Button button, button2;
    EditText ed1,ed2;
    TextView textView;

    String str="";
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button=findViewById(R.id.button);
        button2=findViewById(R.id.button2);
        ed1=findViewById(R.id.ed1);
        ed2=findViewById(R.id.ed2);
        textView=findViewById(R.id.textView);

        db=openOrCreateDatabase("Student_db", Context.MODE_PRIVATE,null);
        db.execSQL("create table if not exists temp(roll_no int,name varchar(20))");

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues values = new ContentValues();
                values.put("roll_no", ed1.getText().toString());
                values.put("name", ed2.getText().toString());
                db.insert("temp", null, values);
                Toast.makeText(MainActivity.this, "Record Successfully Inserted", Toast.LENGTH_SHORT).show();

            }});
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                str = "";
                Cursor c = db.rawQuery("SELECT * FROM Temp", null);
                c.moveToFirst();
                while (!c.isAfterLast()) {
                    str = str + "ID: " + c.getString(0) + " | name: " + c.getString(1) + "\n";
                    c.moveToNext();
                }
                textView.setText(str);
                c.close();
            }
        });
    }
}