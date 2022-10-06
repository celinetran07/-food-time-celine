package ca.dawson511.wheretoeat


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ca.dawson511.wheretoeat.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val foodArr = arrayListOf<Food>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        createFoodArray()
        getRandomFood()

        //add listener for re-roll button which calls function
        val rerollBtn = binding.tryAgain
        rerollBtn.setOnClickListener { getRandomFood() }
    }

    private fun createFoodArray(){
        val foodArrString: Array<String> = resources.getStringArray(R.array.foods)
        val f1 = Food(foodArrString[0], R.drawable.sushi)
        val f2 = Food(foodArrString[1], R.drawable.pizza)
        val f3 = Food(foodArrString[2], R.drawable.burgers)
        val f4 = Food(foodArrString[3], R.drawable.salad)
        val f5 = Food(foodArrString[4], R.drawable.poutine)
        foodArr.add(f1)
        foodArr.add(f2)
        foodArr.add(f3)
        foodArr.add(f4)
        foodArr.add(f5)
    }

    private fun getRandomFood() {
        shuffleFood()
        val foodText = binding.foodText
        val foodImage = binding.foodImage
        foodImage.setImageResource(foodArr[0].foodImage)
        foodText.text = foodArr[0].foodText
    }

    private fun shuffleFood() {
        foodArr.shuffle()
    }
}