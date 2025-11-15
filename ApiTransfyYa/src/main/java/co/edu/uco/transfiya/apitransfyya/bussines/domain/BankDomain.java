package co.edu.uco.transfiya.apitransfyya.bussines.domain;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public class BankDomain extends Domain{
    private String name;
    public String limitTransferBank;


    public BankDomain () {
        super(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }

    public BankDomain(final UUID id) {
        super (UUIDHelper.getUUIDHelper().getDefault(id));
        setName(TextHelper.getDefault());
        setLimitTransferBank(TextHelper.getDefault());
    }


    public BankDomain (final UUID id,  String name, final String limitTransferBank) {
        super (UUIDHelper.getUUIDHelper().getDefault(id));
        setName(name);
        setLimitTransferBank(limitTransferBank);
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
