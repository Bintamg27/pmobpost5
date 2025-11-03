package com.example.pmobdisplay

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import de.hdodenhof.circleimageview.CircleImageView


class PostAdapter(private val postList: List<Post>) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {


    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImage: CircleImageView = itemView.findViewById(R.id.iv_profile)
        val username: TextView = itemView.findViewById(R.id.tv_username)
        val postImage: ImageView = itemView.findViewById(R.id.iv_post_image)
        val caption: TextView = itemView.findViewById(R.id.tv_caption)
        val optionsButton: ImageButton = itemView.findViewById(R.id.btn_options)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun getItemCount() = postList.size


    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val currentPost = postList[position]

        holder.profileImage.setImageResource(currentPost.userProfileImageResourceId)
        holder.username.text = currentPost.username
        holder.postImage.setImageURI(Uri.parse(currentPost.imageUri))
        holder.caption.text = currentPost.caption

    }
}
