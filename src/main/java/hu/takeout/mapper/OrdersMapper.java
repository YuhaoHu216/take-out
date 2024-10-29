package hu.takeout.mapper;

import hu.takeout.pojo.Orders;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OrdersMapper {

    @Insert("insert into orders(username, dish_name, phone, address, quantity,time) values (#{order.username},#{order.dishName},#{order.phone},#{order.address},#{order.quantity},#{time})")
    void addOrder(Orders order,LocalDateTime time);

    @Delete("delete from orders where id = #{id}")
    void deleteOrder(int id);

    void updateOrder(Orders order);

    List<Orders> selectOrder(Orders order);
}
