package hu.takeout.mapper;

import hu.takeout.pojo.Dish;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {

    @Insert("insert into dish(name,price,image) values (#{name},#{price},#{image})")
    void insertDish(Dish dish);

    @Delete("delete from dish where id = #{id}")
    void deleteDish(int id);

    void updateDish(Dish dish);

    List<Dish> selectDish(Dish dish);
}
