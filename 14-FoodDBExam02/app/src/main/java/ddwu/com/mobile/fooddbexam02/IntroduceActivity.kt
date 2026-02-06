package ddwu.com.mobile.fooddbexam02

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ddwu.com.mobile.fooddbexam02.databinding.ActivityIntroduceBinding

class IntroduceActivity : AppCompatActivity() {

    val introduceBinding by lazy {
        ActivityIntroduceBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(introduceBinding.root)

        introduceBinding.btnClose.setOnClickListener{
            finish()
        }
    }
}