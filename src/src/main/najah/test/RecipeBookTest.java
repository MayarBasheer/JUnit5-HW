/*package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@DisplayName("RecipeBook Tests")
public class RecipeBookTest {

    @Test
    @DisplayName("Add recipe successfully")
    void testAddRecipe() {
        RecipeBook book = new RecipeBook();
        Recipe recipe = new Recipe();
        recipe.setName("Coffee");

        boolean added = book.addRecipe(recipe);

        assertTrue(added);
        assertEquals("Coffee", book.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Cannot add duplicate recipe")
    void testAddDuplicateRecipe() {
        RecipeBook book = new RecipeBook();

        Recipe recipe1 = new Recipe();
        recipe1.setName("Tea");

        Recipe recipe2 = new Recipe();
        recipe2.setName("Tea");

        book.addRecipe(recipe1);
        boolean added = book.addRecipe(recipe2);

        assertFalse(added);
    }

    @Test
    @DisplayName("Delete existing recipe")
    void testDeleteRecipe() {
        RecipeBook book = new RecipeBook();

        Recipe recipe = new Recipe();
        recipe.setName("Latte");

        book.addRecipe(recipe);

        String deleted = book.deleteRecipe(0);

        assertEquals("Latte", deleted);
        assertNotNull(book.getRecipes()[0]);
    }

    @Test
    @DisplayName("Delete empty recipe position")
    void testDeleteInvalidRecipe() {
        RecipeBook book = new RecipeBook();

        assertNull(book.deleteRecipe(0));
    }

    @Test
    @DisplayName("Edit existing recipe")
    void testEditRecipe() {
        RecipeBook book = new RecipeBook();

        Recipe oldRecipe = new Recipe();
        oldRecipe.setName("Mocha");

        Recipe newRecipe = new Recipe();
        newRecipe.setName("Espresso");

        book.addRecipe(oldRecipe);

        String edited = book.editRecipe(0, newRecipe);

        assertEquals("Mocha", edited);
        assertEquals("", book.getRecipes()[0].getName());
    }
}*/