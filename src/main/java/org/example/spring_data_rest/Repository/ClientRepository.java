package org.example.spring_data_rest.Repository;

import org.example.spring_data_rest.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.config.Projection;

@RepositoryRestResource
public interface ClientRepository extends JpaRepository<Client, Long > {
    @Projection(name = "clientDetails", types = Client.class)
    public interface ClientProjection {
        public String getNom();
        public String getEmail();
    }
}

