import com.jsyn.JSyn;
import com.jsyn.Synthesizer;
import com.jsyn.unitgen.SineOscillator;
import com.jsyn.unitgen.LineOut;

public class Tone
{
    private double pitch;
    private double amplitude;
    private int duration;
    private String name;


    public Tone(double pitch, double amplitude, int duration, String name)
    {
        this.pitch = pitch;
        this.amplitude = amplitude;
        this.duration = duration;
        this.name = name;
    }
    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public double getPitch()
    {
        return pitch;
    }

    public void setPitch(double pitch)
    {
        this.pitch = pitch;
    }

    public double getAmplitude()
    {
        return amplitude;
    }

    public void setAmplitude(double amplitude)
    {
        this.amplitude = amplitude;
    }

    public int getDuration()
    {
        return duration;
    }

    public void setDuration(int duration)
    {
        this.duration = duration;
    }
}
