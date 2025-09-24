import com.jsyn.JSyn;
import com.jsyn.Synthesizer;
import com.jsyn.unitgen.SineOscillator;
import com.jsyn.unitgen.LineOut;


public class Main
{
    public static void main(String[] args)throws InterruptedException
    {
        Synthesizer synth = JSyn.createSynthesizer();
        SineOscillator osc = new SineOscillator();
        LineOut lineOut = new LineOut();

        synth.add(osc);
        synth.add(lineOut);


        osc.output.connect(0, lineOut.input, 0);
        osc.output.connect(0, lineOut.input, 1);

        synth.start();
        lineOut.start();

        osc.frequency.set(440.0); // A4
        osc.amplitude.set(0.5);

         Thread.sleep(2000);

        synth.stop();
    }
}