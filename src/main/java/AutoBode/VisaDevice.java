package AutoBode;
import xyz.froud.jvisa.JVisaException;
import xyz.froud.jvisa.JVisaInstrument;
import xyz.froud.jvisa.JVisaResourceManager;

public abstract class VisaDevice {
    protected JVisaResourceManager resourceManager;
    protected String deviceAddress;
    protected JVisaInstrument visaDevice;

    public VisaDevice(JVisaResourceManager rm, String deviceAddr) throws JVisaException {
        resourceManager = rm;
        deviceAddress = deviceAddr;
        visaDevice = resourceManager.openInstrument(deviceAddress);
    }
}
