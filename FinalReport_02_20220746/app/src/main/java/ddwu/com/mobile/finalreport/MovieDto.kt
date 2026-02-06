package ddwu.com.mobile.finalreport

import java.io.Serializable

data class MovieDto(val id: Int, var title: String, var director: String, var rating: String,
                    var actor: String, var released: String, var genre: String, var detail: String) :
    Serializable {
    override fun toString() = "$id "
}
