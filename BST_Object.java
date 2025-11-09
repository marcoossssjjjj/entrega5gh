package Ejercicios;

//Arboles Binarios

public class BST_Object {
	private class Nodo{
		Object clave;
		Object valor;
		Nodo izq;
		Nodo der;
		Nodo(Object clave, Object valor){
			this.clave=clave;
			this.valor=valor;
	
		}
	}
	private Nodo root;
	public void put(Object clave, Object valor) {
		root=put(root, clave, valor);
	}
	private Nodo put(Nodo nodo, Object clave, Object valor) {
		if(nodo==null)
			return new Nodo(clave, valor);
		if(clave.equals(nodo.clave))
			nodo.valor=valor;
		else if(clave.hashCode()<= nodo.clave.hashCode())
			nodo.izq=put(nodo.izq,clave, valor);
		else 
			nodo.der=put(nodo.der,clave, valor);
		return nodo;
	}
}
