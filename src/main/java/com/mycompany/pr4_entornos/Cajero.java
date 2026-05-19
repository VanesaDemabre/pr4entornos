/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pr4_entornos;

/**
 *
 * @author VanesaDemabre
 * @version 1.0
 */
public class Cajero {
     String n;
    int c;
    double t;
    ArrayList<Producto> ps;
    /**
     * Crea una instancia de Cajero asociada a un nombre de operador
     * e inicializa los contadores acumulados y la lista de productos.
     * @param n El nombre del cajero u operador.
     */
    public Cajero(String n) {
        this.n = n;
        this.c = 0;
        this.t = 0;
        this.ps = new ArrayList<>();
    }
    /**
     * Añade un nuevo producto a la lista de la compra actual.
     * @param p El objeto Producto que se va a añadir.
     */
    public void ANADIRPRODUCTO(Producto p) {
        ps.add(p);
    }
    /**
     * Elimina un producto específico de la lista de la compra actual.
     * * @param p El objeto Producto que se desea retirar.
     */
    public void eliminarProDUCTO(Producto p) {
        ps.remove(p);
    }
    /**
     * Procesa el cobro de los productos actuales, calcula el subtotal, el IVA (21%) y el total.
     * Muestra el ticket por consola, incrementa el histórico de caja y vacía la lista de la compra.
     */
    public void cobrar() {
        double subt = 0;
        for (Producto p : ps) {
            subt = subt + p.calcularImporte();
        }
        double iva = subt * 0.21;
        double tot = subt + iva;

        System.out.println("===== TICKET =====");
        System.out.println("Cajero: " + n);
        for (Producto p : ps) {
            System.out.println(p.getNombre() + " x" + p.getCantidad()
                    + " = " + String.format("%.2f", p.calcularImporte()) + " EUR");
        }
        System.out.println("------------------");
        System.out.println("Subtotal: " + String.format("%.2f", subt) + " EUR");
        System.out.println("IVA (21%): " + String.format("%.2f", iva) + " EUR");
        System.out.println("TOTAL: " + String.format("%.2f", tot) + " EUR");
        System.out.println("==================");

        c = c + 1;
        t = t + tot;
        ps.clear();
    }
    /**
     * Realiza el cierre definitivo de la caja, calculando el desglose del IVA recaudado
     * y mostrando el total de tickets emitidos junto con la facturación total del día.
     */
    public void cierreCaja() {
        double ivaRec = t - (t / (1 + 0.21));

        System.out.println("===== CIERRE DE CAJA =====");
        System.out.println("Cajero: " + n);
        System.out.println("--------------------------");
        System.out.println("Tickets emitidos: " + c);
        System.out.println("Total facturado:  " + String.format("%.2f", t) + " EUR");
        System.out.println("IVA recaudado:    " + String.format("%.2f", ivaRec) + " EUR");
        System.out.println("==========================");
    }
    /**
     * Comprueba si la lista de la compra actual no contiene ningún producto.
      * @return true si el ticket está vacío, false si tiene productos acumulados.
     */
    public boolean ticketVacio() {
        return ps.isEmpty();
    }
    /**
     * Devuelve la cantidad total de tickets cobrados durante la jornada.
     * @return El número acumulado de tickets emitidos.
     */
    public int getTicketsEmitidos() {
        return c;
    }
    /**
     * Devuelve la facturación total acumulada en euros durante el día.
     * @return El importe total bruto facturado.
     */
    public double getTotalDia() {
        return t;
    }
}

    
    
    

