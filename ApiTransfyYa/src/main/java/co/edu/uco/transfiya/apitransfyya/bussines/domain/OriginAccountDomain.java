package co.edu.uco.transfiya.apitransfyya.bussines.domain;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;
import co.edu.uco.transfiya.apitransfyya.entity.AccountStatusEntity;

import java.util.UUID;

public final class OriginAccountDomain  extends Domain{
    private String name;
    private AccountStatusDomain status;
    private String fundsAvailable;
    private String limitTransfer;
    private String numberAccount;
    private String limitAmount;



public OriginAccountDomain() {
    super(UUIDHelper.getUUIDHelper().getDefault());
    setName(TextHelper.getDefault());
    setStatus(new AccountStatusDomain());
    setFundsAvailable(TextHelper.getDefault());
    setLimitTransfer(TextHelper.getDefault());
    setNumberAccount(TextHelper.getDefault());
    setLimitAmount(TextHelper.getDefault());

}




    public OriginAccountDomain(final UUID id) {
        super(id);
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusDomain());
        setFundsAvailable(TextHelper.getDefault());
        setLimitTransfer(TextHelper.getDefault());
        setNumberAccount(TextHelper.getDefault());
        setFundsAvailable(TextHelper.getDefault());
    }


    public OriginAccountDomain(final UUID id, final String name, final AccountStatusDomain status, final String fundsAvailable, final String limitTransfer, final String numberAccount, final String limitAmount) {
        super(id);
        setName(name);
        setStatus(status);
        setFundsAvailable(fundsAvailable);
        setLimitTransfer(limitTransfer);
        setNumberAccount(numberAccount);
        setLimitAmount(limitAmount);
    }





    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }

    public AccountStatusDomain getStatus() {
        return status;
    }

    public void setStatus(AccountStatusDomain status) {
        this.status = (status == null) ? new AccountStatusDomain() : status;
    }

    public String getFundsAvailable() {
        return fundsAvailable;
    }

    public void setFundsAvailable(String fundsAvailable) {
        this.fundsAvailable = TextHelper.getDefaultWithTrim(fundsAvailable);
    }

    public String getLimitTransfer() {
        return limitTransfer;
    }

    public void setLimitTransfer(String limitTransfer) {
        this.limitTransfer = TextHelper.getDefaultWithTrim(limitTransfer);
    }

    public String getNumberAccount() {
        return numberAccount;
    }

    public void setNumberAccount(final String numberAccount) {
        this.numberAccount = TextHelper.getDefaultWithTrim(numberAccount);
    }

    public String getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(String limitAmount) {
        this.limitAmount = TextHelper.getDefaultWithTrim(limitAmount);
    }
}
