package com.example.demomv.service;

import java.util.List;

import com.example.demomv.entity.Tarefa;

public interface TarefaService {
	void salvar(Tarefa tarefa);
	void editar(Tarefa tarefa);
	void excluir(Long id);
	Tarefa buscarPorId(Long id);
	List<Tarefa> buscaTodos();
}