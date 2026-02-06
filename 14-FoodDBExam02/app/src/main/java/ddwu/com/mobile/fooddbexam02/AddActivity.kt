package ddwu.com.mobile.fooddbexam02

import android.content.ContentValues
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import ddwu.com.mobile.fooddbexam02.data.FoodDBHelper
import ddwu.com.mobile.fooddbexam02.data.FoodDto
import ddwu.com.mobile.fooddbexam02.databinding.ActivityAddBinding

class AddActivity : AppCompatActivity() {

    val addBinding by lazy {
        ActivityAddBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(addBinding.root)

        /*EditText에서 값을 읽어와 DB에 저장*/
        addBinding.btnAddFood.setOnClickListener{
            val food = addBinding.etAddFood.text.toString()
            val country = addBinding.etAddCountry.text.toString()
            val rating = addBinding.etAddRating.text.toString()

            when {
                food.isEmpty() -> Toast.makeText(this, "제목을 입력하세요", Toast.LENGTH_SHORT).show()
                country.isEmpty() -> Toast.makeText(this, "감독을 입력하세요", Toast.LENGTH_SHORT).show()
                rating.isEmpty() -> Toast.makeText(this, "평점을 입력하세요", Toast.LENGTH_SHORT).show()

                else -> {
                    if (addFood(FoodDto(0, food, country, rating)) > 0) {
                        setResult(RESULT_OK)
                    } else {
                        setResult(RESULT_CANCELED)
                    }
                    finish()
                }
            }
        }

        addBinding.btnAddCancel.setOnClickListener{
            setResult(RESULT_CANCELED)
            finish()
        }

    }

    fun addFood(newDto : FoodDto) : Long {
        val helper = FoodDBHelper(this)
        val db = helper.writableDatabase

        val newValue = ContentValues()
        newValue.put(FoodDBHelper.COL_FOOD, newDto.food)
        newValue.put(FoodDBHelper.COL_COUNTRY, newDto.country)
        newValue.put(FoodDBHelper.COL_RATING, newDto.rating)


        val newCount = db.insert(FoodDBHelper.TABLE_NAME, null, newValue)

        helper.close()

        return newCount
    }

}