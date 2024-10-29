package hu.takeout.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import hu.takeout.mapper.OrdersMapper;
import hu.takeout.pojo.Orders;
import hu.takeout.pojo.PageBean;
import hu.takeout.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrdersServiceImpl implements OrdersService {

    @Autowired
    private OrdersMapper ordersMapper;

    @Override
    public void addOrder(Orders order) {
        LocalDateTime time = LocalDateTime.now();
        ordersMapper.addOrder(order,time);
    }

    @Override
    public void deleteOrder(int id) {
        ordersMapper.deleteOrder(id);
    }

    @Override
    public void updateOrder(Orders order) {
        ordersMapper.updateOrder(order);
    }

    @Override
    public PageBean selectOrder(Orders order, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<Orders> ordersList = ordersMapper.selectOrder(order);
        Page<Orders> p = (Page<Orders>) ordersList;
        PageBean pageBean = new PageBean(p.getTotal(),p.getResult());
        return pageBean;
    }
}
