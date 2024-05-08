package org.example.log.biz;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.example.log.database.rep.jpa.market.LogMarketEntity;
import org.example.log.database.rep.jpa.market.LogMarketRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
@RequiredArgsConstructor
public class LogServiceImpl implements LogService {
    private final LogMarketRepository logMarketRepository;

    @Override
    public void market(Object given, Object when, Object then) {
//        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
//        String methodName = stackTraceElement.getMethodName();
        LogMarketEntity logMarketEntity = LogMarketEntity.builder()
                .logWhen(given != null ? ToStringBuilder.reflectionToString(given) : "")
                .logWhen(when != null ? ToStringBuilder.reflectionToString(when) : "")
                .logThen(when != null ? ToStringBuilder.reflectionToString(then) : "")
                .build();

        logMarketRepository.save(logMarketEntity);
    }
}
