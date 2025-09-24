package com.MybatisStarter.demo.aop;

import com.MybatisStarter.demo.annotation.SysLog;
import com.MybatisStarter.demo.common.BaseResponse;
import com.MybatisStarter.demo.common.ResultEnum;
import com.MybatisStarter.demo.dao.LogInfoMapper;
import com.MybatisStarter.demo.entity.LogInfo;
import com.MybatisStarter.demo.utils.IpUtils;
import com.MybatisStarter.demo.utils.SpringServletContextUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Date;

/**
 * 系统日志切面类
 * @author WilliamsLi
 */
@Slf4j
@Aspect
@Component
public class SysLogAspect {

    @Autowired
    private LogInfoMapper logInfoMapper;

    @Around("execution(public * com.MybatisStarter.demo.controller..*.*(..))")
    public Object postLogAspect(ProceedingJoinPoint pjp) throws Throwable{
        LogInfo logInfo = this.createLogInfo();
        Object result = this.proceedController(pjp, logInfo);

        //获取操作类型
        this.getLogType(pjp, logInfo);

        //获取返回值编码code
        BaseResponse<?> resData = this.setResponseCode(logInfo, result);

        //赋值返回编码
        logInfo.setResponseCode(resData.getCode());

        //记录非成功异常
        if (logInfo.getResponseCode() != 200) {
            //记录异常
            logInfo.setException(resData.getMsg());
        }

        //调用service保存SysLog实体类到数据库
        logInfoMapper.insert(logInfo);

        return result;
    }

    private void getLogType(ProceedingJoinPoint pjp, LogInfo logInfo) {
        //从切面织入点处通过反射机制获取织入点处的方法
        MethodSignature signature = (MethodSignature) pjp.getSignature();

        //获取切入点所在的方法
        Method method = signature.getMethod();

        //获取操作
        SysLog sysLog = method.getAnnotation(SysLog.class);
        if (sysLog != null) {
            logInfo.setType(sysLog.logType().getValue());
        }
    }

    private BaseResponse<?> setResponseCode(LogInfo logInfo, Object result) {
        //判断返回体类型是否为BaseResponse
        if (result instanceof BaseResponse) {
            return (BaseResponse<?>) result;
        }
        return BaseResponse.success();
    }

    private Object proceedController(ProceedingJoinPoint pjp, LogInfo logInfo) throws Throwable {
        //记录开始接口时间
        long spendTime = System.currentTimeMillis();

        //调用目标接口及获取返回结果
        Object result = pjp.proceed(pjp.getArgs());

        //调用目标接口结束
        //计算接口耗时
        spendTime = (System.currentTimeMillis() - spendTime) / 1000;

        logInfo.setSpendTime(spendTime);
        return result;
    }

    private LogInfo createLogInfo(){
        HttpServletRequest request = this.getRequest();
        LogInfo logInfo = new LogInfo();

        if (request != null) {
            logInfo.setQuery(request.getQueryString());
            this.setBody(request, logInfo);
            logInfo.setUrl(request.getServletPath());
            logInfo.setIp(getIpAddress());
        }
        logInfo.setOperateTime(new Date());

        return logInfo;
    }

    private String getIpAddress() {
        // 通过RequestContextHolder获取request对象
        HttpServletRequest request = SpringServletContextUtils.getRequest();
        if (request != null) {
            try {
                return IpUtils.getIpAddr(request);
            } catch (Exception e) {
                log.error("unable to get ip address", e);
            }
        }
        return null;
    }

    private void setBody(HttpServletRequest request, LogInfo logInfo) {
        if (request instanceof ContentCachingRequestWrapper wrapper) {
            String body = StringUtils.toEncodedString(wrapper.getContentAsByteArray(),
                    Charset.forName(wrapper.getCharacterEncoding()));
            logInfo.setBody(body);
        }
    }

    private HttpServletRequest getRequest(){
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }
}
