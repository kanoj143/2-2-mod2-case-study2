package project.case_study2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import project.case_study2.adapter.RecipeAdapter
import project.case_study2.model.Recipe
import project.case_study2.utils.JsonLoader

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var toolbar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toolbar = findViewById(R.id.toolbar)
        recyclerView = findViewById(R.id.recyclerView)

        setSupportActionBar(toolbar)
        supportActionBar?.title = "Recipe Book"

        setupRecyclerView()
        loadRecipes()
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun loadRecipes() {
        val recipes = JsonLoader.loadRecipes(this)
        val adapter = RecipeAdapter(recipes) { recipe ->
            navigateToDetail(recipe)
        }
        recyclerView.adapter = adapter
    }

    private fun navigateToDetail(recipe: Recipe) {
        val intent = Intent(this, RecipeDetailActivity::class.java)
        intent.putExtra("recipe", recipe)
        startActivity(intent)
    }
}