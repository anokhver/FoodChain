package cz.cvut.fel.omo.food;

import java.util.List;

public abstract class FoodProduct
{
    private ProductType type;
    private State currentState;
    private List<Certificate> certificates;
    private String name;
    public String getName() { return name; }

}
