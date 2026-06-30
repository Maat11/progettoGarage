package dao;
import dto.Tariffario;
import exception.PersonalException;

public interface TariffarioDAO {
	
	boolean Crea(Tariffario tariffario) throws PersonalException;
	
	boolean modifica(Tariffario tMod) throws PersonalException;
	
}
