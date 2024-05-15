package cz.cvut.fit.kvasvojt.sinis.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MapSchema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.method.HandlerMethod;

import java.util.Arrays;
import java.util.HashMap;

@Configuration
public class SpringDocConfiguration {


    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sinis")
                        .description("Dokumentation for API endpoints for sinis")
                        .version("1.0.0")
                        .contact(new Contact().name("Vojtech Kvas").email("kvasvojt@cvut.cz")))
                .addServersItem(new Server().url("https://sinis.sin.cvut.cz").description("Production Server"))
                .tags(Arrays.asList(
                        new Tag().name("Member").description("Groups all endpoints that are related to member."),
                        new Tag().name("Network").description("Groups all endpoints that are related to network."),
                        new Tag().name("Session").description("Groups all endpoints that are related to session."),
                        new Tag().name("Fitness").description("Groups all endpoints that are related to fitness."),
                        new Tag().name("Email").description("Groups all endpoints that are related to email."),
                        new Tag().name("Payment").description("Groups all endpoints that are related to payment."),
                        new Tag().name("Stuff").description("Groups all endpoints that are related to stuff."),
                        new Tag().name("Printer").description("Groups all endpoints that are related to printer."),
                        new Tag().name("Election").description("Groups all endpoints that are related to election.")
                ))
                .components(new Components().addSecuritySchemes("bearerAuth",
                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));


    }

    @Bean
    public OperationCustomizer customOperationCustomizer() {
        return (operation, handlerMethod) -> {


            if (!notUnauthorizedAndForbidden(handlerMethod)) {
                operation.getResponses().addApiResponse("401", new ApiResponse().description("Unauthorized"));
                operation.getResponses().addApiResponse("403", new ApiResponse().description("Forbidden"));
                operation.addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
            }

            if (!notUnauthorized(handlerMethod)) {
                operation.getResponses().addApiResponse("401", new ApiResponse().description("Unauthorized"));
                operation.addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
            }


            if (handlerMethod.getMethod().isAnnotationPresent(PostMapping.class) ||
                    handlerMethod.getMethod().isAnnotationPresent(PutMapping.class) ||
                    handlerMethod.getMethod().isAnnotationPresent(PatchMapping.class)
            ) {


                operation.getResponses().addApiResponse("400", new ApiResponse().description("Bad Request")
                        .content(new Content().addMediaType(
                                MediaType.APPLICATION_JSON_VALUE,
                                new io.swagger.v3.oas.models.media.MediaType()
                                        .schema(new MapSchema().example(new HashMap<String, String>() {{
                                            put("key", "Reason why request body is invalid.");
                                        }}))
                        )));
            }
            return operation;
        };
    }


    private boolean notUnauthorizedAndForbidden(HandlerMethod handlerMethod) {
        String path = handlerMethod.getMethod().getDeclaringClass().getSimpleName();
        String methodName = handlerMethod.getMethod().getName();
        return (path.equals("RoomController") && methodName.equals("getAll")) ||
                (path.equals("FacultyController") && methodName.equals("getAll")) ||
                (path.equals("RoleController") && methodName.equals("getAll")) ||
                (path.equals("MembershipTypeController") && methodName.equals("getAll")) ||
                (path.equals("UniversityController") && methodName.equals("getAll")) ||
                (path.equals("CountryController") && methodName.equals("getAll")) ||
                (path.equals("AuthController") && methodName.equals("login")) ||
                (path.equals("ElectionTypeController") && methodName.equals("getAll")) ||
                (path.equals("StuffController") && methodName.equals("getAll")) ||
                (path.equals("MemberController") && methodName.equals("addMember"));
    }

    private boolean notUnauthorized(HandlerMethod handlerMethod) {
        String path = handlerMethod.getMethod().getDeclaringClass().getSimpleName();
        String methodName = handlerMethod.getMethod().getName();
        return (path.equals("RoomController") && methodName.equals("getAll")) ||
                (path.equals("FacultyController") && methodName.equals("getAll")) ||
                (path.equals("MembershipTypeController") && methodName.equals("getAll")) ||
                (path.equals("UniversityController") && methodName.equals("getAll")) ||
                (path.equals("CountryController") && methodName.equals("getAll")) ||
                (path.equals("MemberController") && methodName.equals("addMember"));
    }
}
