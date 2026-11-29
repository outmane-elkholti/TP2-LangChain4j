package ma.emsi.elkholti;

import ma.emsi.elkholti.outil.meteo.MeteoTool;

public class TestMeteo {

    public static void main(String[] args) {

        MeteoTool meteoTool = new MeteoTool();

        boolean pluiePrevue = meteoTool.isPluiePrevue(
                34.02,
                -6.84,
                0,
                3
        );

        System.out.println("Pluie prévue à Rabat : " + pluiePrevue);
    }
}