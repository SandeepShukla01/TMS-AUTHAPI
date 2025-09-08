package com.tmdb.auth_api.connector;

import com.tmdb.auth_api.models.Employee;
import com.tmdb.auth_api.models.Role;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
public class DBAPI {

    @Value("${db.api.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Call the DB API to get an Employee by email.
     */
    public Employee callGetEmployeeByEmailEndpoint(String emailId) {
        String url = baseUrl + "/employee/email/" + emailId;
        RequestEntity<Void> request = RequestEntity.get(url).build();
        ResponseEntity<Employee> resp = restTemplate.exchange(request, Employee.class);
        return resp.getBody();
    }

    /**
     * Call the DB API to get a Role by organization ID and role name.
     */
    public Role callGetRoleByOrgIdEndpoint(UUID orgId, String roleName) {
        String url = baseUrl + "/role/" + orgId + "/" + roleName;
        RequestEntity<Void> request = RequestEntity.get(url).build();
        ResponseEntity<Role> resp = restTemplate.exchange(request, Role.class);
        return resp.getBody();
    }
}
