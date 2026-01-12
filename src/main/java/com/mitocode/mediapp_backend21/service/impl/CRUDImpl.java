package com.mitocode.mediapp_backend21.service.impl;

import java.util.List;



import com.mitocode.mediapp_backend21.repo.IGenericRepo;
import com.mitocode.mediapp_backend21.service.ICRUD;

public abstract class CRUDImpl<T, ID>  implements  ICRUD<T, ID> {

// como es un método abstracto solo debe estra en una clase abstracta
  protected abstract  IGenericRepo<T, ID> getRepo();


    @Override
    public T save(T t) {
        
        return getRepo().save(t);
    }

    @Override
    public T update(T t) {
        return getRepo().save(t);

    }

    @Override
    public T findById(ID id) {
        
        return getRepo().findById(id).orElse(null);
    }

    @Override
    public List<T> findAll() {
        
        return getRepo().findAll();
    }

    @Override
    public void delete(ID id) {
         getRepo().deleteById(id);

    }


}
