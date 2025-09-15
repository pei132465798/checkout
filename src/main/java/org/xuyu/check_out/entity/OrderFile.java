package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 合同/付款凭证文件表实体
 * 对应表：order_file
 */
@Data
@TableName("order_file")
public class OrderFile {

    /**
     * 文件ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联采购订单ID（外键）
     * 对应文档：采购订单-上传合同文件（关联订单）
     */
    private Long orderId;

    /**
     * 文件类型（采购合同/付款凭证）
     * 对应文档：采购订单-采购合同文件、付款与报销-付款凭证
     */
    private String fileType;

    /**
     * 文件原始名称
     * 对应文档：上传文件（保留原始文件名）
     */
    private String fileName;

    /**
     * MinIO文件访问URL
     * 对应文档：采购订单-保存访问URL、付款与报销-付款凭证（URL）
     */
    private String fileUrl;

    /**
     * 上传人ID
     * 对应文档：上传操作（记录上传人）
     */
    private Long uploadUserId;

    /**
     * 上传时间
     * 对应文档：上传操作（记录上传时间）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime uploadTime;
}
