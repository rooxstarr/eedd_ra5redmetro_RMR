package es.redmetro.rmr.dao;

import es.redmetro.rmr.vo.Tren;

public interface ITrenDAO {
	public Tren buscarTrenPorId(int idTren);
	public void anyadirTren(Tren tren);
	public void actualizarInformacionTren(Tren tren);
	public void borrarTren(int idTren);

}
