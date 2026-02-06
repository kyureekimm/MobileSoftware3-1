package ddwu.mobile.week11.foodrecyclerviewtestlab

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ddwu.mobile.week11.foodrecyclerviewtestlab.databinding.ListItemBinding

class FoodAdapter (val foods: ArrayList<FoodDto>) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>(){

    override fun getItemCount() = foods.size  // STEP 2~4

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        //val itemView = LayoutInflater.from(parent.context).inflate(R.layout.list_item, parent, false)
        val itemBinding = ListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.itemBinding.IvPhoto.setImageResource(foods[position].photo)
        holder.itemBinding.tvFood.text = foods[position].food
        holder.itemBinding.tvCount.text = foods[position].count.toString()  //숫자값은 문자열로
    }

    inner class FoodViewHolder(val itemBinding: ListItemBinding)
        : RecyclerView.ViewHolder(itemBinding.root) { // STEP 1
    //itmeBinding쓰니까 밑에 변수 필요없어짐.
//        val photo = view.findViewById<ImageView>(R.id.IvPhoto)
//        val food = view.findViewById<TextView>(R.id.tvFood)
//        val count = view.findViewById<TextView>(R.id.tvCount)
             val TAG = "FoodViewHolder"
        init {
            itemBinding.root.setOnClickListener{
//                Log.d(TAG, "${foods[adapterPosition]}")
                listener.onItemClick(it, adapterPosition)
            }
            itemBinding.root.setOnLongClickListener{
                longlistener.onItemLongClick(it, adapterPosition)
            }
        }
    }

    interface OnItemClickListener {
        fun onItemClick(view : View, position: Int) : Unit
    }
    lateinit var listener: OnItemClickListener
    //1.외부에서 받은 리스너를 보관하는 녀석
    fun setOnItemClickListener (listener: OnItemClickListener) {
        this.listener = listener
    }



    interface OnItemLongClickListener {
        fun onItemLongClick(view : View, position: Int) : Boolean
    }
    lateinit var longlistener: OnItemLongClickListener
    fun setOnItemLongClickListener (listener: OnItemLongClickListener) {
        this.longlistener = listener
    }


}