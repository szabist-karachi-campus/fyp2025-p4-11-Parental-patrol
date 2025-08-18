package com.example.parental1

import android.content.Intent//use to start a new activity or transfer data
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity// provides compatibility for older android verisons
import com.example.parental1.model.EmailRequest//custom classes defined in the app's model to send request to the api
import com.example.parental1.model.EmailResponse
import com.example.parental1.network.RetrofitClient//handles network communication
import retrofit2.Call//api request to execute synchronously or asynchronously
import retrofit2.Callback//listener
import retrofit2.Response

class ForgotPasswordActivity : AppCompatActivity() {

    //called when the activity is first created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.forgot_password)//specified the layout file

        val emailEditText = findViewById<EditText>(R.id.emailEditText)//link with xml file
        val sendCodeButton = findViewById<Button>(R.id.resetPasswordButton)

        sendCodeButton.setOnClickListener {//a listener is added when the forgot password button is pressed
            val email = emailEditText.text.toString().trim()//trims the text enter in email field for any spaces


             if (email.isEmpty()) {//checks if email field is empty or not
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
            } else {
                // API call to send reset code
                val emailRequest = EmailRequest(email)
                val call = RetrofitClient.apiService.forgotPassword(emailRequest)//sends the email to the server via api request

                call.enqueue(object : Callback<EmailResponse> {// executes the api request asynchronously
                    override fun onResponse(call: Call<EmailResponse>, response: Response<EmailResponse>) {
                        if (response.isSuccessful) {
                            Toast.makeText(this@ForgotPasswordActivity, "Reset code sent to your email", Toast.LENGTH_SHORT).show()//displays the toast for a short time

                            // Navigate to Reset Code Activity
                            val intent = Intent(this@ForgotPasswordActivity, ResetCodeActivity::class.java)
                            intent.putExtra("email", email) // Pass email to Reset Code Activity
                            startActivity(intent)//put extra passes email to the next activity
                        } else {
                            Toast.makeText(this@ForgotPasswordActivity, "Failed to send reset code", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<EmailResponse>, t: Throwable) {
                        Toast.makeText(this@ForgotPasswordActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
            }
        }
    }
}
