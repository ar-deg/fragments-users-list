package com.example.myapplication6

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView


class UserAdapter(private val clickListener: (User) -> Unit) :
    RecyclerView.Adapter<UserAdapter.ViewHolder>() {

    private val diffUtilCallback: DiffUtil.ItemCallback<User> =
        object : DiffUtil.ItemCallback<User>() {
            override fun areItemsTheSame( //сравнение по личности - та же ли это карточка
                oldItem: User, //контакс из старого списка (который уже есть)
                newItem: User //контакт из нового списка (котрый сейчас передали)
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame( // сравнение по содержимому
                oldItem: User,
                newItem: User
            ): Boolean = (oldItem == newItem)

        }
    private val asyncListDiffer =
        AsyncListDiffer(this, diffUtilCallback)

    fun setData(contacts: List<User>) {
        val t = contacts.toList()
        asyncListDiffer.submitList(t)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_view_design, parent, false)
        return ViewHolder(view, clickListener)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val user = asyncListDiffer.currentList[position]
        //sets the image to the imageview from our itemHolder class
        holder.image.setImageResource(user.image)
        // sets the text to the textview from our itemHolder class
        holder.name.text = user.name
        holder.surname.text = user.surname
        holder.number.text = user.number
        holder.id.text = user.id.toString()
        holder.currentUser = user
    }

    override fun getItemCount(): Int = asyncListDiffer.currentList.size

    class ViewHolder(itemView: View, onClick: (User) -> Unit) :
        RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageview)
        val name: TextView = itemView.findViewById(R.id.name)
        val surname: TextView = itemView.findViewById(R.id.surname)
        val number: TextView = itemView.findViewById(R.id.number)
        val id: TextView = itemView.findViewById(R.id.id)
        var currentUser: User? = null


        init {
            itemView.setOnClickListener { currentUser?.let { onClick(it) } }
        }
    }
}