package com.example.myapplication_prueba;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import androidx.core.content.ContextCompat;

import static androidx.core.content.ContentProviderCompat.requireContext;

public class ProfileActivity extends AppCompatActivity{


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.screen_profile);

        // Get references to your views
        TextView new_user_name = findViewById(R.id.txtNewUserName);
        TextView user_email = findViewById(R.id.txtNewUserEmail);
        TextView newPassword = findViewById(R.id.txtNewPassword);
        TextView reenterPassword = findViewById(R.id.txtReenterNewPassword);
        Button createAccount = findViewById(R.id.btnCreateAccount);
        Button cancel = findViewById(R.id.btnCancelNewAccount);
        //int color = ContextCompat.getColor( this, R.color.color);
        //initialize widgets




        // How to get text from a TextView (for display purposes):
        //String textFromTextView = myTextView.getText().toString();

        // How to get input from an EditText when a button is clicked:


        //Button btn = findViewById(R.id.btnCreateAccount);

        //btn.setOnClickListener(new View.OnClickListener() {
        cancel.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                //Cambia SecondActivity.class por el nombre de tu segunda actividad

                new_user_name.setText("");
                user_email.setText("");
                newPassword.setText("");
                reenterPassword.setText("");
            }  //String inputText = myEditText.getText().toString();

        });                                        // Display the input in another TextView
        //resultTextView.setText("You entered: " + inputText);

        // You can also perform actions with this input, e.g., print to log
        //Log.d(TAG, "Input from EditText: " + inputText);

        // If the input is expected to be a number, you'll need to parse it:
        //codigo de abajo es util
                /*try {
                    int numberInput = Integer.parseInt(inputText); // For integers
                    // Or: double decimalInput = Double.parseDouble(inputText); // For floating-point numbers
                    // Use the number...
                    Log.d(TAG, "Parsed number: " + numberInput);
                } catch (NumberFormatException e) {
                    // Handle cases where the input is not a valid number
                    resultTextView.setText("Please enter a valid number.");
                    Log.e(TAG, "NumberFormatException: " + e.getMessage());
                }

        }
      */
        createAccount.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                //Cambia SecondActivity.class por el nombre de tu segunda actividad

                //
                if ( new_user_name.getText()=="") {
                    String message = "Registre su nombre";

                    //new_user_name.setHintTextColor(ColorStateList.valueOf(color));
                    new_user_name.setHint(message);
                    return; // Stop execution if empty
                }

                if ( user_email.getText()=="") {
                    String message = "Registre su e-mail";

                    //user_email.setHintTextColor(ColorStateList.valueOf(color));
                    user_email.setHint(message);
                    return; // Stop execution if empty
                }

                if ( newPassword.getText()=="") {
                    String message = "Recuerde su contraseña";

                    //newPassword.setHintTextColor(ColorStateList.valueOf(color));
                    newPassword.setHint(message);;
                    return; // Stop execution if empty
                }


                if ( reenterPassword.getText().toString().trim().isEmpty()) {

                    //reenterPassword.setHintTextColor(ColorStateList.valueOf(color));
                    reenterPassword.setHint("Repita su contraseña");
                    reenterPassword.setHintTextColor(ColorStateList.valueOf(Color.RED));
                    return; // Stop execution if empty
                }


                String userText = new_user_name.getText().toString();
                String emailText = new_user_name.getText().toString();
                String passwordText = newPassword.getText().toString();
                String inputText = new_user_name.getText().toString();

                try {

                    // int numberInput = new_user_name.getText().;; // For integers
                    // Or: double decimalInput = Double.parseDouble(inputText); // For floating-point numbers
                    // Use the number...
                    //  Log.d(TAG, "Parsed number: " + numberInput);
                } catch (NumberFormatException e) {
                    // Handle cases where the input is not a valid number
                    new_user_name.setText("Please enter a valid number.");
                    //Log.e(TAG, "NumberFormatException: " + e.getMessage());
                }
            }  //String input Text = myEditText.getText().toString();

        });




    }


}