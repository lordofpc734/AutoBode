package AutoBode;
import xyz.froud.jvisa.JVisaException;
import xyz.froud.jvisa.JVisaInstrument;
import xyz.froud.jvisa.JVisaResourceManager;

public class Oscilloscope extends VisaDevice {
    private JVisaInstrument oscilloscope;

    public Oscilloscope(JVisaResourceManager rm, String deviceAddr) throws JVisaException {
        super(rm, deviceAddr);
        oscilloscope = visaDevice;
    }

    public double getVpp(int channel) throws JVisaException {
        double toReturn = Double.parseDouble(oscilloscope.queryString(":MEAS:VPP? " + channel));
        if (toReturn == 9.9e37)
            return -1;
        return toReturn;
    }

    public void setTBaseScale(double scale) throws JVisaException {
        oscilloscope.write(":TIM:MAIN:SCAL " + scale);
    }




}
