package ddwu.com.mobile.fooddbexam02

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.BaseColumns
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import ddwu.com.mobile.fooddbexam02.data.FoodDBHelper
import ddwu.com.mobile.fooddbexam02.data.FoodDao
import ddwu.com.mobile.fooddbexam02.data.FoodDto
import ddwu.com.mobile.fooddbexam02.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val TAG = "MainActivity"
    val REQ_ADD = 100
    val REQ_UPDATE = 200

    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    lateinit var foods : ArrayList<FoodDto>

    val foodDao by lazy {
        FoodDao(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        /*RecyclerView 의 layoutManager 지정*/
        binding.rvFoods.layoutManager = LinearLayoutManager(this).apply {
            orientation = LinearLayoutManager.VERTICAL
        }


        foods = foodDao.getAllFoods()               // DB 에서 모든 food를 가져옴
        val adapter = FoodAdapter(foods)        // adapter 에 데이터 설정
        binding.rvFoods.adapter = adapter   // RecylcerView 에 adapter 설정

//        binding.btnAdd.setOnClickListener {
//            // 추가 액티비티 호출
//            val intent = Intent(this@MainActivity, AddActivity::class.java)
//            startActivityForResult(intent, REQ_ADD)      // 수정결과를 받아오도록 Activity 호출
//        }

        adapter.setOnItemLongClickListener( object: FoodAdapter.OnItemLongClickListener {
            override fun onItemLongClick(view: View, position: Int): Boolean {
                val foodToDelete = foods[position] // 삭제할 영화 항목 가져오기

                AlertDialog.Builder(this@MainActivity)
                    .setTitle("삭제 확인")
                    .setMessage("영화 '${foodToDelete.food}'를 삭제하시겠습니까?")
                    .setPositiveButton("삭제") { dialog, which ->
                        // 현재 항목 DB 삭제 ID 기준
                        if (foodDao.deleteFood(foodToDelete) > 0) {
//
//                            foods.remove(foodToDelete)
//                            adapter.notifyDataSetChanged()
                            // 삭제 성공 시 화면 갱신
                            foods.clear() // 기존 항목 제거
                            foods.addAll(foodDao.getAllFoods()) // 새로운 항목 추가
                            binding.rvFoods.adapter?.notifyDataSetChanged() // RecyclerView 갱신
                        }
                    }
                    .setNegativeButton("취소", null)
                    .show()
                return true
            }
        })

        adapter.setOnItemClickListener(object : FoodAdapter.OnItemClickListener {
            override fun onItemClick(view: View, position: Int) {
                val intent = Intent(this@MainActivity, UpdateActivity::class.java)
                intent.putExtra("dto", foods.get(position) )   // 클릭한 RecyclerView 항목 위치의 dto 전달
                startActivityForResult(intent, REQ_UPDATE)      // 수정결과를 받아오도록 Activity 호출
            }
        })
    }

    override fun onResume() {
        super.onResume()
//        binding.rvFoods.adapter?.notifyDataSetChanged()   // 액티비티가 보일 때마다 RecyclerView 를 갱신하고자 할 경우
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            REQ_UPDATE -> {
                if (resultCode == RESULT_OK) {
                    foods.clear()                       // 기존 항목 제거
                    foods.addAll(foodDao.getAllFoods())         // 항목 추가
                    binding.rvFoods.adapter?.notifyDataSetChanged()      // RecyclerView 갱신
                } else {
                    Toast.makeText(this@MainActivity, "취소됨", Toast.LENGTH_SHORT).show()
                }
            }
            REQ_ADD -> {
                if (resultCode == RESULT_OK) {
                    foods.clear()                       // 기존 항목 제거
                    foods.addAll(foodDao.getAllFoods())         // 항목 추가
                    binding.rvFoods.adapter?.notifyDataSetChanged()      // RecyclerView 갱신
                } else {
                    Toast.makeText(this@MainActivity, "취소됨", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }



    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
        // Log.d(TAG,"옵션메뉴 확인")
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.addItem -> {
                // 추가 액티비티 호출
                val intent = Intent(this@MainActivity, AddActivity::class.java)
                startActivityForResult(intent, REQ_ADD) // 추가 결과를 받아오도록 Activity 호출
                return true
            }
            R.id.item02 -> {
                val intent = Intent(this@MainActivity, IntroduceActivity::class.java)
                startActivity(intent)
                return true
            }
            R.id.closeItem -> {
                // 앱 종료 확인 다이얼로그 표시
                AlertDialog.Builder(this)
                    .setTitle("앱 종료")
                    .setMessage("앱을 종료하시겠습니까?")
                    .setPositiveButton("종료") { dialog, which ->
                        finishAffinity() // 앱 완전 종료
                    }
                    .setNegativeButton("취소", null)
                    .show()
                return true
            }
            else -> return super.onOptionsItemSelected(item)
        }
    }





}