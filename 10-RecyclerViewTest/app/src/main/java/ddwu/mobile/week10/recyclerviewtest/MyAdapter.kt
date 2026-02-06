package ddwu.mobile.week10.recyclerviewtest

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

//list 가 원본데이터.
class MyAdapter(val context: Context, val layout: Int, val list : ArrayList<String>)
    : RecyclerView.Adapter< MyAdapter.MyViewHolder >(){

    override fun getItemCount(): Int {  //아이템 몇개 만들지.
        return list.size
    }
    //항목을 표시하는 layout생성 후 viewHoldr에 보관
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(context).inflate(layout, parent, false)
        Log.d("MyViewHolder", "onCreateViewHolder")
        return MyViewHolder(view)
    }
    //항목 뷰의 내용과 원본 데이터 연결
    //몇번째 원본데이터를 holder에 결합...
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.tvText.text = list[position]
        Log.d("MyViewHolder", "onBindViewHolder")
    }

    
    inner class MyViewHolder(view : View) : RecyclerView.ViewHolder(view) {
        val tvText = view.findViewById<TextView>(R.id.tvText)
        val etText = view.findViewById<TextView>(R.id.etText)
        init {
            view.setOnClickListener {
                Toast.makeText(view.context, "항목 $adapterPosition 터치@@", Toast.LENGTH_SHORT).show()
            }

            view.setOnLongClickListener{
                list.removeAt(adapterPosition)
                this@MyAdapter.notifyDataSetChanged()
                true
            }

            tvText.setOnClickListener{
                Toast.makeText(view.context, "항목 TextView 터치@@", Toast.LENGTH_SHORT).show()
            }
        }
    }

}