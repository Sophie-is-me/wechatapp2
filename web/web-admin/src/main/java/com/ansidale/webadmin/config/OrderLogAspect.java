package com.ansidale.webadmin.config;

import com.ansidale.entity.OrderOperatorLog;
import com.ansidale.webadmin.mapper.OrderOperatorLogMapper;
import com.ansidale.utils.loginconfig.LoginUser;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

@Aspect
@Component
@Slf4j
public class OrderLogAspect {

    @Autowired
    private OrderOperatorLogMapper logMapper;

    @Around("@annotation(orderLog)")
    public Object recordLog(ProceedingJoinPoint joinPoint, OrderLog orderLog) throws Throwable {
        Object result = joinPoint.proceed(); // 执行原方法

        try {
            Long orderId = extractOrderId(joinPoint.getArgs());
            LoginUser user = LoginUserHolder.getLoginUser();


            if (orderId != null && user != null) {
                OrderOperatorLog logEntry = new OrderOperatorLog();
                logEntry.setOrderId(orderId);
                logEntry.setOperatorId(user.getUserId());
                logEntry.setPhone(user.getPhone() != null ? user.getPhone() : "未知"); // 避免空值
                logEntry.setRemark(orderLog.remark());
                logMapper.insert(logEntry);

            }
        } catch (Exception e) {
            log.error("记录订单操作日志失败", e);
        }

        return result;
    }

    private Long extractOrderId(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof Long) return (Long) arg;
            try {
                Method method = arg.getClass().getMethod("getId");
                Object value = method.invoke(arg);
                if (value instanceof Long) return (Long) value;
            } catch (Exception ignored) {}
        }
        return null;
    }
}
