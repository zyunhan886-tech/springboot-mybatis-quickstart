package com.yunhan;

import com.yunhan.mapper.UserMapper;
import com.yunhan.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringbootMybatisQuickstartApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll(){
        List<User> userList = userMapper.findAll();
        userList.forEach(user -> System.out.println(user));
    }

    @Test
    public void testDeleteById(){
        Integer deleteById = userMapper.deleteById(5);
        System.out.println("执行完毕，影响的记录数：" + deleteById);
    }

    @Test
    public void testInsert(){
        User user = new User(8, "zhangyunhan", "666888", "张芸涵", 20);
        userMapper.insert(user);
    }

    @Test
    public void testUpdate(){
        User user = new User(1, "hanjunhao", "666888", "韩均豪", 25);
        userMapper.update(user);
    }

    @Test
    public void testFindByUsernameAndPassword(){
        User usernameAndPassword = userMapper.findByUsernameAndPassword("xiaoqiao", "123456");
        System.out.println(usernameAndPassword);
    }
}
