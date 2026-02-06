package ddwu.com.mobile.finalreport

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import android.util.Log


class MovieDBHelper(context: Context?) : SQLiteOpenHelper(context, DB_NAME, null, 1) {
    val TAG = "FoodDBHelper"

    companion object {
        const val DB_NAME = "movie_db"

        const val TABLE_NAME = "movie_table"

        const val COL_TITLE = "title"
        const val COL_DIRECTOR = "director"
        const val COL_RATING = "rating"
        const val COL_ACTOR = "actor"
        const val COL_RELEASED = "released"
        const val COL_DETAIL = "detail"
        const val COL_GENRE = "genre"
    }

    override fun onCreate(db: SQLiteDatabase?) {

            val CREATE_TABLE =
                "CREATE TABLE $TABLE_NAME ( ${BaseColumns._ID} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "$COL_TITLE TEXT, $COL_DIRECTOR TEXT, $COL_RATING TEXT, " +
                        "$COL_ACTOR TEXT, $COL_RELEASED TEXT, $COL_DETAIL TEXT, " +
                        "$COL_GENRE TEXT)"
            Log.d(TAG, CREATE_TABLE)    // SQL 문장이 이상 없는지 Log에서 확인 필요
            db?.execSQL(CREATE_TABLE)

            /*샘플 데이터 - 필요할 경우 실행*/
            db?.execSQL("INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_DIRECTOR, $COL_RATING, $COL_ACTOR, $COL_RELEASED, $COL_DETAIL, $COL_GENRE) VALUES ('조커', '토드 필립스', '8.9', '호아킨 피닉스', '2019년 10월 12일', '사회적 소외와 차별을 느끼고 정신 질환을 앓고있는 아서 플렉이 사회에 폭력을 분출하는 범죄자 조커가 된다.', '스릴러, 드라마')")
            db?.execSQL("INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_DIRECTOR, $COL_RATING, $COL_ACTOR, $COL_RELEASED, $COL_DETAIL, $COL_GENRE) VALUES ('다크나이트','크리스토퍼 놀란', '9.5', '크리스찬 베일', '2008년 8월 6일', '고담시의 범죄 조직은 배트맨을 제거하기 위해 조커를 끌어들이며 고담시 전체가 깊은 혼돈 속으로 빠져든다. 배트맨은 사상 최악의 악당 조커를 막기 위한 대결이 시작된다.', '액션, 범죄, 드라마, 미스터리')")
            db?.execSQL("INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_DIRECTOR, $COL_RATING, $COL_ACTOR, $COL_RELEASED, $COL_DETAIL, $COL_GENRE) VALUES ('스파이더맨: 노웨이홈','존 왓츠', '9.0', '톰 홀랜드', '2021년 12월 15일', '‘미스테리오’의 계략으로 세상에 정체가 탄로난 스파이더맨 ‘피터 파커’는 하루 아침에 평범한 일상을 잃게 된다. 문제를 해결하기 위해 ‘닥터 스트레인지’를 찾아가 도움을 청하지만 뜻하지 않게 멀티버스가 열리면서 각기 다른 차원의 불청객들이 나타난다. ‘닥터 옥토퍼스’를 비롯해 스파이더맨에게 깊은 원한을 가진 숙적들의 강력한 공격에 ‘피터 파커’는 사상 최악의 위기를 맞게 된다.', '액션, 모험, SF')")
            db?.execSQL("INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_DIRECTOR, $COL_RATING, $COL_ACTOR, $COL_RELEASED, $COL_DETAIL, $COL_GENRE) VALUES ('판의 미로','기예르모 델 토로', '9.1', '이바나 바쿠에로', '2006년 11월 30일', '1944년 스페인, 내전은 끝났지만 숲으로 숨은 시민군은 파시스트 정권에 계속해서 저항했고 그들을 진압하기 위해 정부군이 곳곳에 배치된다.', '판타지, 드라마')")
            db?.execSQL("INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_DIRECTOR, $COL_RATING, $COL_ACTOR, $COL_RELEASED, $COL_DETAIL, $COL_GENRE) VALUES ('그녀', '스파이크 존즈', '8.6', '호아킨 피닉스', '2014년 5월 22일', '다른 사람의 편지를 써주는 대필 작가로 일하고 있는 ‘테오도르’는 타인의 마음을 전해주는 일을 하고 있지만 정작 자신은 아내와 별거 중인 채 외롭고 공허한 삶을 살아가고 있다. 어느 날, 스스로 생각하고 느끼는 인공지능 운영체제 ‘사만다’를 만나게 되고, 자신의 말에 귀를 기울이며 이해해주는 ‘사만다’로 인해 조금씩 상처를 회복하고 행복을 되찾기 시작한 ‘테오도르’는 어느새 점점 그녀에게 사랑의 감정을 느끼게 된다.', '드라마, 로맨스')")

        }



    override fun onUpgrade(db: SQLiteDatabase?, oldVer: Int, newVer: Int) {
        val DROP_TABLE ="DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(DROP_TABLE)
        onCreate(db)
    }
}

