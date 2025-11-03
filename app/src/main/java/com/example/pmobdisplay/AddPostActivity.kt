package com.example.pmobdisplay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddPostActivity : AppCompatActivity() {

    private lateinit var ivPreview: ImageView
    private lateinit var etUsername: EditText
    private lateinit var etCaption: EditText
    private lateinit var imageUri: Uri

    private val PICK_IMAGE = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        ivPreview = findViewById(R.id.ivPreview)
        etUsername = findViewById(R.id.etUsername)
        etCaption = findViewById(R.id.etCaption)

        findViewById<Button>(R.id.btnPilihFoto).setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }

        findViewById<Button>(R.id.btnPost).setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()

            if (username.isBlank() || caption.isBlank() || !::imageUri.isInitialized) {
                Toast.makeText(this, "Data harus diisi", Toast.LENGTH_SHORT).show()
            } else {
                val result = Intent()
                result.putExtra("username", username)
                result.putExtra("caption", caption)
                result.putExtra("imageUri", imageUri.toString())
                setResult(RESULT_OK, result)
                finish()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.data!!
            ivPreview.setImageURI(imageUri)
        }
    }
}
