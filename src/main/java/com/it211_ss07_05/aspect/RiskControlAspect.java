package com.it211_ss07_05.aspect;

import com.it211_ss07_05.exception.HighRiskException;
import com.it211_ss07_05.exception.InvalidAddressException;
import com.it211_ss07_05.exception.InvalidAmountException;
import com.it211_ss07_05.model.TransactionRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RiskControlAspect {
    @Before("execution(* com.it211_ss07_05.service.TransactionService.performTransaction(..))")
    public void checkHighRiskTransaction(JoinPoint joinPoint){
        Object[] args=joinPoint.getArgs();
        TransactionRequest request=(TransactionRequest) args[0];
        if(request.getAmount()>10000){
            throw new HighRiskException("Transaction requires manual approval");
        }
    }
}
