package org.example.log.biz;

import lombok.RequiredArgsConstructor;
import org.example.log.database.rep.jpa.log.LogEntity;
import org.example.log.database.rep.jpa.log.LogRepository;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class LogServiceImpl implements LogService {
    private final LogRepository logRepository;

    @Override
    public void market(Object args, Object returns) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
        String methodName = stackTraceElement.getMethodName();

        Stream.of(args).map(v -> v);
        LogEntity logEntity = LogEntity.builder()
                .build();
        logRepository.save(logEntity);
    }
}
