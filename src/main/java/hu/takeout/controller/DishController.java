package hu.takeout.controller;

import com.github.pagehelper.Page;
import hu.takeout.pojo.Dish;
import hu.takeout.pojo.PageBean;
import hu.takeout.pojo.Result;
import hu.takeout.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class DishController {

    @Autowired
    private DishService dishService;

    //菜品的增删改查
    @GetMapping("takeout/dish/add")
    public Result addDish(@RequestBody Dish dish) {
        log.info("新增菜品,{}",dish);
        dishService.addDish(dish);
        return Result.success();
    }
    @GetMapping("takeout/dish/delete")
    public Result deleteDish(int id) {
        log.info("删除菜品,id:{}",id);
        dishService.deleteDish(id);
        return Result.success();
    }
    @GetMapping("takeout/dish/update")
    public Result updateDish(@RequestBody Dish dish) {
        log.info("修改菜品,{}",dish);
        dishService.updateDish(dish);
        return Result.success();
    }
    @GetMapping("takeout/dish/select")
    public Result selectDish(@RequestParam(defaultValue = "1") Integer page,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             @RequestBody Dish dish) {
        log.info("分页查询菜品,page:{},pageSize:{},dish:{}",page,pageSize,dish);
        PageBean pageBean = dishService.selectDish(page,pageSize,dish);
        return Result.success(pageBean);
    }
}
