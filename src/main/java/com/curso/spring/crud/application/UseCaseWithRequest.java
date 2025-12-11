package com.curso.spring.crud.application;

public interface UseCaseWithRequest <Req, Res> {
    Res with(Req request);
}
