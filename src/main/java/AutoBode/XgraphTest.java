package AutoBode;

import org.knowm.xchart.QuickChart;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;
import xyz.froud.jvisa.JVisaException;
import xyz.froud.jvisa.JVisaInstrument;
import xyz.froud.jvisa.JVisaResourceManager;

public class XgraphTest {
    public static void main(String[] args) throws Exception {
        double[] testArrayX, testArrayY;
        testArrayX = new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        testArrayY = new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9};

        XYChart chart = QuickChart.getChart("Sample Chart", "X", "Y", "y(x)", testArrayX, testArrayY);
        /*
        //new SwingWrapper(chart).displayChart();


        JVisaResourceManager rm = null;
        try {
            //rm = new JVisaResourceManager();
        }
       catch (Exception e) {}

        JVisaInstrument instrument = null;
        try {
            //instrument = rm.openInstrument("USB0::0x6656::0x0834::784465867::INSTR");
        } catch (JVisaException e) {
        }
        System.out.println(instrument.getManufacturerName());
        instrument.write(":CHAN1:OUTP ON");*/
        FunctionGenerator fg = new FunctionGenerator(new JVisaResourceManager(),"USB0::0x6656::0x0834::784465867::INSTR");
        String s;
        System.out.println(fg.getName());
       /* fg.setFrequency(100,1);
        fg.setAmplitudeUnit("vPp", 1);
        fg.setAmplitude(1.53e-2,1);
        fg.turnOn(1);*/
        Oscilloscope scope = new Oscilloscope(new JVisaResourceManager(),"TCPIP0::192.168.2.207::inst0::INSTR");
        System.out.println(scope.getVpp(1));
        /*for (int i = 1000 ; i <= 100000 ; i = i + 2000){
            s = ":CHAN1:BASE:FREQ "+ i;
            //instrument.write(s);
            //Thread.sleep(1000);
        }*/
    }
}
