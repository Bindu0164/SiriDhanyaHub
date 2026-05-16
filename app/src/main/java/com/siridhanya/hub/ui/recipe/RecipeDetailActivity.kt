package com.siridhanya.hub.ui.recipe

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.siridhanya.hub.R

class RecipeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_detail)

        val textView = findViewById<TextView>(R.id.recipeTitle)
        textView.text = "Millet Recipe Details"
    }
}