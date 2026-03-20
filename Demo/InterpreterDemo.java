package Demo;

import Expressions.AndExpression;
import Expressions.Expression;
import Expressions.NotExpression;
import Expressions.OrExpression;
import Expressions.TerminalExpression;

public class InterpreterDemo {

    // ── SUJETO: arrendatario OR inquilino 
    public static Expression getSujetoExpression() {
        Expression arrendatario = new TerminalExpression("arrendatario");
        Expression inquilino = new TerminalExpression("inquilino");
        return new OrExpression(arrendatario, inquilino);
    }

    // ── ACCIÓN: pagará OR abonará 
    public static Expression getAccionExpression() {
        Expression pagara = new TerminalExpression("pagará");
        Expression abonara = new TerminalExpression("abonará");
        return new OrExpression(pagara, abonara);
    }

    // ── COMPLEMENTO 1 (objeto): renta OR canon 
    public static Expression getComplemento1Expression() {
        Expression renta = new TerminalExpression("renta");
        Expression canon = new TerminalExpression("canon");
        return new OrExpression(renta, canon);
    }

    // ── COMPLEMENTO 2 (tiempo): mensual OR anticipado 
    public static Expression getComplemento2Expression() {
        Expression mensual = new TerminalExpression("mensual");
        Expression anticipado = new TerminalExpression("anticipado");
        return new OrExpression(mensual, anticipado);
    }

    // ── NOT: no debe contener palabras prohibidas 
    public static Expression getNoProhibidaExpression() {
        Expression subarrendar = new TerminalExpression("subarrendar");
        return new NotExpression(subarrendar);
    }

    // ── ÁRBOL COMPLETO: toda la cláusula 
    public static Expression getClausulaValidaExpression() {
        Expression sujeto = getSujetoExpression();
        Expression accion = getAccionExpression();
        Expression complemento1 = getComplemento1Expression();
        Expression complemento2 = getComplemento2Expression();
        Expression noProhibida = getNoProhibidaExpression();

        Expression sujetoYAccion = new AndExpression(sujeto, accion);
        Expression complementos = new AndExpression(complemento1, complemento2);
        Expression estructuraBase = new AndExpression(sujetoYAccion, complementos);

        return new AndExpression(estructuraBase, noProhibida);
    }

    public static void main(String[] args) {
        Expression clausulaValida = getClausulaValidaExpression();

        System.out.println("=== VALIDACIÓN DE CLÁUSULAS DE PAGO ===\n");

        // Válida: tiene todos los elementos
        String c1 = "El arrendatario pagará la renta mensual puntualmente.";
        System.out.println("Cláusula 1: " + c1);
        System.out.println("¿Válida? → " + clausulaValida.interpret(c1));

        System.out.println();

        //Válida: usa sinónimos distintos
        String c2 = "El inquilino abonará el canon anticipado sin demora.";
        System.out.println("Cláusula 2: " + c2);
        System.out.println("¿Válida? → " + clausulaValida.interpret(c2));

        System.out.println();

        // Inválida: contiene palabra prohibida
        String c3 = "El inquilino podrá subarrendar el inmueble mensualmente.";
        System.out.println("Cláusula 3: " + c3);
        System.out.println("¿Válida? → " + clausulaValida.interpret(c3));

        System.out.println();

        //Inválida: falta la acción (no dice pagará ni abonará)
        String c4 = "El arrendatario recibirá la renta mensual.";
        System.out.println("Cláusula 4: " + c4);
        System.out.println("¿Válida? → " + clausulaValida.interpret(c4));
    }
}
