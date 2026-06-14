package com.prjpart;

import com.prjpart.decorator.ClimaDecorator;
import com.prjpart.decorator.GPSDecorator;
import com.prjpart.decorator.IADecorator;
import com.prjpart.decorator.SensorBasico;
import com.prjpart.factory.MaquinaFactory;
import com.prjpart.iterator.SensorIterator;
import com.prjpart.model.Fazenda;
import com.prjpart.model.Trator;
import com.prjpart.template.Milho;
import com.prjpart.template.Soja;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== FAZENDA INTELIGENTE ===");
        Fazenda fazenda = Fazenda.getInstancia();

        System.out.println("\n=== FACTORY + ADAPTER ===");
        Trator t1 = MaquinaFactory.criar("JOHN_DEERE");
        t1.ligar();
        Trator t2 = MaquinaFactory.criar("NEW_HOLLAND");
        t2.ligar();

        System.out.println("\n=== DECORATOR - Sensores ===");
        t1.adicionarSensor(new IADecorator(new GPSDecorator(new SensorBasico())));
        t1.adicionarSensor(new GPSDecorator(new SensorBasico()));
        t2.adicionarSensor(new ClimaDecorator(new SensorBasico()));

        fazenda.adicionarTrator(t1);
        fazenda.adicionarTrator(t2);

        System.out.println("\n=== TEMPLATE METHOD - Colheita ===");
        t1.colher(new Soja());
        t2.colher(new Milho());

        System.out.println("\n=== ITERATOR - Sensores do " + t1.getNome() + " ===");
        SensorIterator it = t1.getSensorIterator();
        int i = 1;
        while (it.hasNext()) {
            System.out.println("Sensor " + i++ + ": " + it.next().getDescricao());
        }
    }
}
