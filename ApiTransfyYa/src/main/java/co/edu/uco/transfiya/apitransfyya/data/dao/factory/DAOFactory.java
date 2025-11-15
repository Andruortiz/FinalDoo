package co.edu.uco.transfiya.apitransfyya.data.dao.factory;

import co.edu.uco.transfiya.apitransfyya.crosscuting.exception.TransfyYaExption;
import co.edu.uco.transfiya.apitransfyya.crosscuting.messagecatalog.MessageEnum;
import co.edu.uco.transfiya.apitransfyya.data.dao.factory.PosgreSql.PosgreSqlDAOFactory;

public abstract class DAOFactory {

    protected Conection conection;


    public static DAOFactory getFactory(final FactoryEnum factoryType) {


        if (FactoryEnum.POSTGRESQL.equals(factoryType)) {
            return new PosgreSqlDAOFactory();
        } else {
            var userMessage = MessageEnum.USER_ERROR_FECTORY_IS_NOT_EMPTY.getContent();
            var technicalMessage = MessageEnum.TECHNICAL_ERROR_FECTORY_IS_NOT_EMPTY.getContent();
            throw TransfyYaExption.create(userMessage, technicalMessage);
        }


    }


}
