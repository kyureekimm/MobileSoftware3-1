package ddwu.com.mobile.foodexam

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import ddwu.com.mobile.foodexam.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    val TAG = "MainActivity"
    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    val ADDFODD_ACTIVITY_CODE = 100
    val foods = FoodDao().foods
    val adapter = FoodAdapter(foods)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)



        val layoutManager = LinearLayoutManager(this)
        layoutManager.orientation = LinearLayoutManager.VERTICAL



        binding.recyclerView.layoutManager = layoutManager
        binding.recyclerView.adapter = adapter

        // btnAdd를 클릭하면 AddFoodActivity 실행

        binding.btnAdd.setOnClickListener {
            val intent = Intent(this, AddFoodActivity::class.java)
            startActivityForResult(intent, ADDFODD_ACTIVITY_CODE)
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(requestCode ==ADDFODD_ACTIVITY_CODE) {
            when(resultCode) {
                RESULT_OK -> {
                    if (data != null) {
                        val food = data.getStringExtra("food")
                        val country = data.getStringExtra("country")
                        if (food != null && country != null) {
                            val newFood = FoodDto(food, country)
                            foods.add(newFood)
                            adapter.notifyDataSetChanged()
                        }
                    }
                }
                RESULT_CANCELED -> {
                    // 사용자가 입력을 취소한 경우 처리
                }
            }
        }
    }
}