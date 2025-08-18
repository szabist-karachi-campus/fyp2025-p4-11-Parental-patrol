package com.example.parental1

import android.content.SharedPreferences
import android.graphics.Bitmap //use for generating the qr code
import android.os.Bundle//convert string to value
import android.widget.Button//buttons for user interaction
import android.widget.EditText//use for the input of text
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast//use to show short messages like qr code generated
import androidx.appcompat.app.AppCompatActivity//a base class that use the modern android app design
import com.google.zxing.BarcodeFormat//qr code library
import com.google.zxing.MultiFormatWriter//use to generate multiple barcode types
import com.google.zxing.WriterException//handle errors while generating qr code
import com.google.zxing.common.BitMatrix//use to encode the qrcode

class ChildMainActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var generateQRButton: Button
    private lateinit var qrCodeImageView: ImageView //displays the generated qr
    private lateinit var connectionSuccessTextView: TextView
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_main)

        // Initialize views
        emailEditText = findViewById(R.id.emailEditText)
        generateQRButton = findViewById(R.id.generateQRButton)
        qrCodeImageView = findViewById(R.id.qrCodeImageView)
        connectionSuccessTextView = findViewById(R.id.connectionSuccessTextView)

        // Initialize shared preferences
        //use to store small amount of data such as connection status
        sharedPreferences = getSharedPreferences("DeviceConnectionPrefs", MODE_PRIVATE)//private is use only accessible by this app

        // Set button click listener for QR Code generation
        generateQRButton.setOnClickListener {
            val emailText = emailEditText.text.toString().trim()

            if (emailText.isNotEmpty()) {
                // Generate QR Code and display it
                val bitmap = generateQRCode(emailText)
                qrCodeImageView.setImageBitmap(bitmap)

                // Hide button and EditText after generating QR Code
                generateQRButton.visibility = Button.GONE
                emailEditText.visibility = EditText.GONE

                // Show success message
                Toast.makeText(this, "QR Code generated successfully!", Toast.LENGTH_SHORT).show()
            } else {
                // Show error if email field is empty
                emailEditText.error = "Please enter parent email"
            }
        }
    }

    // Function to generate QR Code
    //the string that the qrcode will encode
    private fun generateQRCode(data: String): Bitmap {
        val width = 512 // QR Code width
        val height = 512 // QR Code height
        val bitMatrix: BitMatrix// a 2d structure where each cell tells whether a pixel in the qr code should be black true or white false

        try {
            // Generate QR Code matrix
            bitMatrix = MultiFormatWriter().encode(
                data, BarcodeFormat.QR_CODE, width, height, null
            )
        } catch (e: WriterException) {
            e.printStackTrace()
            throw RuntimeException("QR Code generation failed: ${e.message}")
        }

        // Convert BitMatrix to Bitmap
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)//16 bit color configuration
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(x, y, if (bitMatrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        return bitmap
    }
}
