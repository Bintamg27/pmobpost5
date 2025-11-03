package com.example.pmobdisplay

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

class AddPostActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var ivPreview: ImageView
    private lateinit var btnPilihFoto: Button
    private lateinit var etCaption: EditText
    private lateinit var btnPost: Button
    private var imageUri: Uri? = null


    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data: Intent? = result.data
            data?.data?.let {
                imageUri = it
                ivPreview.setImageURI(imageUri)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)


        etUsername = findViewById(R.id.etUsername)
        ivPreview = findViewById(R.id.ivPreview)
        btnPilihFoto = findViewById(R.id.btnPilihFoto)
        etCaption = findViewById(R.id.etCaption)
        btnPost = findViewById(R.id.btnPost)


        btnPilihFoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            pickImageLauncher.launch(intent)
        }


        btnPost.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val caption = etCaption.text.toString().trim()

            if (username.isBlank() || caption.isBlank() || imageUri == null) {
                Toast.makeText(this, "Semua data harus diisi dan gambar harus dipilih!", Toast.LENGTH_SHORT).show()
            } else {
                val resultIntent = Intent()
                resultIntent.putExtra("EXTRA_USERNAME", username)
                resultIntent.putExtra("EXTRA_CAPTION", caption)
                resultIntent.putExtra("EXTRA_IMAGE_URI", imageUri.toString())
                // Simulasi: kirim ID foto profil default
                resultIntent.putExtra("EXTRA_PROFILE_IMAGE_ID", R.drawable.ic_person)

                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}
