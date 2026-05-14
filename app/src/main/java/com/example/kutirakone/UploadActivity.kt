package com.example.kutirakone

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class UploadActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var etMaterial: EditText
    private lateinit var etSize: EditText
    private lateinit var etPrice: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnUpload: Button
    private lateinit var btnSelect: Button

    private var imageUri: Uri? = null
    private val pickImage = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upload)

        // 🔥 CONNECT ALL VIEWS
        imageView = findViewById(R.id.imgPreview)
        etMaterial = findViewById(R.id.etMaterial)
        etSize = findViewById(R.id.etSize)
        etPrice = findViewById(R.id.etPrice)
        etPhone = findViewById(R.id.etPhone)
        btnUpload = findViewById(R.id.btnUpload)
        btnSelect = findViewById(R.id.btnSelect)

        btnSelect.setOnClickListener {
            selectImage()
        }

        btnUpload.setOnClickListener {
            uploadData()
        }
    }

    private fun selectImage() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, pickImage)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == pickImage && resultCode == Activity.RESULT_OK && data != null) {
            imageUri = data.data
            imageView.setImageURI(imageUri)
        }
    }

    private fun uploadData() {

        val material = etMaterial.text.toString().trim()
        val size = etSize.text.toString().trim()
        val price = etPrice.text.toString().trim()
        val phone = etPhone.text.toString().trim()

        if (imageUri == null) {
            Toast.makeText(this, "Select image", Toast.LENGTH_SHORT).show()
            return
        }

        if (material.isEmpty() || size.isEmpty() || price.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val data = hashMapOf(
            "imageUrl" to imageUri.toString(),
            "material" to material,
            "size" to size,
            "price" to price,
            "phone" to phone
        )

        FirebaseFirestore.getInstance()
            .collection("fabrics")
            .add(data)
            .addOnSuccessListener {
                Toast.makeText(this, "Uploaded!", Toast.LENGTH_SHORT).show()

                imageView.setImageResource(0)
                etMaterial.text.clear()
                etSize.text.clear()
                etPrice.text.clear()
                etPhone.text.clear()
                imageUri = null
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error!", Toast.LENGTH_SHORT).show()
            }
    }
}