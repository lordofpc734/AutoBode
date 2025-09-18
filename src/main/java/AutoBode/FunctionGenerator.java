package AutoBode;
import xyz.froud.jvisa.JVisaException;
import xyz.froud.jvisa.JVisaInstrument;
import xyz.froud.jvisa.JVisaResourceManager;


public class FunctionGenerator extends VisaDevice {

    private JVisaInstrument fg;

    public FunctionGenerator(JVisaResourceManager rm, String deviceAddr) throws JVisaException {
        super(rm, deviceAddr);
        fg = visaDevice;
    }

    public String getName() throws JVisaException {
        return fg.getManufacturerName() + " " +  fg.getModelName();
    }
    /*
        Sets frequency on provided channel in Hz
     */
    public void setFrequency(double freq, int channel) throws JVisaException {
        fg.write(":CHAN" + channel + ":BASE:" + "FREQ " + freq);
        //String query = fg.queryString(":CHAN" + channel + ":BASE:" + "FREQ?");
        //System.out.println(query);
    }

    public void setAmplitudeUnit(String unit, int channel) throws JVisaException {
        unit = unit.toUpperCase();
        if ((unit.equals("VPP")) || (unit.equals("VRMS")))
            fg.write(":CHAN" + channel + ":AMPL:" + "UNIT " + unit);
        else
            throw new JVisaException("Unsupported unit: " + unit);

    }
    // must implement more sanity checking here
    public void setAmplitude(double amplitude, int channel) throws JVisaException {
        if (amplitude <= 0)
            throw new JVisaException("Invalid amplitude: " + amplitude);
        fg.write(":CHAN" + channel + ":BASE:" + "AMPL " + amplitude);
    }

    public void turnOn(int channel) throws JVisaException {
        fg.write(":CHAN" + channel + ":OUTP " + "ON");
    }

    public void turnOff(int channel) throws JVisaException {
        fg.write(":CHAN" + channel + ":OUTP " + "OFF");
    }
}
