package cn.itcast.star.graph.core.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* <p>
* sg_user_result 实体类
* </p>
*
* @author miukoo
* @since 2024-08-26 11:45:30
*/
@Getter
@Setter
@TableName("sg_user_result")
public class UserResult implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId
    private Long id;

    /**
    * 是否收藏
    */
    private Integer collect;

    /**
    * 创建时间
    */
    private LocalDateTime createdTime;

    /**
    * 资源url
    */
    private String url;

    /**
    * 用户ID
    */
    private Long userId;


}
