package com.virtual.app.HelloWorld.repository;

import com.virtual.app.HelloWorld.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoInMemoryRepo extends JpaRepository<Todo,Long> {

}
