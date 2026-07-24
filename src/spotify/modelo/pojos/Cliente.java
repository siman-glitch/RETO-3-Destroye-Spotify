package spotify.modelo.pojos;

import java.time.LocalDate;
import java.util.Objects;

public class Cliente extends Usuario {

	public String nombre;
	   public String apellido;
	   private String idioma;	  
	   public LocalDate fechaNacimiento;
	   public int edad;
	   public LocalDate fechaRegistro;
	
	   public boolean esPremium;
	   public LocalDate fechaFinPremium;
		public Cliente(String nombre, String apellido, String idioma, LocalDate fechaNacimiento, int edad,
				LocalDate fechaRegistro, boolean esPremium, LocalDate fechaFinPremium) {
			super();
			this.nombre = nombre;
			this.apellido = apellido;
			this.idioma = idioma;
			this.fechaNacimiento = fechaNacimiento;
			this.edad = edad;
			this.fechaRegistro = fechaRegistro;
			this.esPremium = esPremium;
			this.fechaFinPremium = fechaFinPremium;
		}
		public Cliente() {
			super();
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public String getApellido() {
			return apellido;
		}
		public void setApellido(String apellido) {
			this.apellido = apellido;
		}
		public String getIdioma() {
			return idioma;
		}
		public void setIdioma(String idioma) {
			this.idioma = idioma;
		}
		public LocalDate getFechaNacimiento() {
			return fechaNacimiento;
		}
		public void setFechaNacimiento(LocalDate fechaNacimiento) {
			this.fechaNacimiento = fechaNacimiento;
		}
		public int getEdad() {

			// kan7sbo 3am ch7al mn fecha nacimiento l lyoum
			return java.time.Period.between(
					fechaNacimiento,
					java.time.LocalDate.now()
			).getYears();
		}
		public void setEdad(int edad) {
			this.edad = edad;
		}
		public LocalDate getFechaRegistro() {
			return fechaRegistro;
		}
		public void setFechaRegistro(LocalDate fechaRegistro) {
			this.fechaRegistro = fechaRegistro;
		}
		public boolean isEsPremium() {
			return esPremium;
		}
		public void setEsPremium(boolean esPremium) {
			this.esPremium = esPremium;
		}
		public LocalDate getFechaFinPremium() {
			return fechaFinPremium;
		}
		public void setFechaFinPremium(LocalDate fechaFinPremium) {
			this.fechaFinPremium = fechaFinPremium;
		}
		@Override
		public String toString() {
			return "Cliente [nombre=" + nombre + ", apellido=" + apellido + ", idioma=" + idioma + ", fechaNacimiento="
					+ fechaNacimiento + ", edad=" + edad + ", fechaRegistro=" + fechaRegistro + ", esPremium="
					+ esPremium + ", fechaFinPremium=" + fechaFinPremium + "]";
		}
		@Override
		public int hashCode() {
			return Objects.hash(apellido, edad, esPremium, fechaFinPremium, fechaNacimiento, fechaRegistro, idioma,
					nombre);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Cliente other = (Cliente) obj;
			return Objects.equals(apellido, other.apellido) && edad == other.edad && esPremium == other.esPremium
					&& Objects.equals(fechaFinPremium, other.fechaFinPremium)
					&& Objects.equals(fechaNacimiento, other.fechaNacimiento)
					&& Objects.equals(fechaRegistro, other.fechaRegistro) && idioma == other.idioma
					&& Objects.equals(nombre, other.nombre);
		}  
	    
	    
	    
	    
	
}
