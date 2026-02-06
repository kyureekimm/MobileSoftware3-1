// 과제명: 영화 정보 관리 앱
// 분반: 02 분반
// 학번: 20220746
// 성명: 김규리
// 제출일: 2024년 6월 25일
package ddwu.com.mobile.finalreport

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import ddwu.com.mobile.finalreport.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val TAG = "MainActivity"
    val REQ_ADD = 100
    val REQ_UPDATE = 200

    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    lateinit var movies : ArrayList<MovieDto>

    val movieDao by lazy {
        MovieDao(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        /*RecyclerView 의 layoutManager 지정*/
        binding.rvMovies.layoutManager = LinearLayoutManager(this).apply {
            orientation = LinearLayoutManager.VERTICAL
        }


        movies = movieDao.getAllFoods()
        val adapter = MovieAdapter(movies)
        binding.rvMovies.adapter = adapter

        adapter.setOnItemLongClickListener( object: MovieAdapter.OnItemLongClickListener {
            override fun onItemLongClick(view: View, position: Int): Boolean {
                val movieToDelete = movies[position] // 삭제할 영화 항목 가져오기

                AlertDialog.Builder(this@MainActivity)
                    .setTitle("삭제 확인")
                    .setMessage("영화 '${movieToDelete.title}'를 삭제하시겠습니까?")
                    .setPositiveButton("삭제") { dialog, which ->
                        if (movieDao.deleteFood(movieToDelete) > 0) {
                            movies.clear() // 기존 항목 제거
                            movies.addAll(movieDao.getAllFoods()) // 새로운 항목 추가
                            binding.rvMovies.adapter?.notifyDataSetChanged() // RecyclerView 갱신
                        }
                    }
                    .setNegativeButton("취소", null)
                    .show()
                return true
            }
        })

        adapter.setOnItemClickListener(object : MovieAdapter.OnItemClickListener {
            override fun onItemClick(view: View, position: Int) {
                val intent = Intent(this@MainActivity, UpdateActivity::class.java)
                intent.putExtra("dto", movies.get(position) )
                startActivityForResult(intent, REQ_UPDATE)
            }
        })
    }

    override fun onResume() {
        super.onResume()
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            REQ_UPDATE -> {
                if (resultCode == RESULT_OK) {
                    movies.clear()
                    movies.addAll(movieDao.getAllFoods())
                    binding.rvMovies.adapter?.notifyDataSetChanged()
                } else {
                    Toast.makeText(this@MainActivity, "취소됨", Toast.LENGTH_SHORT).show()
                }
            }
            REQ_ADD -> {
                if (resultCode == RESULT_OK) {
                    movies.clear()
                    movies.addAll(movieDao.getAllFoods())
                    binding.rvMovies.adapter?.notifyDataSetChanged()
                } else {
                    Toast.makeText(this@MainActivity, "취소됨", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }



    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.addItem -> {
                // 추가 액티비티 호출
                val intent = Intent(this@MainActivity, AddActivity::class.java)
                startActivityForResult(intent, REQ_ADD)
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