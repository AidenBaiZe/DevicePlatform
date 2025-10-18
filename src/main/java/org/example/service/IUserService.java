package org.example.service;

import org.example.pojo.User;
import org.example.pojo.dto.UserDto;

public interface IUserService {

    /**
     * 插入用户
     * @param user 参数
     * @return
     */
    User add(UserDto user);

    /**
     * 查询用户
     * @param userId 用户id
     * @return
     */
    User getUser(Integer userId);

    /**
     * 修改用户
     * @param user 修改用户对象
     * @return
     */
    User edit(UserDto user);

    /**
     * 删除用户
     *
     * @param userId
     */
    void delete(Integer userId);
}
