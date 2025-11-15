package co.edu.uco.transfiya.apitransfyya.entity;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.ObjectHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class OriginAccountEntity {
    private UUID id;
    private String name;
    private AccountStatusEntity status;
    private String fundsAvailable;
    private String limitTransfer;
    private String numberAccount;
    private String limitAmount;




    public OriginAccountEntity() {
        setId(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusEntity());
        setFundsAvailable(TextHelper.getDefault());
        setLimitTransfer(TextHelper.getDefault());
        setNumberAccount(TextHelper.getDefault());
        setLimitAmount(TextHelper.getDefault());

    }

    public OriginAccountEntity(final UUID id) {
        setId(id);
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusEntity());
        setFundsAvailable(TextHelper.getDefault());
        setLimitTransfer(TextHelper.getDefault());
        setNumberAccount(TextHelper.getDefault());
        setLimitAmount(TextHelper.getDefault());
    }


    public OriginAccountEntity(final UUID id, final String name, final AccountStatusEntity status, final String fundsAvailable, final String limitTransfer, final String numberAccount, final String limitAmount) {
        setId(id);
        setName(name);
        setStatus(status);
        setFundsAvailable(fundsAvailable);
        setLimitTransfer(limitTransfer);
        setNumberAccount(numberAccount);
        setLimitAmount(limitAmount);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = UUIDHelper.getUUIDHelper().getDefault();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }

    public AccountStatusEntity getStatus() {
        return status;
    }

    public void setStatus(AccountStatusEntity status) {
        this.status = ObjectHelper.getDefault(status, new AccountStatusEntity());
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

    public void setNumberAccount(String numberAccount) {
        this.numberAccount = TextHelper.getDefaultWithTrim(numberAccount);
    }

    public String getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(String limitAmount) {
        this.limitAmount = TextHelper.getDefaultWithTrim(limitAmount);
    }
}