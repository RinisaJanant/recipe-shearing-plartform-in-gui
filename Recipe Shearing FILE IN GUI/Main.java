import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import java.awt.Font;

public class Main {
    
    private static List<User> userDatabase = new ArrayList<>();
    private static List<Recipe> recipeDatabase = new ArrayList<>();
    private static User currentUser = null; 
    public static void main(String[] args) {
       
        preloadData();

        while (true) {
            String[] options;
            String welcomeMessage;

            if (currentUser == null) {
                welcomeMessage = "Welcome to the Recipe Sharing Platform!\nYou are currently browsing as a Guest.";
                options = new String[]{"Browse Recipes", "Login", "Register", "Exit"};
            } else {
                welcomeMessage = "Welcome back, " + currentUser.getUsername() + " (" + currentUser.getCategory().getLevelName() + ")!";
                options = new String[]{"Browse Recipes", "Share a Recipe", "Logout", "Exit"};
            }

            int choice = JOptionPane.showOptionDialog(
                     null, 
                    welcomeMessage, 
                    "Main Menu", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.INFORMATION_MESSAGE, 
                    null, 
                    options, 
                    options[0]
            );

            if (choice == -1 || options[choice].equals("Exit")) {
                JOptionPane.showMessageDialog(null, "Goodbye! Thanks for visiting.");
                System.exit(0);
            }

            String action = options[choice];
            switch (action) {
                case "Register":
                    handleRegistration();
                    break;
                case "Login":
                    handleLogin();
                    break;
                case "Logout":
                    currentUser = null;
                    JOptionPane.showMessageDialog(null, "You have been logged out.");
                    break;
                case "Browse Recipes":
                    displayRecipesWindow();
                    break;
                case "Share a Recipe":
                    handleCreateRecipe();
                    break;
            }
        }
    }


    private static void handleRegistration() {
        String username = JOptionPane.showInputDialog("Enter a username:");
        if (username == null || username.trim().isEmpty()) return;

    
        for (User u : userDatabase) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                JOptionPane.showMessageDialog(null, "Username already taken!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        String email = JOptionPane.showInputDialog("Enter your email:");
        String password = JOptionPane.showInputDialog("Create a password:");

        ChefCategory defaultChef = new ChefCategory();
        defaultChef.setLevelName("Amateur Cook");
        defaultChef.setRecipesCount(0);
        defaultChef.setRewardBadge("Wooden Spoon 🪵");

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setCategory(defaultChef);

        userDatabase.add(newUser);
        JOptionPane.showMessageDialog(null, "Registration successful! You can now log in.");
    }

    private static void handleLogin() {
        String username = JOptionPane.showInputDialog("Enter your username:");
        if (username == null) return;
        String password = JOptionPane.showInputDialog("Enter your password:");

        for (User u : userDatabase) {
            if (u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(password)) {
                currentUser = u;
                JOptionPane.showMessageDialog(null, "Login successful! Welcome " + username + ".");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
    }

    
    private static void handleCreateRecipe() {
        String name = JOptionPane.showInputDialog("Enter Recipe Name:");
        if (name == null || name.trim().isEmpty()) return;

        String desc = JOptionPane.showInputDialog("Enter short description:");
        String type = JOptionPane.showInputDialog("Recipe Type (e.g., Veg, Non-Veg, Vegan):");
        
        int calories = 0;
        try {
            String calStr = JOptionPane.showInputDialog("Enter Calories (kcal):");
            if (calStr != null) calories = Integer.parseInt(calStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number for calories. Setting to 0.");
        }

        String difficulty = JOptionPane.showInputDialog("Difficulty Level (Easy/Medium/Hard):");

        List<Item> items = new ArrayList<>();

        while (true) {
            String itemName = JOptionPane.showInputDialog("Enter Ingredient Name (or leave blank to finish):");
            if (itemName == null || itemName.trim().isEmpty()) {
                break;
            }
            String qty = JOptionPane.showInputDialog("Enter quantity for " + itemName + ":");
            
            Item item = new Item();
            item.setItemName(itemName);
            item.setQuantity(qty);
            items.add(item);
        }

        Recipe newRecipe = new Recipe();
        newRecipe.setName(name);
        newRecipe.setDescription(desc);
        newRecipe.setRecipeType(type);
        newRecipe.setCalories(calories);
        newRecipe.setDifficultyLevel(difficulty);
        newRecipe.setRecipeItems(items);

        recipeDatabase.add(newRecipe);
        currentUser.getCategory().setRecipesCount(currentUser.getCategory().getRecipesCount() + 1);
        updateChefBadge(currentUser);

        JOptionPane.showMessageDialog(null, "Recipe custom-built and shared successfully!");
    }

    private static void updateChefBadge(User user) {
        int count = user.getCategory().getRecipesCount();
        if (count >= 5) {
            user.getCategory().setLevelName("Master Chef");
            user.getCategory().setRewardBadge("Golden Spoon 🏆");
        } else if (count >= 2) {
            user.getCategory().setLevelName("Sous Chef");
            user.getCategory().setRewardBadge("Silver Whisk 🥈");
        }
    }
    private static void displayRecipesWindow() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("       RECIPE SHARING FEED             \n");
        sb.append("=========================================\n\n");

        if (recipeDatabase.isEmpty()) {
            sb.append("No recipes shared yet! Be the first to share.");
        } else {
            for (Recipe r : recipeDatabase) {
                sb.append("🍳 ").append(r.getName().toUpperCase()).append(" [").append(r.getRecipeType()).append("]\n");
                sb.append("-----------------------------------------\n");
                sb.append("Difficulty: ").append(r.getDifficultyLevel()).append(" | Calories: ").append(r.getCalories()).append(" kcal\n");
                sb.append("Description: ").append(r.getDescription()).append("\n\n");
                sb.append("Ingredients Needed:\n");
                for (Item item : r.getRecipeItems()) {
                    sb.append("  • ").append(item.getItemName()).append(" (").append(item.getQuantity()).append(")\n");
                }
                sb.append("\n=========================================\n\n");
            }
        }
        JFrame frame = new JFrame("Recipe Board");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Doesn't close the whole app
        frame.setLayout(null);

        JLabel titleLabel = new JLabel("Community Recipes");
        titleLabel.setBounds(20, 10, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(titleLabel);

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(20, 50, 440, 480);
        frame.add(scrollPane);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    private static void preloadData() {
        ChefCategory chef = new ChefCategory();
        chef.setLevelName("Master Chef");
        chef.setRecipesCount(25);
        chef.setRewardBadge("Golden Spoon 🏆");

        User u = new User();
        u.setUsername("Rinisa");
        u.setEmail("rinisa@email.com");
        u.setPassword("mySecret2026");
        u.setCategory(chef);
        userDatabase.add(u);
        List<Item> items = new ArrayList<>();
        Item i1 = new Item(); i1.setItemName("Basmati Rice"); i1.setQuantity("500g");
        Item i2 = new Item(); i2.setItemName("Chicken"); i2.setQuantity("1 kg");
        items.add(i1); items.add(i2);

        Recipe r = new Recipe();
        r.setName("Chicken Biryani");
        r.setDescription("Spicy and delicious traditional biryani");
        r.setRecipeType("Non-Veg");
        r.setCalories(650);
        r.setDifficultyLevel("Medium");
        r.setRecipeItems(items);
        recipeDatabase.add(r);
    }
}