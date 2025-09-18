package AutoBode;
import org.knowm.xchart.QuickChart;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;
import xyz.froud.jvisa.JVisaResourceManager;

import java.sql.PseudoColumnUsage;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;

import static java.lang.Math.log;

public class AutoBode{
    public static void main(String[] args) throws Exception {

        FunctionGenerator fg = new FunctionGenerator(new JVisaResourceManager(),"USB0::0x6656::0x0834::784465867::INSTR");
        Oscilloscope scope = new Oscilloscope(new JVisaResourceManager(), "TCPIP0::192.168.2.207::inst0::INSTR");
        ArrayList yData = new ArrayList<>();
        ArrayList xData = new ArrayList<>();

        fg.setAmplitudeUnit("VPP",1);
        fg.setAmplitude(500e-3,1);
        fg.turnOn(1);
        double[] freqMultiplierArr = {0.1,0.2,0.3,0.4,0.5,0.6,0.7,0.8,0.9,1,2,3,4,5,6,7,8,9,10,20,30,40,50,60,70,80,90,100};
        double coeff = 100;
        double freqLimit = 10000;
        outside:
        for (int i = 1; i <= 100; i *= 10){
            for (int j = 1; j < 10; j += 1){
                double freq = j * i * coeff;
                if (freq > freqLimit)
                    break outside;
                xData.add(freq);
                double period = (double) 1 / freq;
                fg.setFrequency(freq, 1);
                scope.setTBaseScale(period / 4);
                Thread.sleep(1000);
                yData.add(20 * Math.log10(scope.getVpp(1) / 0.5));
            }
        }
        /*for (int j=0 ; j <= freqMultiplierArr.length - 9 ; j++) {
            double freq = freqMultiplierArr[j] * 100;
            xData.add(freq);
            double period = (double) 1 / freq;
            fg.setFrequency(freq, 1);
            scope.setTBaseScale(period / 4);
            Thread.sleep(1000);
            yData.add(20 * Math.log10(scope.getVpp(1) / 0.5));
        }*/

        XYChart chart = QuickChart.getChart("Frequency Response", "Frequency (Hz)", "Av (dB)", "H(F)", xData, yData);
        new SwingWrapper(chart).displayChart();

    }

}

