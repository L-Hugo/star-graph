#### 需求说明

星图会员可以使用手机号或者用户名，加上密码进行登录。

![image-20240818172938277](image/image-20240818172938277.png)

登录成功之后，在右上角显示用户的头像和用户名。

![image-20240818173051438](image/image-20240818173051438.png)

#### 用户表设计

从需求中可知用户表需要包括用户名、手机号、头像3个字段，同时用户登录还需要密码字段，因此我们设计的用户表至少要包括4个字段。也可以参考demo环境的用户表设计。表名的前缀sg是star-graph项目名称的缩写。

```sql
CREATE TABLE `sg_user` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `mobile` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '手机',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '登录密码',
  `status` tinyint unsigned DEFAULT NULL COMMENT '状态 0 正常  1超时锁定  2锁定  9无效 ',
  `username` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '姓名',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '邮箱',
  `vip_level` tinyint unsigned DEFAULT '0' COMMENT '会员等级',
  `deleted` tinyint unsigned DEFAULT '0' COMMENT '逻辑删除',
  `nickname` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '头像',
  `gender` tinyint unsigned DEFAULT NULL COMMENT '性别',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='用户信息表';
```

#### 登录接口设计

> 请求方式：POST

> 请求地址：/api/1.0/user/login

请求参数：

```json
{
    "username":"用户名/手机号",
    "password":"密码"
}
```

响应数据：

```json
{
	"id":"用户ID",
	"name":"用户名称",
	"avatar":"头像图片",
	"token":"JWT Token"
}
```