package es.redmetro.rmr.dao.impl;
import java.sql.Connection;
import es.redmetro.rmr.dao.ITrenDAO;
import es.redmetro.rmr.vo.Tren;



public class TrenDaoJDBC implements ITrenDAO{
	
	private Connection conexion;
	public Tren buscarTrenPorId (int idTren) {
		return null;
	}
	
	public void anyadirTren(Tren tren) {
	}
	
	public void actualizarInformacionTren(Tren tren) {
	}
	
	public void borrarTren(int idTren) {
		
	}
}