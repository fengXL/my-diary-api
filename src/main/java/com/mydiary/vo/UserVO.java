package com.mydiary.vo;

import com.mydiary.entity.User;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息视图对象（不含密码等敏感字段）
 *
 * @author my-diary
 */
@Data
@Schema(description = "用户信息")
public class UserVO {

    @Schema(description = "用户ID", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "admin")
    private String username;

    @Schema(description = "昵称", example = "admin")
    private String nickname;

    @Schema(description = "创建时间", example = "2026-12-25T12:00:00")
    private LocalDateTime createTime;

    /**
     * 实体转 VO（密码字段天然不外泄）
     */
    public static UserVO from(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
}
