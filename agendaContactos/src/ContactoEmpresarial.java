public class ContactoEmpresarial extends Contacto{
    private String empresa;
    //CONSTRUCTOR
    public ContactoEmpresarial(String nombre,String telefono,String email,String empresa){
        super(nombre, telefono, email);
        setEmpresa(empresa);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        if (empresa.isEmpty()){
            throw new IllegalArgumentException("error al ingresar el nombre de la empresa");
        }else {
            this.empresa = empresa;
        }
    }
//IMPELMENTACIONES

    @Override
    public boolean validar() {
        return super.validar() && this.empresa != null && !this.empresa.isEmpty();
    }

    @Override
    public String toString() {
        return "Empresa: "+getEmpresa()+"\n"+super.toString();
    }
}
