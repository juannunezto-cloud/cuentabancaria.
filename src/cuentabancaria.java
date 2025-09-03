import netscape.CuentaBancaria;

public class cuentabancaria {

    public cuentabancaria(double ignoredSaldo) {
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}

