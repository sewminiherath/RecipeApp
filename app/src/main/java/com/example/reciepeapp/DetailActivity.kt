package com.example.reciepeapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
class DetailActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val recipeId = intent.getIntExtra(EXTRA_RECIPE_ID, 0)
        val recipeName = intent.getStringExtra(EXTRA_RECIPE_NAME) ?: ""
        val recipeImage = intent.getStringExtra(EXTRA_RECIPE_IMAGE) ?: ""

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.title = recipeName

        findViewById<ImageButton>(R.id.imgToolbarBtnBack).setOnClickListener { finish() }

        val imgItem = findViewById<ImageView>(R.id.imgItem)
        val options = RequestOptions()
            .transform(CenterCrop(), RoundedCorners(resources.getDimensionPixelSize(R.dimen._10sdp)))
            .placeholder(R.drawable.bg_splash)
            .error(R.drawable.bg_splash)
        if (recipeImage.isNotBlank()) {
            Glide.with(this).load(recipeImage).apply(options).into(imgItem)
        } else {
            Glide.with(this).load(R.drawable.bg_splash).into(imgItem)
        }

        findViewById<TextView>(R.id.tvCategory).text = recipeName
        findViewById<TextView>(R.id.tvTime).text = "30 min"
        findViewById<TextView>(R.id.tvCal).text = "247 cals"
        findViewById<TextView>(R.id.tvServing).text = "3 Persons"
        findViewById<TextView>(R.id.tvIngredients).text = "• Ingredients for $recipeName will load here."
        findViewById<TextView>(R.id.tvInstructions).text = "Step 1: Prepare $recipeName.\n\nStep 2: Follow your recipe."
    }

    companion object {
        const val EXTRA_RECIPE_ID = "extra_recipe_id"
        const val EXTRA_RECIPE_NAME = "extra_recipe_name"
        const val EXTRA_RECIPE_IMAGE = "extra_recipe_image"
    }
}
