public class ClassCuenta {

    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo =saldo;
    }
    public ClassCuenta(double saldo) {
        this.saldo = 0;
    }
    //funciones
    public double ingreso(){
        this.saldo=this.saldo + ingreso();
        return this.saldo;
    }
    public double retirada(){
        this.saldo=this.saldo - retirada();
        return this.saldo;
    }

}
