package org.freedu.recyclerviewitb

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.freedu.recyclerviewitb.databinding.ItemUserBinding

//step1
class UserAdapter(
    private val userList: List<User>
): RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    //step 3 implement the members

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val  binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        val user = userList[position]
        holder.binding.tvName.text = user.name
    }

    //3.1
    override fun getItemCount(): Int = userList.size

    //step 2
    inner class UserViewHolder(val binding: ItemUserBinding): RecyclerView.ViewHolder(binding.root)
}