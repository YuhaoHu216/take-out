package hu.takeout.utils;

import hu.takeout.mapper.UserMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Timer;
import java.util.TimerTask;

@Component
@Slf4j
public class TimeTask1 {
    private Timer timer;
    @Autowired
    private TimerTask task;
    @Autowired
    private UserMapper userMapper;
    @Getter
    @Setter
    private String email;
    @Setter
    private String state;

    public void startTimer() {
        this.stopTimer();
        this.timer = new Timer();
        this.task = new TimerTask() {
            @Override
            public void run() {
                // 代码逻辑
                log.info("要删除的邮箱:{},验证码类型:{}", email,state);
                userMapper.deleteCodeByEmail(email,state);

            }
        };
        // 每隔1秒执行一次task
        this.timer.schedule(this.task, 2 * 60 * 1000);
    }

    /**
     * 结束计时器
     */
    private void stopTimer() {
        if (this.timer != null) {
            this.timer.cancel();
        }
    }

}
