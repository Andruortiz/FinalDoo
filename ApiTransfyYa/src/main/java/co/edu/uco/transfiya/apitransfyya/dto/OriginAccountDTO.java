package co.edu.uco.transfiya.apitransfyya.dto;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.ObjectHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;
import co.edu.uco.transfiya.apitransfyya.entity.AccountStatusEntity;

import java.util.UUID;

public final  class OriginAccountDTO {
    private UUID id;
    private String name;
    private AccountStatusEntity status;
    private String fundsAvailable;
    private String limitTransfer;
    private String numberAccount;
    private String limitAmount;


    public OriginAccountDTO() {
        setId(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusEntity());
        setFundsAvailable(TextHelper.getDefault());
        setLimitTransfer(TextHelper.getDefault());
        setNumberAccount(TextHelper.getDefault());
        setLimitAmount(TextHelper.getDefault());

    }


    public OriginAccountDTO(UUID id) {
        setId(id);
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusEntity());
        setFundsAvailable(TextHelper.getDefault());
        setLimitTransfer(TextHelper.getDefault());
        setNumberAccount(TextHelper.getDefault());
        setFundsAvailable(TextHelper.getDefault());
    }


    public OriginAccountDTO(final UUID id, final String name, final String fundsAvailable, final  String limitTransfer, final  String numberAccount, final AccountStatusEntity status, final String limitAmount) {

        setId(id);
        setName(name);
        setStatus( status);
        setFundsAvailable(fundsAvailable);
        setLimitTransfer(limitTransfer);
        setNumberAccount(numberAccount);
        setLimitAmount(TextHelper.getDefault());
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = UUIDHelper.getUUIDHelper().getDefault(id);
    }

    public String getNumberAccount() {
        return numberAccount;
    }

    public void setNumberAccount(String numberAccount) {
        this.numberAccount = TextHelper.getDefaultWithTrim(numberAccount);
    }

    public String getLimitTransfer() {
        return limitTransfer;
    }

    public void setLimitTransfer(String limitTransfer) {
        this.limitTransfer = TextHelper.getDefaultWithTrim(limitTransfer);
    }

    public String getFundsAvailable() {
        return fundsAvailable;
    }

    public void setFundsAvailable(String fundsAvailable) {
        this.fundsAvailable = TextHelper.getDefaultWithTrim(fundsAvailable);
    }

    public AccountStatusEntity getStatus() {
        return status;
    }

    public void setStatus(AccountStatusEntity status) {
        this.status = ObjectHelper.getDefault(status, new AccountStatusEntity());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }

    public String getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(String limitAmount) {
        this.limitAmount = TextHelper.getDefaultWithTrim(limitAmount);
    }
}