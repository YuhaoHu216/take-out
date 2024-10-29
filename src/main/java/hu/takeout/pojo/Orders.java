package hu.takeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
    private int id;
    private String username;
    private String dishName;
    private String phone;
    private String address;
    private Integer quantity;
    //订单状态,1表示还未送到,2表示已收到
    private Integer state;
    private LocalDateTime time;
}
