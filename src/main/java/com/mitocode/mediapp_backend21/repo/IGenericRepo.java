package com.mitocode.mediapp_backend21.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean//lo usa como una clase de configuración 
public interface IGenericRepo <T, ID> extends JpaRepository<T,ID> {

}
