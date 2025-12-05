package polymorphia.artifacts;

import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class FoodFactory {
    private static final Random random = new Random();

    private static final double MINIMUM_FOOD_VALUE = 1.0;
    private static final double MAXIMUM_FOOD_VALUE = 2.0;

    private static final String[] FOOD_NAMES = new String[]{
            "cupcake", "apple", "banana", "steak", "salad", "fries", "burger", "pizza", "eggs",
            "bacon", "muffin", "donut", "chicken", "pasta", "rice", "sushi", "taco", "burrito",
            "nachos", "chips"};

    private static double getRandomFoodValue() {
        return random.nextDouble(MINIMUM_FOOD_VALUE, MAXIMUM_FOOD_VALUE);
    }

    private static String getRandomFoodName() {
        return FOOD_NAMES[random.nextInt(FOOD_NAMES.length)];
    }

    public Food createFood(String name, double healthValue) {
        return new Food(name, healthValue);
    }

    public Food createFood(String name) {
        return new Food(name, getRandomFoodValue());
    }

    public Food createFood() {
        return createFood(getRandomFoodName(), getRandomFoodValue());
    }

    public List<Food> createFood(int numberOfItems) {
        return IntStream.range(0, numberOfItems)
                .mapToObj(_ -> createFood())
                .toList();
    }

}
