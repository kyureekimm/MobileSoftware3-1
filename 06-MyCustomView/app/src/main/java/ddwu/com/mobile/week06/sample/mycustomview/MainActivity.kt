package ddwu.com.mobile.week06.sample.mycustomview

import android.content.DialogInterface
import android.graphics.Color
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import ddwu.com.mobile.week06.sample.mycustomview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val mainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    val selectedColor = booleanArrayOf(false, false, false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(mainBinding.root)

        mainBinding.myCustomView.setOnTouchListener { v, event ->
            mainBinding.myCustomView.posX = event.x
            mainBinding.myCustomView.posY = event.y
            mainBinding.myCustomView.invalidate()
            false
        }

        mainBinding.myCustomView.setOnLongClickListener {
            val builder : AlertDialog.Builder = AlertDialog.Builder(this).apply {
                setTitle("색상 선택")
                setIcon(R.mipmap.ic_launcher)
                setPositiveButton("확인")
                {
                    dlgInterface : DialogInterface?, idx : Int
                        ->
                    val color = resources.getStringArray(R.array.color)
                    mainBinding.myCustomView.paintColor = "${color[selectedColor]}"
                }
                setNegativeButton("취소", {
                        p0: DialogInterface?, which: Int
                    ->
                    Toast.makeText(this@MainActivity, "취소여!!", Toast.LENGTH_SHORT).show() })
                setCancelable(false) //사용자가 버튼을 눌러야 넘어감. 이전 안됨.
            }


//            mainBinding.myCustomView.paintColor = Color.BLACK
//            mainBinding.myCustomView.invalidate()
            true
        }

    }




       /* val myTouch = object : View.OnTouchListener {
            override fun onTouch(v: View?, event: MotionEvent?): Boolean {
                mainBinding.myCustomView.posX = event!!.x
                mainBinding.myCustomView.posY = event!!.y

                mainBinding.myCustomView.invalidate()

                return false
            }
        }

        val myLongClick = object: View.OnLongClickListener {
            override fun onLongClick(v: View?): Boolean {
                mainBinding.myCustomView.paintColor = Color.BLACK

                mainBinding.myCustomView.invalidate()
                return true
            }
        }

        mainBinding.myCustomView.setOnTouchListener(myTouch)
        mainBinding.myCustomView.setOnLongClickListener(myLongClick)*/

    }

}