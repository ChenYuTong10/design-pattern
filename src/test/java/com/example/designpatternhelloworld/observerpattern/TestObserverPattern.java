package com.example.designpatternhelloworld.observerpattern;

import com.example.designpatterhelloworld.observerpattern.Meteorologist;
import com.example.designpatterhelloworld.observerpattern.TemperaturePlate;
import com.example.designpatterhelloworld.observerpattern.WeatherApp;
import org.junit.jupiter.api.Test;

public class TestObserverPattern {
    @Test
    public void testObserverPattern() {
        WeatherApp weatherApp = new WeatherApp();
        TemperaturePlate temperaturePlate = new TemperaturePlate();

        Meteorologist wendy = new Meteorologist();
        wendy.attach(weatherApp);
        wendy.attach(temperaturePlate);

        wendy.notifyObservers("Sunny");
        wendy.notifyObservers("Rainy");
        wendy.notifyObservers("Cloudy");
    }
}
