package com.sistema.login.repositories;

import com.sistema.login.model.LogAcessoMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LogAcessoMongoRepository extends MongoRepository<LogAcessoMongo, String> {
}
