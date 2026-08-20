class FoodIngredientRunner
{
    public static void main(String[] values)
    {
        String foodName = "Gobi";

        String[] totalIngredient =
            FoodIngredient.findIngredientsByFood(foodName);

        int ingredients = totalIngredient.length;

        System.out.println("ingredients=" + ingredients);
    }
}