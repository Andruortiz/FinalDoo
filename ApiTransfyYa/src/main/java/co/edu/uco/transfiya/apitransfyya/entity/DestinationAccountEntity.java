package co.edu.uco.transfiya.apitransfyya.entity;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.ObjectHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class DestinationAccountEntity {
    private UUID id;
    private String name;
    private AccountStatusEntity status;
    private String numberAccount;




public DestinationAccountEntity() {

    setId(UUIDHelper.getUUIDHelper().getDefault());
    setName(TextHelper.getDefault());
    setStatus(new AccountStatusEntity());
    setNumberAccount(TextHelper.getDefault());

}

public DestinationAccountEntity(final UUID id) {
    setId(id);
    setName(TextHelper.getDefault());
    setStatus(new AccountStatusEntity());
    setNumberAccount(TextHelper.getDefault());
}

public DestinationAccountEntity(final UUID id, final String name, final AccountStatusEntity status, final String numberAccount) {
    setId(id);
    setName(name);
    setStatus(status);
    setNumberAccount(numberAccount);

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

    public String getNumberAccount() {
        return numberAccount;
    }

    public void setNumberAccount(String numberAccount) {
        this.numberAccount = TextHelper.getDefaultWithTrim(numberAccount);
    }
}
