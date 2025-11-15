package co.edu.uco.transfiya.apitransfyya.dto;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class BankDTO {
    private UUID id;
    private String name;
    public String limitTransferBank;


    public BankDTO() {
        setId(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }


    public BankDTO(final UUID id) {
        setId(id);
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }



    public BankDTO(final UUID id, final String name, final String limitTransferBank) {
        setId(id);
        setName(name);
        setLimitTransferBank(limitTransferBank);
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = UUIDHelper.getUUIDHelper().getDefault(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }

    public String getLimitTransferBank() {
        return limitTransferBank;
    }

    public void setLimitTransferBank(String limitTransferBank) {
        this.limitTransferBank = TextHelper.getDefaultWithTrim(limitTransferBank);
    }
}
