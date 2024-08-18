package hu.takeout.service;

import hu.takeout.pojo.Dish;
import hu.takeout.pojo.PageBean;
import org.springframework.stereotype.Service;

@Service
public interface DishService {
    void addDish(Dish dish);

    void deleteDish(int id);

    void updateDish(Dish dish);

    PageBean selectDish(Integer page, Integer pageSize, Dish dish);
}
