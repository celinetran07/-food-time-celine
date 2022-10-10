package ca.dawson511.wheretoeat

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.dawson511.wheretoeat.databinding.ActivityFoodListBinding
import java.util.*
import kotlin.collections.ArrayList


class FoodList : AppCompatActivity() {

    private lateinit var binding: ActivityFoodListBinding
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFoodListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val list = intent?.extras?.getSerializable("foodArray") as ArrayList<Food>

        recyclerView = findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        var adapter = FoodListAdapter(list)
        recyclerView.adapter = adapter

        //Adds the food specified in the text box to the list, then update textview
        binding.addButton.setOnClickListener {
            //gets user input and capitalizes it
            val userInput = binding.newFoodText.text.toString()
                .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

            var newFood = Food(userInput, R.drawable.default_food)
           
            //if the user input is not one of the initial foods, the image is the default, otherwise, assign the right image
            when (userInput){
                "Burgers" -> newFood = Food(userInput, R.drawable.burgers)
                "Pizza" -> newFood = Food(userInput, R.drawable.pizza)
                "Poutine" -> newFood = Food(userInput, R.drawable.poutine)
                "Salad" -> newFood = Food(userInput, R.drawable.salad)
                "Sushi" -> newFood = Food(userInput, R.drawable.sushi)
            }
            list.add(newFood)
            binding.newFoodText.text = null
            adapter.notifyItemInserted(list.size-1)
        }

        //Removes the food specified in the text box from the list (if possible), the update textview
//        binding.removeButton.setOnClickListener {
//            val userInput = binding.newFoodText.text.toString()
//                .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
//            //check if item is in the list, if yes remove, else do nothing.
//            if(list.map {it.foodText}.contains(userInput)){
//                var item = list.filter{it.foodText == userInput}[0]
//                list.remove(item)
//            }
//        }

        //save button
        binding.saveButton.setOnClickListener{
            val intent = Intent()
            intent.putExtra("NewFoodArray", list)
            setResult(Activity.RESULT_OK,intent)
            println("inside food list: "+list.toString())
            finish()
        }
    }

}