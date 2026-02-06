package ddwu.com.mobile.finalreport


import android.annotation.SuppressLint
import android.content.Context
import android.provider.BaseColumns

class MovieDao (val context: Context){

    fun deleteFood(dto: MovieDto) : Int {
        val helper = MovieDBHelper(context)
        val db = helper.writableDatabase

        val whereClause = "${BaseColumns._ID}=?"
        val whereArgs = arrayOf(dto.id.toString())

        return db.delete(MovieDBHelper.TABLE_NAME, whereClause, whereArgs)
    }


    @SuppressLint("Range")
    fun getAllFoods() : ArrayList<MovieDto> {
        val helper = MovieDBHelper(context)
        val db = helper.readableDatabase
//        val cursor = db.rawQuery("SELECT * FROM ${FoodDBHelper.TABLE_NAME}", null)
        val cursor = db.query(MovieDBHelper.TABLE_NAME, null, null, null, null, null, null)

        val foods = arrayListOf<MovieDto>()
        with (cursor) {
            while (moveToNext()) {
                val id = getInt( getColumnIndex(BaseColumns._ID) )
                val title = getString ( getColumnIndex(MovieDBHelper.COL_TITLE) )
                val director = getString ( getColumnIndex(MovieDBHelper.COL_DIRECTOR) )
                val rating = getString(getColumnIndex(MovieDBHelper.COL_RATING))
                val actor = getString ( getColumnIndex(MovieDBHelper.COL_ACTOR) )
                val released = getString ( getColumnIndex(MovieDBHelper.COL_RELEASED) )
                val genre = getString( getColumnIndex(MovieDBHelper.COL_GENRE))
                val detail = getString ( getColumnIndex(MovieDBHelper.COL_DETAIL) )


                val dto = MovieDto(id, title, director, rating, actor, released, genre, detail)
                foods.add(dto)
            }
        }
        return foods
    }

}