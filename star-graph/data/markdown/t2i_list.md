### 需求说明

系统需要保存用户文生图生成成功的图片，可以在用户的历史生成记录、文生图中查看到相关历史记录。
比如，在文生图界面，会默认显示用户最近生成的5张图片：
![img.png](image/list1.png)
同时，在用户的历史生图菜单中也可以看见历史生成的图片：
![img.png](image/list2.png)

### 实现思路提示
- 这个需求都可以通过一个分页列表加载接口实现


### 文生图取消接口设计

> 请求方式：POST

> 请求地址：/api/authed/1.0/t2i/list

> 请求参数：

```json
{
  "pageNum":1,
  "pageSize":10
}
```

字段说明：

| 字段     | 作用   | 值说明       |
| -------- |------|-----------|
| pageNum     | 当前页  | 最小值为1     |
| pageSize    | 任务序号 | 取值范围为1~20 |

> 响应结果：

<b style="color:red">注意：响应的数据层级有两个data</b>

用户生成的历史图片：
```json
{
  "code": "200",
  "msg": "ok",
  "data": {
    "code": "200",
    "msg": "ok",
    "data": [
      {
        "id": 1825095993746911233,
        "createdTime": "2024-08-18T09:02:48",
        "userId": 1,
        "url": "http://192.168.100.129:8188/view?filename=ComfyUI_00011_.png&type=output&&subfolder=",
        "collect": 0
      },
      {
        "id": 1824078423904501762,
        "createdTime": "2024-08-15T21:39:21",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00216_.png",
        "collect": 0
      },
      {
        "id": 1824052945126703106,
        "createdTime": "2024-08-15T19:58:06",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00226_.png",
        "collect": 0
      },
      {
        "id": 1824052761940475906,
        "createdTime": "2024-08-15T19:57:22",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00225_.png",
        "collect": 0
      },
      {
        "id": 1824052590196310018,
        "createdTime": "2024-08-15T19:56:41",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00224_.png",
        "collect": 0
      },
      {
        "id": 1824052437578170370,
        "createdTime": "2024-08-15T19:56:05",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00223_.png",
        "collect": 0
      },
      {
        "id": 1824048340665909251,
        "createdTime": "2024-08-15T19:39:48",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00222_.png",
        "collect": 0
      },
      {
        "id": 1824048126815223811,
        "createdTime": "2024-08-15T19:38:57",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00221_.png",
        "collect": 0
      },
      {
        "id": 1824034696037154817,
        "createdTime": "2024-08-15T18:45:35",
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00220_.png",
        "collect": 1
      },
      {
        "id": 1824033522227683329,
        "createdTime": null,
        "userId": 1,
        "url": "http://192.168.100.129:3000/demo/ComfyUI_00217_.png",
        "collect": 0
      }
    ],
    "total": 12
  }
}
```

字段说明：

| 字段       | 作用      | 值说明   |
|----------|---------|-------|
| id       | 图片唯一注解  |       |
| createdTime | 创建时间    |       |
| userId       | 用户ID    |       |
| url | 图片的绝对地址 |       |
| collect       | 是否收藏    | 0否，1是 |

<b style="color:red">total为总条数</b>
