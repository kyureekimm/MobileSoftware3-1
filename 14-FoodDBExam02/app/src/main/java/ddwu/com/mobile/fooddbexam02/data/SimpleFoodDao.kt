//package ddwu.com.mobile.fooddbexam02.data
//
//class SimpleFoodDao {
//    private val foods = ArrayList<FoodDto>()
//
//    init {
//        foods.add( FoodDto(1, "불고기", "한국", "5.0"))
//        foods.add( FoodDto(2, "비빔밥", "한국", "5.0") )
//        foods.add( FoodDto(3, "마라탕", "중국", "5.0") )
//        foods.add( FoodDto(4, "딤섬", "중국", "5.0") )
//        foods.add( FoodDto(5, "스시", "일본", "5.0") )
//        foods.add( FoodDto(6, "오코노미야키", "일본", "5.0") )
//    }
//
//    fun getAllFoods() : ArrayList<FoodDto> {
//        return foods
//    }
//
//    fun addNewFood(newFoodDto : FoodDto) {
//        foods.add(newFoodDto)
//    }
//
//    fun modifyFood(pos: Int, modifyFoodDto : FoodDto) {
//        foods.set(pos, modifyFoodDto)
//    }
//
//    fun removeFood(removeFoodDto : FoodDto) {
//        val index = foods.indexOf(removeFoodDto)
//        foods.removeAt(index)
//    }
//
//    fun getFoodByPos(pos : Int) = foods.get(pos)
//}