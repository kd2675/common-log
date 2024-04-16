package org.example.log.aop;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.example.database.auth.database.rep.jpa.user.UserDTO;
import org.example.database.auth.database.rep.jpa.user.UserEntity;
import org.example.log.database.rep.jpa.order.LogOrderEntity;
import org.example.log.database.rep.jpa.order.LogOrderRepository;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Aspect
@Slf4j
@RequiredArgsConstructor
public class LogOrderAop {
    private final LogOrderRepository logOrderRepository;

    @Pointcut("@annotation(org.example.log.annotation.LogOrder)")
    private void logOrderPointcut() {
    }

    @AfterReturning(pointcut = "logOrderPointcut()", returning = "returnObj")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logOrderSuccess(JoinPoint joinPoint, Object returnObj) {
        //주문자
        String userString = Arrays.stream(joinPoint.getArgs())
                .filter(v -> v.getClass().equals(UserEntity.class))
                .map(v -> UserDTO.of((UserEntity) v))
                .map(ToStringBuilder::reflectionToString)
                .collect(Collectors.joining("||"));
        //주문내역
        String argsString = Arrays.stream(joinPoint.getArgs())
                .filter(v -> !v.getClass().equals(UserEntity.class))
                .map(ToStringBuilder::reflectionToString)
                .collect(Collectors.joining("||"));
        //결과
        String returnObjToString =
                Optional.ofNullable(returnObj).map(obj -> !Object.class.equals(obj.getClass())
                        ? String.valueOf(obj)
                        : ToStringBuilder.reflectionToString(obj)).orElse("");
        log.error("----------LOG ORDER----------");

        LogOrderEntity logOrderEntity = LogOrderEntity.builder()
                .logGiven(userString)
                .logWhen(argsString)
                .logThen(returnObjToString)
                .build();
        logOrderRepository.save(logOrderEntity);
    }

    @AfterThrowing(pointcut = "logOrderPointcut()", throwing = "e")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logOrderThrowing(JoinPoint joinPoint, Exception e) {
        //주문자
        String userString = Arrays.stream(joinPoint.getArgs())
                .filter(v -> v.getClass().equals(UserEntity.class))
                .map(v -> UserDTO.of((UserEntity) v))
                .map(ToStringBuilder::reflectionToString)
                .collect(Collectors.joining("||"));
        //주문내역
        String argsString = Arrays.stream(joinPoint.getArgs())
                .filter(v -> !v.getClass().equals(UserEntity.class))
                .map(ToStringBuilder::reflectionToString)
                .collect(Collectors.joining("||"));
        //결과
        String returnObjToString = e.getMessage();
        log.error("----------LOG ORDER----------");

        LogOrderEntity logOrderEntity = LogOrderEntity.builder()
                .logGiven(userString)
                .logWhen(argsString)
                .logThen(returnObjToString)
                .build();
        logOrderRepository.save(logOrderEntity);
    }


}
