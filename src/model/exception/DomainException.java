package model.exception;

public class DomainException extends RuntimeException {
	private static final long serialVersionUID = 1L; //numero de série padrão

	public DomainException (String msg) {
		super(msg);
	}
	
}
