package ddwu.mobile.week07.dialogtest

import android.content.DialogInterface
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ddwu.mobile.week07.dialogtest.databinding.ActivityMainBinding
import ddwu.mobile.week07.dialogtest.databinding.DialogLayoutBinding

class MainActivity : AppCompatActivity() {

    val mainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    var selectedIndex = 0  //멤버변수
    var selectedItems = booleanArrayOf(false, false, false, false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(mainBinding.root)

        mainBinding.button.setOnClickListener {
            //onClick 인터페이스 재정의. <- 클래스 생성 <- 클래스 객체 생성
            val onOnClick = object : DialogInterface.OnClickListener {
                override fun onClick(p0: DialogInterface?, which: Int) {
                    Toast.makeText(this@MainActivity, "확인!",Toast.LENGTH_SHORT).show()
                }
            }

            val dialogBinding = DialogLayoutBinding.inflate(layoutInflater)

            //람다 함수 형식
            //{ 매개변수 -> 실행부분}
           /*  { p0: DialogInterface?, which: Int
                -> Toast.makeText(this@MainActivity, "확인!",Toast.LENGTH_SHORT).show() }*/

            //객체 생성 -> builder 에 넣음
            //AlertDialog.Builder클래스는 AlertDialog 클래스의 내부클래스
            val builder : AlertDialog.Builder = AlertDialog.Builder(this).apply {
                setTitle("대화상자 제목")
                //setMessage("대화상자 메시지")
               /* setItems(R.array.foods) {
                    dialogInterface: DialogInterface?, idx: Int  ->
                    val foods = resources.getStringArray(R.array.foods)
                    Toast.makeText(this@MainActivity, "${foods[idx]}", Toast.LENGTH_SHORT).show()
                    Log.d("MainActivity", "${foods[idx]}")
                }*/

               /* setSingleChoiceItems(R.array.foods, selectedIndex) {
                        dialogInterface: DialogInterface?, idx: Int
                        ->
                        selectedIndex = idx
                }*/

                /*setMultiChoiceItems(R.array.foods, selectedItems )
                {
                    dialogInterface : DialogInterface?, idx : Int, isChecked : Boolean
                        ->
                    selectedItems[idx] = isChecked
                }*/

                setView(dialogBinding.root)

                setIcon(R.mipmap.ic_launcher)
                setPositiveButton("확인") { p0: DialogInterface?, which: Int ->
                    Log.d("MainActivity", "${dialogBinding.etProduct.text}")
//                    Log.d("MainActivity", "${selectedItems.toList()}")

//                    val foods = resources.getStringArray(R.array.foods)
//                    Log.d("MainActivity", "${foods[selectedIndex]}")
                }

                setNeutralButton("대기", null)
                setNegativeButton("취소") {
                    p0: DialogInterface?, which: Int
                    ->
                    Toast.makeText(this@MainActivity, "취소여!!",Toast.LENGTH_SHORT).show()
                }
                setCancelable(false) //사용자가 버튼을 눌러야 넘어감. 이전 안됨.

            }

            builder.show()
        }
    }


}

