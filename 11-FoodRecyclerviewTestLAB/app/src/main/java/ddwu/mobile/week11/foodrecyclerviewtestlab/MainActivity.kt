package ddwu.mobile.week11.foodrecyclerviewtestlab

import android.content.DialogInterface
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import ddwu.mobile.week11.foodrecyclerviewtestlab.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)

        //데이터 준비
        val foods = FoodDao().foods

        //어댑터 생성
        val adapter = FoodAdapter(foods)

        //레이아웃매니저 생성 및 설정
        val layoutManager = LinearLayoutManager(this)
        layoutManager.orientation = LinearLayoutManager.VERTICAL

        binding.recyclerView.layoutManager = layoutManager
        binding.recyclerView.adapter = adapter

        val listener = object : FoodAdapter.OnItemClickListener {
            override fun onItemClick(view: View, position: Int) {
                Toast.makeText(this@MainActivity, "${foods[position]}", Toast.LENGTH_SHORT).show()
            }
        }
        adapter.setOnItemClickListener(listener)

        val longlistener = object : FoodAdapter.OnItemLongClickListener {
            override fun onItemLongClick(view: View, position: Int) : Boolean {
                val builder: AlertDialog.Builder = AlertDialog.Builder(view.context).apply {
                    title = "삭제 확인"
                    setMessage("삭제하시겠습니까?")
                    setPositiveButton("확인") { dialogInterface: DialogInterface, which: Int ->
                        foods.removeAt(position)
                        adapter.notifyDataSetChanged() //원본데이터 삭제후 재시동
                    }
                    setNegativeButton("취소", null)
                }
                builder.show()
                return true
            }
        }
        adapter.setOnItemLongClickListener(longlistener)

    }



}