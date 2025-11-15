package co.edu.uco.transfiya.apitransfyya.crosscuting.messagecatalog;

import co.edu.uco.transfiya.apitransfyya.crosscuting.helper.TextHelper;

public enum MessageEnum {



    USER_ERROR_FECTORY_IS_NOT_EMPTY("Factoría no iniciada, ocurrio un error al iniciar la factoría"),
    TECHNICAL_ERROR_FECTORY_IS_NOT_EMPTY("Factoría no iniciada, ocurrio un error al iniciar la factoría"),





        private String title;
        private String content;

        private MessageEnum(final String title, final String content) {
            setTitle(title);
        setContent(content);}

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = TextHelper.getDefaultWithTrim(title);
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = TextHelper.getDefaultWithTrim(content);
            }



}

