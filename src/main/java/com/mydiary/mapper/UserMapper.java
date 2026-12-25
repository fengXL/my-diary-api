package com.mydiary.mapper;

import com.mydiary.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户表 Mapper
 *
 * @author my-diary
 */
@Mapper
public interface UserMapper {

    /**
     * 新增用户
     *
     * @param user 用户实体（id 自动生成后回填）
     * @return 影响行数
     */
    int insert(User user);

    /**
     * 按用户名查询
     *
     * @param username 用户名
     * @return 用户实体，不存在返回 null
     */
    User findByUsername(@Param("username") String username);

    /**
     * 按ID查询
     *
     * @param id 用户ID
     * @return 用户实体，不存在返回 null
     */
    User findById(@Param("id") Long id);

    /**
     * 更新密码
     *
     * @param id          用户ID
     * @param newPassword 新密码密文
     * @return 影响行数
     */
    int updatePassword(@Param("id") Long id, @Param("newPassword") String newPassword);
}
