package Ejercicios;

public class Nodo {
	protected String nombre, apellido;
	protected int telefono;
	protected Nodo izq,der;
	
	public int buscaTelefono(String nomBuscado, String apellBuscado) {
		int compare=(apellido+nombre).compareTo(apellBuscado+nomBuscado);
		if (compare==0)
			return telefono;
		if(izq==null&&der==null)
			return -1;
		if (compare>0)
			if(der!=null)
				der.buscaTelefono(nomBuscado, apellBuscado);
			else return -1;
		throw new java.lang.RuntimeException();
	}
}

public class BST{
	private Nodo raiz;
	public int buscaTelefono(String nomBuscado, String apellBuscado) {
		return raiz.buscaTelefono(nomBuscado, apellBuscado);
	}
}
