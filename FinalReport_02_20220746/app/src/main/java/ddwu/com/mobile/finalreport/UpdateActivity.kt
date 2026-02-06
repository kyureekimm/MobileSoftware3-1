package ddwu.com.mobile.finalreport

import android.content.ContentValues
import android.os.Bundle
import android.provider.BaseColumns
import android.text.method.ScrollingMovementMethod
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import ddwu.com.mobile.finalreport.databinding.ActivityUpdateBinding

class UpdateActivity : AppCompatActivity() {

    val updateBinding by lazy {
        ActivityUpdateBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(updateBinding.root)

        /*RecyclerView 에서 선택하여 전달한 dto 를 확인*/
        val dto = intent.getSerializableExtra("dto") as MovieDto

        updateBinding.etUpdateDetail.movementMethod  = ScrollingMovementMethod()

       // updateBinding.etUpdateId.setText(dto.id.toString())     // XML 속성에서 편집금지로 지정하였음
        updateBinding.etUpdateTitle.setText(dto.title)
        updateBinding.etUpdateDirector.setText(dto.director)
        updateBinding.etUpdateRating.setText(dto.rating)
        updateBinding.etUpdateActor.setText(dto.actor)
        updateBinding.etUpdateDate.setText(dto.released)
        updateBinding.etUpdateGenre.setText(dto.genre)
        updateBinding.etUpdateDetail.setText(dto.detail)

        updateBinding.etUpdateTitle.addTextChangedListener {
            updateBinding.etUpdateTitle.hint = if (it.isNullOrEmpty()) dto.title else null
        }
        updateBinding.etUpdateDirector.addTextChangedListener {
            updateBinding.etUpdateDirector.hint = if (it.isNullOrEmpty()) dto.director else null
        }
        updateBinding.etUpdateRating.addTextChangedListener {
            updateBinding.etUpdateRating.hint = if (it.isNullOrEmpty()) dto.rating else null
        }

        updateBinding.btnUpdateMovie.setOnClickListener {
            val newTitle = updateBinding.etUpdateTitle.text.toString()
            val newDirector = updateBinding.etUpdateDirector.text.toString()
            val newRating = updateBinding.etUpdateRating.text.toString()
            val newActor = updateBinding.etUpdateActor.text.toString()
            val newReleased = updateBinding.etUpdateDate.text.toString()
            val newGenre = updateBinding.etUpdateGenre.text.toString()
            val newDetail = updateBinding.etUpdateDetail.text.toString()

            if (newTitle.isEmpty()) {
                Toast.makeText(this, "제목을 입력하세요", Toast.LENGTH_SHORT).show()
            } else if (newDirector.isEmpty()) {
                Toast.makeText(this, "감독을 입력하세요", Toast.LENGTH_SHORT).show()
            } else if (newRating.isEmpty()) {
                Toast.makeText(this, "평점을 입력하세요", Toast.LENGTH_SHORT).show()
            } else {
                val updatedDto = MovieDto(dto.id, newTitle, newDirector, newRating, newActor, newReleased, newGenre, newDetail)

                if (updateMovie(updatedDto) > 0) {
                    setResult(RESULT_OK)
                } else {
                    setResult(RESULT_CANCELED)
                }
                finish()
            }
        }

        updateBinding.btnUpdateCancel.setOnClickListener{
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    /*ID 에 해당하는 레코드를 찾아 dto 의 내용으로 수정*/
    fun updateMovie(dto: MovieDto): Int {
        val helper = MovieDBHelper(this)
        val db = helper.writableDatabase

        val updateValue = ContentValues()
        updateValue.put(MovieDBHelper.COL_TITLE, dto.title)
        updateValue.put(MovieDBHelper.COL_DIRECTOR, dto.director)
        updateValue.put(MovieDBHelper.COL_RATING, dto.rating)
        updateValue.put(MovieDBHelper.COL_ACTOR, dto.actor)
        updateValue.put(MovieDBHelper.COL_RELEASED, dto.released)
        updateValue.put(MovieDBHelper.COL_GENRE, dto.genre)
        updateValue.put(MovieDBHelper.COL_DETAIL, dto.detail)

        val whereClause = "${BaseColumns._ID}=?"
        val whereArgs = arrayOf(dto.id.toString())

        val resultCount =  db.update(MovieDBHelper.TABLE_NAME,
            updateValue, whereClause, whereArgs)

        helper.close()
        return resultCount
    }

}