package ca.dawson511.wheretoeat


import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import ca.dawson511.wheretoeat.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var foodArr = arrayListOf<Food>()
    private val getResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
            if (result != null && result.resultCode == Activity.RESULT_OK) {
                foodArr = result.data?.getSerializableExtra("NewFoodArray") as ArrayList<Food>

                println("outside, in the main "+foodArr.toString())
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        createFoodArray()
        setRandomFood()

        // click listener for re-roll button
        val rerollBtn = binding.tryAgain
        rerollBtn.setOnClickListener { setRandomFood() }

        //click listener for more info. button
        val moreInfoBtn = binding.searchButton
        moreInfoBtn.setOnClickListener { searchFood() }

        //implement intent that calls FoodList class
        val changeListBtn = binding.editListButton
        changeListBtn.setOnClickListener { launchFoodList() }
    }

    private fun createFoodArray() {
        val foodArrString: Array<String> = resources.getStringArray(R.array.foods)
        val sushi = Food(foodArrString[0], R.drawable.sushi)
        val pizza = Food(foodArrString[1], R.drawable.pizza)
        val burgers = Food(foodArrString[2], R.drawable.burgers)
        val salad = Food(foodArrString[3], R.drawable.salad)
        val poutine = Food(foodArrString[4], R.drawable.poutine)
        val noodles = Food(foodArrString[5], R.drawable.noodles)
        val pancakes = Food(foodArrString[6], R.drawable.pancakes)
        foodArr.add(sushi)
        foodArr.add(pizza)
        foodArr.add(burgers)
        foodArr.add(salad)
        foodArr.add(poutine)
        foodArr.add(noodles)
        foodArr.add(pancakes)
    }

    private fun setRandomFood() {
        shuffleFood()
        binding.foodImage.setImageResource(foodArr[0].foodImage)
        binding.foodText.text = foodArr[0].foodText
    }

    private fun shuffleFood() {
        foodArr.shuffle()
    }

    private fun searchFood() {
        val currentFood = binding.foodText.text.toString()
        val intent =
            Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=$currentFood"))
        startActivity(intent)
    }

    private fun launchFoodList() {
        val intent = Intent(this, FoodList::class.java)
        intent.putExtra("foodArray", foodArr)
        getResult.launch(intent)
    }
}