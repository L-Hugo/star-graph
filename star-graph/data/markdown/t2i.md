### 需求说明

在文生图功能中，我们为用户提供了前所未有的便捷与深度定制体验。用户仅需轻轻输入一句话，即可瞬间激发创意，快速生成一幅生动的图片，让想象跃然屏上。但我们的功能远不止于此，为了满足用户对图片生成效果的更高追求，我们还精心设计了多项参数调节选项。

**模型选择**：用户可根据个人喜好或特定需求，在多样化的模型库中选择最合适的生成模型。每个模型都蕴含着独特的艺术风格与表现力，让用户的创作空间无限拓展。

**比例设定**：灵活调整图片的宽高比，无论是经典的4:3、流行的16:9，还是个性化的自定义比例，都能轻松实现，确保生成的图片完美适配各种应用场景。

**张数控制**：除了基础的批量生成功能外，用户还可以精确设置想要生成的图片张数，无论是单张精品还是系列作品，都能随心所欲地创作。

**步数与强度调节**：深入细节，用户可以通过调整生成过程中的步数与强度参数，来精细控制图片的细腻程度与风格强度，让每一张图片都充满个性与魅力。

**采样与种子优化**：为了增加生成图片的多样性与独特性，我们引入了采样与种子设置。用户可以通过调整采样方式或输入特定种子值，来探索更多可能的图片生成结果，发现意想不到的艺术之美。

**负向词过滤**：为了确保生成图片的内容与用户意图高度契合，我们还提供了负向词过滤功能。用户可以输入不希望出现在图片中的关键词汇，系统将自动规避这些元素，让创作更加纯净与精准。

![image-20240818170018382](image/image-20240818170018382.png)

为了优化用户体验并确保资源高效利用，文生图功能实施了精细化的操作流程与资源管理策略。该功能要求用户登录后方可操作，旨在保障每位用户的数据安全与操作记录的可追溯性。

**积分系统**：每成功生成一张图片，系统将自动扣除用户1积分。考虑到用户可能希望一次性获得更多创意输出，我们特别设置了批量生成选项，即用户可选择一次性生成3张图片，此时系统将按3积分进行扣除，极大地提升了生成效率与用户满意度。

**排队与优先级机制**：鉴于服务器资源的宝贵性，所有文生图请求均采取智能排队策略。在队列中等待的任务，用户可根据需求选择是否取消，以灵活调整自己的创作计划。同时，为了满足部分用户的紧急需求，我们推出了积分插队服务——用户可通过消耗额外的5积分，使自己的任务提前至队列前10个位置，快速获得处理机会，这一机制确保了资源的合理分配与高效利用。

**实时进度追踪**：对于正在处理中的文生图任务，我们提供了详尽的实时进度显示功能。用户可随时查看任务的当前处理状态，包括已完成百分比、预计剩余时间等关键信息，让等待过程更加透明与安心。

**成果即时展示**：一旦图片生成成功，系统将自动推送通知，并在用户界面显著位置展示生成结果。这一即时反馈机制不仅提升了用户的创作流畅度，还让用户能够第一时间欣赏到自己的创意成果，激发更多创作灵感。

![image-20240819104709283](image/image-20240819104709283.png)

### 文生图接口设计

> 请求方式：POST

> 请求地址：/api/authed/1.0/t2i/propmt

> 请求参数：

```json
{
    "size": 1,
    "model": 1,
    "scale": 1,
    "step": 25,
    "cfg": 8,
    "sampler": 1,
    "seed": 0,
    "reverse": "",
    "propmt": "美女，沙滩，伞",
    "clientId": 1724138388889
}
```

字段说明：

| 字段     | 作用                               | 值说明                                                       |
| -------- | ---------------------------------- | ------------------------------------------------------------ |
| size     | 图片生成张数                       | 1~4 一次最大生成4张                                          |
| model    | 模型                               | 1现实人物，2二次元                                           |
| scale    | 图片尺寸                           | 1=1:1 2=3:4 3=4:3                                            |
| step     | 生图步骤                           |                                                              |
| cfg      | 生图强度                           |                                                              |
| sampler  | 采样计划                           | 1=DPM++ SDE Karras 2=DPM++ 2S Karras 3=Euler Karras 4=DPM++ 3M SDE Karras |
| seed     | 种子                               |                                                              |
| propmt   | 正向词                             |                                                              |
| reverse  | 负向词                             |                                                              |
| clientId | 客户端唯一ID<br />用与消息推送使用 |                                                              |

> 响应结果：

```java
{
	"pid":"1afsa-121as-121af-121as",
	"queueIndex":0
}
```

字段说明：

| 字段       | 作用       | 值说明   |
| ---------- | ---------- | -------- |
| pid        | 任务临时ID | UUID格式 |
| queueIndex | 任务序号   | 数字     |

### 账户表设计

账户表采用复式记账法，在这里首选要涉及一个账户表，存储用户的积分账户余额、积分冻结账户余额等信息，可参考一下表结构：

```sql
CREATE TABLE `sg_user_fund` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `score` bigint unsigned DEFAULT NULL COMMENT '积分账户',
  `version` bigint unsigned DEFAULT NULL COMMENT '乐观锁',
  `freeze_score` bigint unsigned DEFAULT NULL COMMENT '积分冻结账户',
  `user_id` bigint unsigned DEFAULT NULL COMMENT '用户ID',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户账户信息表';
```

这个表我们把用户的积分账户和积分冻结账户合并成一条记录，同时要在表中初始化总账户数据（总账户ID为0）

```sql
INSERT INTO `sg_user_fund`(`created_time`,`score`,`user_id`,`freeze_score`,`id`,`version`) VALUES ('2024-08-27T02:51:16','0','0','0','0','0');
```

有了账户之后，接下来即可设计一个记录积分账户流水信息表：

> PS：依据复式记账法，每一笔消费都要记录至少相关两个账户的流水变化，因此每一笔消费在流水表中至少有两条数据。

```sql
CREATE TABLE `sg_user_fund_record` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `fund_type` tinyint unsigned DEFAULT NULL COMMENT '账户类型0积分账户，1积分冻结账户',
  `money` int DEFAULT NULL COMMENT '额度',
  `fund_id` bigint unsigned DEFAULT NULL COMMENT '账户ID',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='账户流水信息表';
```

SQL说明：

- fund_type字段记录是从那个账户流入流出
- money字段是指积分扣除的额度，正为增加，负为扣减