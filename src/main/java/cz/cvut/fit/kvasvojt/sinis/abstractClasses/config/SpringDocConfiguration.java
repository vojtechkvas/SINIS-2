package cz.cvut.fit.kvasvojt.sinis.abstractClasses.config;


import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;

import java.util.Arrays;

@Configuration
public class SpringDocConfiguration {

    @Bean
    public OperationCustomizer customOperationCustomizer() {
        return (operation, handlerMethod) -> {
            if (!shouldExcludeEndpoint(handlerMethod)) {
                operation.getResponses().addApiResponse("401", new ApiResponse().description("Unauthorized"));
                operation.getResponses().addApiResponse("403", new ApiResponse().description("Forbidden"));
            }


    //       customizeResponse(operation, HttpStatus.OK);
     //     customizeResponse(operation, HttpStatus.CREATED);
            return operation;
        };
    }

    private boolean shouldExcludeEndpoint(HandlerMethod handlerMethod) {
        String path = handlerMethod.getMethod().getDeclaringClass().getSimpleName();
        String methodName = handlerMethod.getMethod().getName();
        return (path.equals("RoomController") && methodName.equals("getRooms")) ||
                (path.equals("FacultyController") && methodName.equals("getFaculties")) ||
                (path.equals("UniversityController") && methodName.equals("getUniversities")) ||
                (path.equals("CountryController") && methodName.equals("getCountries")) ||
                (methodName.equals("login")) ||
                (path.equals("MemberController") && methodName.equals("addMember"));
    }

    private void customizeResponse(Operation operation, HttpStatus status) {
        String statusCode = Integer.toString(status.value());
        ApiResponse response = operation.getResponses().getOrDefault(statusCode, new ApiResponse());
        response.description(status.getReasonPhrase());
        if (response.getContent() == null) {
            return;
          //  response.setContent(new Content());
        }
    //    response.getContent().addMediaType("application/json", new MediaType());
        operation.getResponses().put(statusCode, response);
    }

}
