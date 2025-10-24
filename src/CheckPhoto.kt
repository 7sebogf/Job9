interface CheckPhoto {
    var checkPhotoCount: Int
    var discountCount: Int
    var totalDiscount: Double
    fun showCheckPhoto()
    fun getCheckPhotoStatistics(): String
}