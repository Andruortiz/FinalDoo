package co.edu.uco.transfiya.apitransfyya.bussines.domain;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public class DestinationAccountDomain extends Domain{
    private String name;
    private AccountStatusDomain status;



    public DestinationAccountDomain() {
        super(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusDomain());
    }


    public DestinationAccountDomain(final UUID id) {
        super(UUIDHelper.getUUIDHelper().getDefault(id));
        setName(TextHelper.getDefault());
        setStatus(new AccountStatusDomain());
    }

    public DestinationAccountDomain(final UUID id, final String name, final AccountStatusDomain status) {
        super(UUIDHelper.getUUIDHelper().getDefault(id));
        setName(name);
        setStatus(status);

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

    public void  setStatus(AccountStatusDomain status) {
        this.status = (status == null) ? new AccountStatusDomain() : status;
    }
}
