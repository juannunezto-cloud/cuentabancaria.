class CentaBarbarian {

    private double saldo;

    public CentaBarbarian() {
        this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso: " + monto);
        } else {
            System.out.println("El monto a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso: " + monto);
            } else {
                System.out.println("Fondos insuficientes. Saldo disponible: " + saldo);
            }
        } else {
            System.out.println("El monto a retirar debe ser mayor que 0.");
        }
    }


    public double getSaldo() {
        return saldo;
    }


    public static void main(String[] args) {
        CentaBarbarian cuenta = new CentaBarbarian();
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}
