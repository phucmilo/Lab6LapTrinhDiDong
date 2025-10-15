package com.example.crudapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.FirebaseDatabase

class Add : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextQuote = findViewById<EditText>(R.id.editTextQuote)
        val editTextAuthor = findViewById<EditText>(R.id.editTextAuthor)
        val addButton = findViewById<Button>(R.id.AddBtn)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        val database = FirebaseDatabase.getInstance()
        val quotesRef = database.getReference("quotes") // node chính trên Firebase

        // Nút "Thêm"
        addButton.setOnClickListener {
            val quoteText = editTextQuote.text.toString().trim()
            val authorText = editTextAuthor.text.toString().trim()

            if (quoteText.isEmpty() || authorText.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin!", Toast.LENGTH_SHORT).show()
            } else {
                val id = quotesRef.push().key // tạo ID tự động
                val quote = Quote(id, quoteText, authorText)

                // Thêm vào Firebase
                quotesRef.child(id!!).setValue(quote)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show()
                        editTextQuote.text.clear()
                        editTextAuthor.text.clear()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Lỗi khi thêm dữ liệu!", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        fabAdd.setOnClickListener {
            finish() // Quay lại activity trước
        }
    }
}