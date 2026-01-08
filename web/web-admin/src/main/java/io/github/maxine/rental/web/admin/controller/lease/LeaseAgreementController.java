package io.github.maxine.rental.web.admin.controller.lease;


import io.github.maxine.rental.common.result.Result;
import io.github.maxine.rental.model.entity.LeaseAgreement;
import io.github.maxine.rental.model.enums.LeaseStatus;
import io.github.maxine.rental.web.admin.service.LeaseAgreementService;
import io.github.maxine.rental.web.admin.vo.agreement.AgreementQueryVo;
import io.github.maxine.rental.web.admin.vo.agreement.AgreementVo;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@Tag(name = "租约管理")
@RestController
@RequestMapping("/admin/agreement")
public class LeaseAgreementController {

    @Autowired
    private LeaseAgreementService service;

    @Operation(summary = "保存或修改租约信息")
    @PostMapping("saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody LeaseAgreement leaseAgreement) {
        service.saveOrUpdate(leaseAgreement);
        return Result.ok();
    }

    @Operation(summary = "根据条件分页查询租约列表")
    @GetMapping("page")
    public Result<IPage<AgreementVo>> page(@RequestParam long current, @RequestParam long size, AgreementQueryVo queryVo) {
        Page<AgreementVo> page = new Page<>(current, size);
        IPage<AgreementVo> result = service.pageItem(page, queryVo);
        return Result.ok(result);
    }

    @Operation(summary = "根据id查询租约信息")
    @GetMapping(name = "getById")
    public Result<AgreementVo> getById(@RequestParam Long id) {
        AgreementVo agreementVo = service.getAgreementById(id);
        return Result.ok(agreementVo);
    }

    @Operation(summary = "根据id删除租约信息")
    @DeleteMapping("removeById")
    public Result<Void> removeById(@RequestParam Long id) {
        service.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "根据id更新租约状态")
    @PostMapping("updateStatusById")
    public Result<Void> updateStatusById(@RequestParam Long id, @RequestParam LeaseStatus status) {
        LambdaUpdateWrapper<LeaseAgreement> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(LeaseAgreement::getId, id);
        updateWrapper.set(LeaseAgreement::getStatus, status);
        service.update(updateWrapper);
        return Result.ok();
    }

    @Operation(summary = "審查通過租約", description = "將租約狀態從「審查中」變更為「審查通過」")
    @PostMapping("approveReview")
    public Result<Void> approveReview(@RequestParam Long id) {
        LambdaUpdateWrapper<LeaseAgreement> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(LeaseAgreement::getId, id);
        updateWrapper.eq(LeaseAgreement::getStatus, LeaseStatus.REVIEWING);
        updateWrapper.set(LeaseAgreement::getStatus, LeaseStatus.REVIEW_APPROVED);
        boolean updated = service.update(updateWrapper);
        if (!updated) {
            return Result.fail(201, "審查通過失敗：租約狀態不是「審查中」");
        }
        return Result.ok();
    }

    @Operation(summary = "審查不通過租約", description = "將租約狀態從「審查中」變更為「審查不通過」")
    @PostMapping("rejectReview")
    public Result<Void> rejectReview(@RequestParam Long id) {
        LambdaUpdateWrapper<LeaseAgreement> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(LeaseAgreement::getId, id);
        updateWrapper.eq(LeaseAgreement::getStatus, LeaseStatus.REVIEWING);
        updateWrapper.set(LeaseAgreement::getStatus, LeaseStatus.REVIEW_REJECTED);
        boolean updated = service.update(updateWrapper);
        if (!updated) {
            return Result.fail(201, "審查不通過失敗：租約狀態不是「審查中」");
        }
        return Result.ok();
    }

}

