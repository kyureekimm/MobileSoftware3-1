package ddwu.com.mobile.foodexam

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import ddwu.com.mobile.foodexam.databinding.ListItemBinding

class FoodAdapter(val foods: ArrayList<FoodDto>) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    override fun getItemCount() = foods.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.binding.tvFood.text = foods[position].toString()
    }

    // ViewHolder 클래스는 RecyclerView.ViewHolder를 상속받습니다.
    inner class FoodViewHolder(val binding: ListItemBinding) : RecyclerView.ViewHolder(binding.root) {
        val tvFood : TextView = binding.tvFood
        init {
            binding.root.setOnClickListener {
                val foodName = foods[adapterPosition]
                Toast.makeText(binding.root.context, "나는 $foodName View 입니당!", Toast.LENGTH_LONG).show()
            }
        }
    }
}