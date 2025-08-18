package com.example.parental1

import android.Manifest//this is android manifest class which contains constants for declaring permissions in your app
import android.content.pm.PackageManager//provides information about the application packages
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.journeyapps.barcodescanner.BarcodeCallback//receives callback for barcode scan
import com.journeyapps.barcodescanner.BarcodeResult//show the result of scan
import com.journeyapps.barcodescanner.DecoratedBarcodeView//integrates a camera for scanning barcode

class VerificationActivity : AppCompatActivity() {

    private val cameraPermissionRequest = 101 // Changed to camelCase

    private lateinit var barcodeScannerView: DecoratedBarcodeView//an instance for scanning barcodes
    private lateinit var scanButton: Button
    private lateinit var connectionSuccessButton: Button//button to show successful scanning

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verification)

        // Initialize Views
        barcodeScannerView = findViewById(R.id.barcode_scanner)
        scanButton = findViewById(R.id.scan_button)
        connectionSuccessButton = findViewById(R.id.connectionSuccessTextView)

        // Initially hide the scanner and connection success button
        barcodeScannerView.visibility = View.GONE
        connectionSuccessButton.visibility = View.GONE

        // Start QR Code Scanner on Button Click
        scanButton.setOnClickListener {
            checkCameraPermissionAndStartScanner()
        }
    }

    //checks if the camera permission is granted
    private fun checkCameraPermissionAndStartScanner() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            initializeScanner()
        } else {//
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), cameraPermissionRequest)
            //the arrayof() function allows multiple permissions to be requested at once
        }

    }

    private fun initializeScanner() {
        // Hide the scan button and show the scanner view
        scanButton.visibility = View.GONE
        barcodeScannerView.visibility = View.VISIBLE

        // Resume scanning and decode QR code
        barcodeScannerView.resume()//setup a single scan decoding mechanism
        barcodeScannerView.decodeSingle(object : BarcodeCallback {
            override fun barcodeResult(result: BarcodeResult) {
                if (result.text != null) {
                    // Show scanned result
                    Toast.makeText(this@VerificationActivity, "Scanned: ${result.text}", Toast.LENGTH_SHORT).show()

                    // Hide the scanner view
                    barcodeScannerView.pause()
                    barcodeScannerView.visibility = View.GONE

                    // Show connection success button
                    connectionSuccessButton.visibility = View.VISIBLE
                } else {
                    // If scan fails, show a message
                    Toast.makeText(this@VerificationActivity, "Scan Failed. Try Again!", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }

    //handles the result of the camera permission request
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == cameraPermissionRequest) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                initializeScanner()
            } else {
                Toast.makeText(this, "Camera permission is required to scan QR codes", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Resume scanner if needed
        if (::barcodeScannerView.isInitialized) {
            barcodeScannerView.resume()
        }
    }

    override fun onPause() {
        super.onPause()
        // Pause scanner to save resources and when activity is not visible
        if (::barcodeScannerView.isInitialized) {
            barcodeScannerView.pause()
        }
    }
}
