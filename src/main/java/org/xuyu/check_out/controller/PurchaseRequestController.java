package org.xuyu.check_out.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xuyu.check_out.dto.PurchaseRequestDTO;
import org.xuyu.check_out.entity.PurchaseRequest;
import org.xuyu.check_out.service.PurchaseRequestService;
import org.xuyu.check_out.utils.Result;

@RestController
@RequestMapping("/api/purchase/request")
public class PurchaseRequestController {

    @Autowired
    private PurchaseRequestService purchaseRequestService;

    /**
     * 新增采购申请
     */
    @PostMapping("/add")
    public Result<Boolean> addPurchaseRequest(@RequestBody PurchaseRequestDTO dto) {
        boolean success = purchaseRequestService.addPurchaseRequest(dto);
        return success ? Result.success(true) : Result.fail("新增采购申请失败");
    }

    /**
     * 分页查询采购申请
     */
    @GetMapping("/page")
    public Result<IPage<PurchaseRequest>> getPurchaseRequestPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String applicantName,
            @RequestParam(required = false) String purchaseType
    ) {
        IPage<PurchaseRequest> page = purchaseRequestService.getPurchaseRequestPage(
                pageNum, pageSize, applicantName, purchaseType
        );
        return Result.success(page);
    }

    /**
     * 查询采购申请详情（含明细）
     */
    @GetMapping("/detail/{requestId}")
    public Result<PurchaseRequest> getRequestDetail(@PathVariable Long requestId) {
        PurchaseRequest request = purchaseRequestService.getRequestWithDetail(requestId);
        return Result.success(request);
    }

    /**
     * 删除采购申请（仅允许“待审批”状态删除）
     */
    @DeleteMapping("/delete/{requestId}")
    public Result<Boolean> deletePurchaseRequest(@PathVariable Long requestId) {
        boolean success = purchaseRequestService.deletePurchaseRequest(requestId);
        return success ? Result.success(true) : Result.fail("删除采购申请失败（仅允许待审批状态删除）");
    }
}
