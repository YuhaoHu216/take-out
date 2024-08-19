package hu.takeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    private Integer state;
}
