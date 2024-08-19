package hu.takeout.service;

import com.github.pagehelper.Page;
import hu.takeout.pojo.Orders;
import hu.takeout.pojo.PageBean;
import org.springframework.stereotype.Service;

@Service
public interface OrdersService {
    void addOrder(Orders order);

    void deleteOrder(int id);

    void updateOrder(Orders order);

    PageBean selectOrder(Orders order, Integer page, Integer pageSize);
}
