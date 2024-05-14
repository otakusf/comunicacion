package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.UCuencaIDService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.ucuencaid.UCuencaIDInPort;
import ec.edu.ucuenca.util.exception.UCuencaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * Use case for obtaining the most recent UCuencaID based on a given identification number.
 * This class implements the {@link UCuencaIDInPort} interface, serving as an entry point in the Hexagonal Architecture,
 * allowing it to be called from various external projects and parts of the application.
 *
 * The use case encapsulates the business logic necessary to fetch and return the latest UCuencaID, abstracting away the details of how
 * the data is retrieved. By using {@link UCuencaIDServiceFactory} to create the {@link UCuencaIDService}, this class also ensures that
 * the underlying service is properly configured with all required dependencies, adhering to the principles of Dependency Inversion.
 *
 * Example Usage:
 * UCuencaIDUseCase useCase = new UCuencaIDUseCase();
 * try {
 *     UCuencaID ucuencaID = useCase.ejecutar("0107100265");
 *     System.out.println("Retrieved UCuencaID: " + ucuencaID);
 * } catch (UCuencaException e) {
 *     System.err.println("Error retrieving UCuencaID: " + e.getMessage());
 * }
 */
public class UCuencaIDUseCase implements UCuencaIDInPort {


    private UCuencaIDService ucuencaIDService;
    /**
     * Constructs a new UCuencaIDUseCase with a fully configured {@link UCuencaIDService}.
     * The service is created through the {@link UCuencaIDServiceFactory}, ensuring that all components are properly initialized.
     */
    public UCuencaIDUseCase (){
        this.ucuencaIDService = UCuencaIDServiceFactory.createService();
    }

    /**
     * Executes the use case to retrieve the most recent UCuencaID based on the given identification number.
     * This method serves as the primary entry point for the use case, encapsulating the process of obtaining the UCuencaID data.
     *
     * @param identificacion The identification number for which the UCuencaID is requested.
     * @return UCuencaID The most recent UCuencaID associated with the given identification number.
     * @throws UCuencaException If there is any issue in retrieving the UCuencaID, encapsulating both business and technical exceptions.
     */
    @Override
    public UCuencaID ejecutar(String identificacion) throws UCuencaException {
        return ucuencaIDService.obtenerUCuencaIDMasReciente(identificacion);
    }
}
