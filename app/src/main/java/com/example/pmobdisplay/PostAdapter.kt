package com.example.pmobdisplay

import android.app.AlertDialog
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(private val postList: MutableList<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProfile: ImageView = itemView.findViewById(R.id.ivProfile)
        val ivPost: ImageView = itemView.findViewById(R.id.ivPost)
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
        val ivMenu: ImageView = itemView.findViewById(R.id.ivMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption

        // tampilkan gambar dari uri
        holder.ivPost.setImageURI(Uri.parse(post.imageUri))

        holder.ivMenu.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.ivMenu)
            popup.inflate(R.menu.menu_post)
            popup.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.menu_edit -> {
                        val builder = AlertDialog.Builder(holder.itemView.context)
                        builder.setTitle("Edit Caption")

                        val input = EditText(holder.itemView.context)
                        input.setText(post.caption)
                        builder.setView(input)

                        builder.setPositiveButton("Simpan") { _, _ ->
                            val newCaption = input.text.toString()
                            if (newCaption.isBlank()) {
                                Toast.makeText(holder.itemView.context, "Caption tidak boleh kosong", Toast.LENGTH_SHORT).show()
                            } else {
                                post.caption = newCaption
                                notifyItemChanged(position)
                                Toast.makeText(holder.itemView.context, "Caption berhasil diubah", Toast.LENGTH_SHORT).show()
                            }
                        }
                        builder.setNegativeButton("Batal", null)
                        builder.show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = postList.size
}
