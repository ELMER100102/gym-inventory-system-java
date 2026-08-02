package com.proyectogym.mvc.controllers;

import java.util.List;

public interface Controller<T> {

	public void index();
	public void create();
	public void edit(int id);
	public void show(int id);

	public String[] getColumns();
	public Object[][] getData();

	public void store(T item);
	public void update(T updated, int id);
	public void destroy(int id);

	public List<T> all();
	public T find(int id);

}
