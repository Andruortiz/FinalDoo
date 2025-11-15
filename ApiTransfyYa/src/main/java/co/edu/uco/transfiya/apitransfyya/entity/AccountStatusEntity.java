package co.edu.uco.transfiya.apitransfyya.entity;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;
import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.UUIDHelper;

import java.util.UUID;

public final class AccountStatusEntity {


    private UUID id;
    private String name;




    public AccountStatusEntity() {

        setId(UUIDHelper.getUUIDHelper().getDefault());
        setName(TextHelper.getDefault());
    }



    public AccountStatusEntity(final UUID id) {


        setId(id);
        setName(TextHelper.getDefault());
    }



    public AccountStatusEntity(final UUID id, final String name) {
        setId(id);
        setName(name);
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







}
