package org.xuyu.check_out.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.entity.OrderFile;
import org.xuyu.check_out.entity.PurchaseOrder;
import org.xuyu.check_out.service.FileService;
import org.xuyu.check_out.service.PurchaseOrderService;
import org.xuyu.check_out.utils.Result;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase/order")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private FileService fileService;

    /**
     * 分页查询采购订单（支持状态筛选）
     * @param pageNum 页码（默认1）
     * @param pageSize 每页条数（默认10）
     * @param orderStatus 订单状态（待付款/已付款/已收货，非必传）
     * @param applicantId 申请人ID（可选，筛选当前用户关联订单）
     * @return 订单分页列表
     */
    @GetMapping("/page")
    public Result<IPage<PurchaseOrder>> getOrderPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String orderStatus,
            @RequestParam(required = false) Long applicantId
    ) {
        IPage<PurchaseOrder> orderPage = purchaseOrderService.getOrderPage(pageNum, pageSize, orderStatus, applicantId);
        return Result.success(orderPage);
    }

    /**
     * 上传采购合同文件（MinIO存储）
     * @param orderId 订单ID（关联订单）
     * @param file 合同文件（PDF/Word）
     * @return 文件上传结果（含访问URL）
     */
    @PostMapping("/upload/contract")
    public Result<OrderFile> uploadContractFile(
            @RequestParam Long orderId,
            @RequestParam("file") MultipartFile file
    ) {
        // 校验文件类型（仅允许PDF/Word）
        String contentType = file.getContentType();
        if (!"application/pdf".equals(contentType) && !"application/msword".equals(contentType)
                && !"application/vnd.openxmlformats-officedocument.wordprocessingml.document".equals(contentType)) {
            return Result.paramError("仅支持PDF、Word格式文件");
        }
        try {
            // 调用文件服务上传，标记文件类型为“采购合同”
            OrderFile orderFile = fileService.uploadOrderFile(orderId, file, "采购合同");
            return Result.success(orderFile);
        } catch (Exception e) {
            return Result.fail("合同上传失败：" + e.getMessage());
        }
    }

    /**
     * 查询订单关联的文件列表（合同、付款凭证等）
     * @param orderId 订单ID
     * @return 文件列表（含访问URL）
     */
    @GetMapping("/files/{orderId}")
    public Result<List<OrderFile>> getOrderFiles(@PathVariable Long orderId) {
        List<OrderFile> fileList = purchaseOrderService.getOrderFiles(orderId);
        return Result.success(fileList);
    }

    /**
     * 财务执行付款操作（更新订单状态+上传付款凭证）
     * @param orderId 订单ID
     * @param paymentFile 付款凭证文件
     * @param payAmount 付款金额
     * @return 付款操作结果
     */
    @PostMapping("/pay")
    public Result<Boolean> doPayment(
            @RequestParam Long orderId,
            @RequestParam("paymentFile") MultipartFile paymentFile,
            @RequestParam String payAmount
    ) {
        try {
            // 1. 上传付款凭证（文件类型标记为“付款凭证”）
            OrderFile paymentFileRecord = fileService.uploadOrderFile(orderId, paymentFile, "付款凭证");
            // 2. 更新订单状态为“已付款”
            boolean updateSuccess = purchaseOrderService.updateOrderStatus(orderId, "已付款", payAmount);
            return updateSuccess ? Result.success(true) : Result.fail("付款状态更新失败");
        } catch (Exception e) {
            return Result.fail("付款操作失败：" + e.getMessage());
        }
    }
}
