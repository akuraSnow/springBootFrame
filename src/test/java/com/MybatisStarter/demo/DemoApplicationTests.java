package com.MybatisStarter.demo;

import com.MybatisStarter.demo.component.redis.RedisMediator;
import com.MybatisStarter.demo.dao.UserMapper;
import com.MybatisStarter.demo.entity.UserEntity;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@TestPropertySource(locations = "classpath:application-test.yml")
class DemoApplicationTests {

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private RedisMediator redis;

	@Test
	@DS("master")
	void contextLoads() {
		System.out.println(("----- selectAll method test ------"));

		// 查询所有用户
		List<UserEntity> userList = userMapper.selectList(null);

		// 打印查询结果
		System.out.println("查询到的用户数量: " + userList.size());
		userList.forEach(user -> System.out.println("用户信息: " + user));

		// 验证用户数量
		Assertions.assertEquals(5, userList.size(), "期望查询到5个用户");

		// 验证用户数据不为空
		Assertions.assertFalse(userList.isEmpty(), "用户列表不应为空");

		// 验证第一个用户的基本信息
		UserEntity firstUser = userList.get(0);
		Assertions.assertNotNull(firstUser.getId(), "用户ID不应为空");
		Assertions.assertNotNull(firstUser.getName(), "用户名不应为空");
	}

	@Test
	@DS("master")
	void testSelectByAge() {
		System.out.println(("----- selectByAge method test ------"));

		// 查询年龄为25的用户
		List<UserEntity> users = userMapper.selectByAge(25);

		System.out.println("年龄为25的用户数量: " + users.size());
		users.forEach(user -> System.out.println("用户信息: " + user));

		// 验证查询结果
		Assertions.assertFalse(users.isEmpty(), "应该能找到年龄为25的用户");
		users.forEach(user -> Assertions.assertEquals(25, user.getAge(), "查询到的用户年龄应该为25"));
	}

	@Test
	void testSetKey(){
		redis.set("testKey","testValue",60L);
	}

	@Test
	void testGetKey(){
		String value = redis.get("testKey");
		System.out.println("Redis中testKey的值: " + value);
		Assertions.assertEquals("testValue", value, "Redis中testKey的值应该是testValue");
	}
}
