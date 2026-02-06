package ddwu.com.mobile.foodexam

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import ddwu.com.mobile.foodexam.databinding.ActivityAddFoodBinding

class AddFoodActivity : AppCompatActivity() {
    val TAG = "AddFoodActivity"

    val addBinding by lazy {
        ActivityAddFoodBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(addBinding.root)


        addBinding.btnSave.setOnClickListener {
            val dto = FoodDto(addBinding.etNewFood.text.toString(), addBinding.etCountry.text.toString())

            val resultIntent = Intent()
            resultIntent.putExtra("food", dto.food)
            resultIntent.putExtra("country", dto.country)
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        addBinding.btnCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}