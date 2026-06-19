package prj.partner;

import decorator.ClimaDecorator;
import decorator.GPSDecorator;
import decorator.IADecorator;
import decorator.SensorBasico;
import factory.Maquina;
import models.Fazenda;
import models.Sensor;
import models.Trator;
import template.Algodao;
import template.Milho;
import template.Soja;

public class PrjPartner {

    public static void main(String[] args) {

        System.out.println("=== FAZENDA INTELIGENTE ===");
        Fazenda fazenda = Fazenda.getInstancia();

        System.out.println("\n=== FACTORY + ADAPTER ===");
        Trator t1 = Maquina.criar("JOHN_DEERE");
        t1.ligar();
        Trator t2 = Maquina.criar("NEW_HOLLAND");
        t2.ligar();
        Trator t3 = Maquina.criar("CASE");
        t3.ligar();

        System.out.println("\n=== DECORATOR - Sensores ===");
        t1.adicionarSensor(new IADecorator(new GPSDecorator(new SensorBasico())));
        t1.adicionarSensor(new GPSDecorator(new SensorBasico()));
        t2.adicionarSensor(new ClimaDecorator(new SensorBasico()));
        t3.adicionarSensor(new IADecorator(new SensorBasico()));

        fazenda.adicionarTrator(t1);
        fazenda.adicionarTrator(t2);
        fazenda.adicionarTrator(t3);

        System.out.println("\n=== TEMPLATE METHOD - Colheita ===");
        t1.colher(new Soja());
        t2.colher(new Milho());
        t3.colher(new Algodao());

        System.out.println("\n=== ITERATOR - Sensores do " + t1.getNome() + " ===");
        Sensor it = t1.getSensorIterator();
        int i = 1;
        while (it.hasNext()) {
            System.out.println("Sensor " + i++ + ": " + it.next().getDescricao());
        }
    }
}
