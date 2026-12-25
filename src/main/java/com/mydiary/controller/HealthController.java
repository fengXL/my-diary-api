package com.mydiary.controller;

import com.mydiary.common.constant.AppConst;
import com.mydiary.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 健康检查接口
 *
 * @author my-diary
 */
@Tag(name = "健康检查")
@RestController
public class HealthController {

    @Operation(summary = "健康检查")
    @GetMapping(AppConst.Web.HEALTH)
    public Result<String> health() {
        return Result.ok("my-diary-api 服务运行中");
    }
}
