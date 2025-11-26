package mk.ukim.finki.wp.lab.model;

import lombok.Data;

import java.util.List;

@Data
public class Chef {
    protected Long id;
    protected String firstName;
    protected String lastName;
    protected String bio;
    protected List<Dish> dishes;
    
    public Chef(Long id, List<Dish> dishes, String bio, String firstName, String lastName) {
        this.id = id;
        this.dishes = dishes;
        this.bio = bio;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
