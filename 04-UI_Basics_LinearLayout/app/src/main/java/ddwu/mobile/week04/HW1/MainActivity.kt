package ddwu.mobile.week04.HW1

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.linear_layout)
    }

    fun onClick1(view : View) {
        val editName : EditText = findViewById(R.id.etName)
        val editPhone : EditText = findViewById(R.id.etPhone)
        val text : String = "안녕하세요, 저는 "+editName.text+" 입니다. 전화번호는 "+editPhone.text+" 입니다."

        Toast.makeText(this, text, Toast.LENGTH_LONG).show()
    }

    fun onClick2(view : View) {
        finish()
    }
}