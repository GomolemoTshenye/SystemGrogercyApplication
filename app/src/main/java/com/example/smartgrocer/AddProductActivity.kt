package com.example.smartgrocer

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.smartgrocer.model.Product
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddProductActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var etCategory: EditText
    private lateinit var switchAvailability: Switch
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        // Initialize Firebase Reference
        database = FirebaseDatabase.getInstance().getReference("products")

        etName = findViewById(R.id.etProductName)
        etPrice = findViewById(R.id.etProductPrice)
        etCategory = findViewById(R.id.etProductCategory)
        switchAvailability = findViewById(R.id.switchAvailability)
        btnSave = findViewById(R.id.btnSaveProduct)

        btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = etName.text.toString().trim()
        val priceStr = etPrice.text.toString().trim()
        val category = etCategory.text.toString().trim()
        val isAvailable = switchAvailability.isChecked

        // Data Validation
        if (name.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill out all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull()
        if (price == null) {
            Toast.makeText(this, "Price must be a valid number", Toast.LENGTH_SHORT).show()
            return
        }

        // Generate Unique ID
        val productId = database.push().key

        if (productId != null) {
            val product = Product(productId, name, price, category, isAvailable)

            // Upload to Firebase
            database.child(productId).setValue(product)
                .addOnSuccessListener {
                    Toast.makeText(this, "Product added successfully", Toast.LENGTH_SHORT).show()
                    finish() // Close activity after saving
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to add product", Toast.LENGTH_SHORT).show()
                }
        }
    }
}