import com.jsyn.JSyn;
import com.jsyn.Synthesizer;
import com.jsyn.unitgen.SineOscillator;
import com.jsyn.unitgen.LineOut;

import java.util.ArrayList;


public class Main
{
    public static void main(String[] args)throws InterruptedException
    {
        Synthesizer synth = JSyn.createSynthesizer();
        ArrayList<SineOscillator> sineOscillators = new ArrayList<>();
        for (int i = 0; i < 3; i++)
        {
            sineOscillators.add(new SineOscillator());
        }
        LineOut lineOut = new LineOut();
        synth.add(lineOut);
        for (SineOscillator sine : sineOscillators)
        {
            synth.add(sine);
            sine.output.connect(0, lineOut.input, 0);
            sine.output.connect(0, lineOut.input, 1);
        }

        synth.start();
        lineOut.start();

        ArrayList<Tone> Gm = new ArrayList<>();
        Tone G = new Tone(196, 0.5, 10000, "G3");
        Gm.add(G);
        Tone Bb = new Tone(233.08, 0.5, 10000, "Bb3");
        Gm.add(Bb);
        Tone D = new Tone(293.66, 0.5, 10000, "D4");
        Gm.add(D);
        for(int i = 0; i < 3; i++)
        {
            sineOscillators.get(i).frequency.set(Gm.get(i).getPitch()); // A4
            sineOscillators.get(i).amplitude.set(Gm.get(i).getAmplitude());
        }

        Thread.sleep(10000);






        synth.stop();
    }
}