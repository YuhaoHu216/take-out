package hu.takeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private Integer code;//响应码1为成功,0为失败
    private String msg;
    private Object data;

    public static Result success() {
        return new Result(1,"success",null);
    }
    public static Result success(String msg){ return new Result(1,msg,null);}
    public static Result success(Object data) {
        return new Result(1,"success",data);
    }
    public static Result error(String msg){
        return new Result(0,msg,null);
    }
}
