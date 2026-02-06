package ddwu.com.mobile.finalreport

import android.content.ContentValues
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ddwu.com.mobile.finalreport.databinding.ActivityAddBinding


class AddActivity : AppCompatActivity() {

    val addBinding by lazy {
        ActivityAddBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(addBinding.root)

        /*EditText에서 값을 읽어와 DB에 저장*/
        addBinding.btnAddMovie.setOnClickListener{
            val title = addBinding.etAddTitle.text.toString()
            val director = addBinding.etAddDirector.text.toString()
            val rating = addBinding.etAddRating.text.toString()
            val actor = addBinding.etAddActor.text.toString()
            val released = addBinding.etAddDate.text.toString()
            val detail = addBinding.etAddDetail.text.toString()
            val genre = addBinding.etAddGenre.text.toString()

            when {
                title.isEmpty() -> Toast.makeText(this, "제목을 입력하세요", Toast.LENGTH_SHORT).show()
                director.isEmpty() -> Toast.makeText(this, "감독을 입력하세요", Toast.LENGTH_SHORT).show()
                rating.isEmpty() -> Toast.makeText(this, "평점을 입력하세요", Toast.LENGTH_SHORT).show()

                else -> {
                    if (addMovie(MovieDto(0, title, director, rating, actor, released, genre, detail)) > 0) {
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

    fun addMovie(newDto : MovieDto) : Long {
        val helper = MovieDBHelper(this)
        val db = helper.writableDatabase

        val newValue = ContentValues()
        newValue.put(MovieDBHelper.COL_TITLE, newDto.title)
        newValue.put(MovieDBHelper.COL_DIRECTOR, newDto.director)
        newValue.put(MovieDBHelper.COL_RATING, newDto.rating)
        newValue.put(MovieDBHelper.COL_ACTOR, newDto.actor)
        newValue.put(MovieDBHelper.COL_RELEASED, newDto.released)
        newValue.put(MovieDBHelper.COL_DETAIL, newDto.detail)
        newValue.put(MovieDBHelper.COL_GENRE, newDto.genre)


        val newCount = db.insert(MovieDBHelper.TABLE_NAME, null, newValue)

        helper.close()

        return newCount
    }

}