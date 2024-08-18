package hu.takeout.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import hu.takeout.mapper.DishMapper;
import hu.takeout.pojo.Dish;
import hu.takeout.pojo.PageBean;
import hu.takeout.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;


    @Override
    public void addDish(Dish dish) {
        log.info("服务层,新增菜品{}",dish);
        dishMapper.insertDish(dish);
    }

    @Override
    public void deleteDish(int id) {
        dishMapper.deleteDish(id);
    }

    @Override
    public void updateDish(Dish dish) {
        dishMapper.updateDish(dish);
    }

    @Override
    public PageBean selectDish(Integer page, Integer pageSize, Dish dish) {
        PageHelper.startPage(page,pageSize);
        List<Dish> dishList = dishMapper.selectDish(dish);
        Page<Dish> p = (Page<Dish>) dishList;
        PageBean pageBean = new PageBean(p.getTotal(),p.getResult());
        return pageBean;
    }
}
