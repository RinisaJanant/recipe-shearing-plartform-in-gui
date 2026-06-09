import java.util.List;

public class Recipe {
    private String name;
    private String description;
    private List<Item> recipeItems;
    private int cookingTimeMinutes;
    private int prepTimeMinutes;
    private String recipeType;
    private int calories;
    private String difficultyLevel;
    private Review latestReview;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Item> getRecipeItems() {
        return recipeItems;
    }

    public void setRecipeItems(List<Item> recipeItems) {
        this.recipeItems = recipeItems;
    }

    public int getCookingTimeMinutes() {
        return cookingTimeMinutes;
    }

    public void setCookingTimeMinutes(int cookingTimeMinutes) {
        this.cookingTimeMinutes = cookingTimeMinutes;
    }

    public int getPrepTimeMinutes() {
        return prepTimeMinutes;
    }

    public void setPrepTimeMinutes(int prepTimeMinutes) {
        this.prepTimeMinutes = prepTimeMinutes;
    }

    public String getRecipeType() {
        return recipeType;
    }

    public void setRecipeType(String recipeType) {
        this.recipeType = recipeType;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public Review getLatestReview() {
        return latestReview;
    }

    public void setLatestReview(Review latestReview) {
        this.latestReview = latestReview;
    }

    @Override
    public String toString() {
        int totalTime = prepTimeMinutes + cookingTimeMinutes;
        return "Recipe: " + name + " (Total Time: " + totalTime + " mins) [" + recipeType + "]";
    }
}