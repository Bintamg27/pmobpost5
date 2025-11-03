package com.example.pmobdisplay

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var postAdapter: PostAdapter
    private val postList = mutableListOf<Post>()
    private lateinit var rvPosts: RecyclerView


    private val addPostLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val username = data?.getStringExtra("EXTRA_USERNAME")
            val caption = data?.getStringExtra("EXTRA_CAPTION")
            val imageUriString = data?.getStringExtra("EXTRA_IMAGE_URI")
            val profileImageId = data?.getIntExtra("EXTRA_PROFILE_IMAGE_ID", R.drawable.ic_person) ?: R.drawable.ic_person


            if (username != null && caption != null && imageUriString != null) {
                val newPost = Post(username, caption, imageUriString, profileImageId)


                postList.add(0, newPost)
                postAdapter.notifyItemInserted(0)


                rvPosts.scrollToPosition(0)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        rvPosts = findViewById(R.id.rv_posts)


        postAdapter = PostAdapter(postList)

        rvPosts.layoutManager = LinearLayoutManager(this)
        rvPosts.adapter = postAdapter


        val fabAddPost = findViewById<FloatingActionButton>(R.id.fab_add_post)
        fabAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }
    }
}
