
package org.example.dao.interfaces;

import org.example.entity.Restaurant;
import java.util.List;

public interface RestaurantService {

    Restaurant getRestaurantById(int restaurantId);

    List<Restaurant> getAllRestaurants();

    String addRestaurant(Restaurant restaurantData);

    Restaurant updateRestaurant(Restaurant restaurantData);

    String deleteRestaurant(int restaurantId);
}
