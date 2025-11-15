package co.edu.uco.transfiya.apitransfyya.entity;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class BankEntity {
    private UUID id;
    private String name;
    public String limitTransferBank;



    public BankEntity() {
        setId(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }

    public BankEntity(final UUID id) {
        setId(id);
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }

    public BankEntity(final UUID id, final String name, final String limitTransferBank) {
        setId(id);
        setName(name);
        setLimitTransferBank(limitTransferBank);
    }


    public UUID getId() {
        return id;
    }

    public void setId(final UUID id) {
        this.id = UUIDHelper.getUUIDHelper().getDefault(id);
    }

    public String getLimitTransferBank() {
        return limitTransferBank;
    }

    public void setLimitTransferBank(final String limitTransferBank) {
        this.limitTransferBank = TextHelper.getDefaultWithTrim(limitTransferBank);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }
}
