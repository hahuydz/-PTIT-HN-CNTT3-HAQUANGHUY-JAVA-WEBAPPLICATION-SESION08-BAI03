package ss08.javaweb.it210_ss08_03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import ss08.javaweb.it210_ss08_03.customerValidator.MultipleOfTenThousand;

public class WithdrawRequestDto {
    @NotNull(message = "Khong duoc de trong")
    @Min(value = 50000, message = "Phai >= 50.000")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}