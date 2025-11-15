package co.edu.uco.transfiya.apitransfyya.bussines.domain;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class AccountStatusDomain extends Domain{
    private String name;



    public AccountStatusDomain() {
        super(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
    }


    public AccountStatusDomain(final UUID id) {
        super(UUIDHelper.getUUIDHelper().getDefault(id));
        setName(TextHelper.getDefault());
    }

    public AccountStatusDomain(final UUID id, final String name) {
        super(UUIDHelper.getUUIDHelper().getDefault(id));
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = TextHelper.getDefaultWithTrim(name);
    }
}
