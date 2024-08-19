package hu.takeout.controller;

import hu.takeout.pojo.Orders;
import hu.takeout.pojo.PageBean;
import hu.takeout.pojo.Result;
import hu.takeout.service.OrdersService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    //订单的增删改查
    @GetMapping("takeout/orders/add")
    public Result addOrder(@RequestBody Orders order){
        log.info("新增订单,{}",order);
        ordersService.addOrder(order);
        return Result.success();
    }

    @GetMapping("takeout/orders/delete")
    public Result deleteOrder(int id){
        log.info("删除订单,id:{}",id);
        ordersService.deleteOrder(id);
        return Result.success();
    }

    @GetMapping("takeout/orders/update")
    public Result updateOrder(@RequestBody Orders order){
        log.info("修改订单,{}",order);
        ordersService.updateOrder(order);
        return Result.success();
    }

    @GetMapping("takeout/orders/select")
    public Result selectOrder(@RequestBody  Orders order,
                              @RequestParam(defaultValue = "1") Integer page,
                              @RequestParam(defaultValue = "5") Integer pageSize){
        log.info("查询订单,查询信息{}",order);
        PageBean pageBean = ordersService.selectOrder(order,page,pageSize);
        return Result.success(pageBean);
    }
}
