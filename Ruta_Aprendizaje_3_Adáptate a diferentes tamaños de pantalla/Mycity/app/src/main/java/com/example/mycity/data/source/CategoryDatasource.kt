package com.example.mycity.data.source

import com.example.mycity.R
import com.example.mycity.R.drawable.coffee_shop
import com.example.mycity.R.drawable.park
import com.example.mycity.R.drawable.restaurant
import com.example.mycity.data.model.Category

class CategoryDatasource {
    val listOfCategories = listOf(
        Category(
            categoryId = 1,
            imageId = coffee_shop,
            desId = R.string.coffee_shops
        ),
        Category(
            categoryId = 2,
            imageId = restaurant,
            desId = R.string.restaurants
        ),
        Category(
            categoryId = 3,
            imageId = R.drawable.kid,
            desId = R.string.kid_places
        ),
        Category(
            categoryId = 4,
            imageId = park,
            desId = R.string.parks
        ),
        Category(
            categoryId = 5,
            imageId = R.drawable.shopping_center,
            desId = R.string.shopping_centers
        ),
    )
}