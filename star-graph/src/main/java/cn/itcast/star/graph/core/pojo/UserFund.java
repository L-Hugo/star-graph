package cn.itcast.star.graph.core.pojo;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* <p>
* sg_user_fund 实体类
* </p>
*
* @author miukoo
* @since 2024-08-27 11:09:33
*/
@Getter
@Setter
@TableName("sg_user_fund")
public class UserFund implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId
    private Long id;

    /**
    * 创建时间
    */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdTime;

    /**
    * 积分冻结账户
    */
    private Long freezeScore;

    /**
    * 积分账户
    */
    private Long score;

    /**
    * 用户ID
    */
    private Long userId;

    /**
    * 乐观锁
    */
    @Version
    private Long version;


}
