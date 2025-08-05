package com.example.myapplication_prueba;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.sql.Connection;


public class MainActivity extends AppCompatActivity {

    Connection connect;
    String ConnectionResult="";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void handleAccess(View v){
        String email="esdrascordero@gmail.com";
        String pass="Eecf#0819";
        EditText emailInput=findViewById(R.id.editTextEmailAddress);
        EditText passInput=findViewById(R.id.editTextPassword);
        String tx1= emailInput.getText().toString();
        String tx2=passInput.getText().toString();
        Intent i= new Intent(this,GarageActivity.class);
        startActivity(i);
        if(tx1.equals(email)){
            if(tx2.equals(pass)){
                //Intent i= new Intent(this,GarageActivity.class);
                //startActivity(i);
            }
            else{
                Toast.makeText(this,"Contraseña Incorrecta",Toast.LENGTH_LONG).show();
            }
        }
        else{
            Toast.makeText(this,"Correo Electronico Incorrecto",Toast.LENGTH_LONG).show();
        }



    }
    public void handleCreateAccount(View v){
        Intent i= new Intent(this, ProfileActivity.class);
        startActivity(i);
    }
}
