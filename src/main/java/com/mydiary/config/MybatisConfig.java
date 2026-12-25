package com.mydiary.config;

import com.mydiary.common.constant.AppConst;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis 配置
 *
 * @author my-diary
 */
@Configuration
@MapperScan(AppConst.Common.MAPPER_PACKAGE)
public class MybatisConfig {
}
