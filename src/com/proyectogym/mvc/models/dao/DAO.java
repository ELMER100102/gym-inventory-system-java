package com.proyectogym.mvc.models.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface DAO<T> {
	public boolean insert(T item);
	public boolean update(T item, int id);
	public boolean delete(int id);
	
	public T getItem(int id);
	public List<T> getList();
}
