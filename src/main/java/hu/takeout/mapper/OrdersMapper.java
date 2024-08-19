package hu.takeout.mapper;

import hu.takeout.pojo.Orders;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrdersMapper {

    @Insert("insert into orders(username,dish_name,phone,address,quantity) values (#{username},#{dishName},#{phone},#{address},#{quantity})")
    void addOrder(Orders order);

    @Delete("delete from orders where id = #{id}")
    void deleteOrder(int id);

    void updateOrder(Orders order);

    List<Orders> selectOrder(Orders order);
}
