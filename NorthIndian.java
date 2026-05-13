package com.example.TastyTrove;

import com.example.TastyTrove.Ingredients;
import com.example.TastyTrove.Recipe;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component("northIndian")
public class NorthIndian implements Recipe {
    private String name = "NorthIndian";
    private String userName;
    private Ingredients ingredient;
    
    @Autowired
    @Qualifier("rice")
    private Ingredients riceIngredients;
    
    @Autowired
    @Qualifier("wheat")
    private Ingredients wheatIngredients;
    
    @Autowired
    @Qualifier("lentils")
    private Ingredients  lentilsIngredients;
    
//    public void setIngredients(Ingredients ingredients) {
//        this.ingredients = ingredients;
//    }
    
    
    
    @Override
    public void setIngredients(String ingredients) {
    	if(ingredients.equalsIgnoreCase("rice")) {

            ingredient = riceIngredients;
        }
    	else if(ingredients.equalsIgnoreCase("wheat")) {
    		ingredient = wheatIngredients;
    	}
    	else if(ingredients.equalsIgnoreCase("lentils")) {
    		ingredient = wheatIngredients;
    	}
    	else {
    		 System.out.println(
                     "Invalid ingredient selected"
             );
    	}
    }
//  	public void setIngredients(String ingredients) {
//  		// TODO Auto-generated method stub
//    	if(ingredients.equalsIgnoreCase("rice")) {
//
//    		ingredient  = riceIngredients;
//        }
//    	else if(ingredients.equalsIgnoreCase("wheat")) {
//    		ingredient = wheatIngredients;
//    	}
//    	else if(ingredients.equalsIgnoreCase("lentils")) {
//    		ingredient = lentilsIngredients;
//    	}
//    	else {
//    		 System.out.println(
//                     "Invalid ingredient selected");
//    	}
//  		
//  	}
    

    @Override
    public void setUserName(String name) {
        this.userName = name;
    }

    @Override
    public void getDetails() {
        this.ingredient.setIngredient(name);
      //  this.ingredient.setIngredient(name);
        String dishName = this.ingredient.getDishDetail();
        List<String> ingredients = this.ingredient.getIngredientsDetail();
        System.out.println("Hello user " + this.userName + " we suggest you to make " + dishName + " you can use the following ingredients:");
        for(int i = 0; i < ingredients.size(); i++){
            System.out.println(i + 1 + ". " + ingredients.get(i));
        }
    }

  
}
