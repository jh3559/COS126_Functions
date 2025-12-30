public class AudioCollage {

    // This method amplifies the samples by a factor of alpha, but does not take
    // into account of the requirement that the sample value must be between -1.0
    // and 1.0.
    public static double[] amplify(double[] a, double alpha) {
        double[] b = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i] * alpha;
        }
        return (b);
    }

    // This method reserves the order of samples.
    public static double[] reverse(double[] a) {
        double[] b = new double[a.length];
        for (int i = 0; i < (a.length / 2) + 1; i++) {
            b[i] = a[a.length - 1 - i];
            b[b.length - 1 - i] = a[i];
        }
        return (b);
    }

    // This method appends a second set of samples to the first set.
    public static double[] merge(double[] a, double[] b) {
        int newlength = a.length + b.length;
        double[] c = new double[newlength];
        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }
        for (int j = 0; j < b.length; j++) {
            c[a.length + j] = b[j];
        }
        return (c);
    }

    // This method adds two samples of the same index up, and treat empty samples
    // as 0.0 if there is any.
    public static double[] mix(double[] a, double[] b) {
        double[] c = new double[Math.max(a.length, b.length)];
        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }
        for (int j = 0; j < b.length; j++) {
            c[j] += b[j];
        }
        return (c);
    }

    // This program changes the speed by a factor of alpha.
    public static double[] changeSpeed(double[] a, double alpha) {
        double[] b = new double[(int) (a.length / alpha)];
        for (int i = 0; i < b.length; i++) {
            b[i] = a[(int) (i * alpha)];
        }
        return (b);
    }

    // This private method normalizes all samples so that the maximum absolute
    // value of a sample is less than or equal to 1.0.
    private static double[] normalize(double[] a) {
        double max = 0.0;
        for (int i = 0; i < a.length; i++) {
            if (Math.abs(a[i]) > max) {
                max = Math.abs(a[i]);
            }
        }
        if (max > 1.0) {
            double[] b = new double[a.length];
            for (int j = 0; j < a.length; j++) {
                b[j] = a[j] / max;
            }
            return (b);
        }
        else return (a);
    }

    // The main program generates music.
    public static void main(String[] args) {
        double[] beatbox = StdAudio.read("beatbox.wav");
        double[] buzzer = StdAudio.read("buzzer.wav");
        double[] cow = StdAudio.read("cow.wav");
        double[] afrobeat = StdAudio.read("afrobeat.wav");
        double[] helicopter = StdAudio.read("helicopter.wav");
        beatbox = reverse(beatbox);
        buzzer = merge(buzzer, buzzer);
        double[] helicowpter = mix(cow, helicopter);
        afrobeat = amplify(changeSpeed(afrobeat, 1.5), 3);
        double[] trapbuzz = mix(merge(beatbox, beatbox), amplify(buzzer, 0.2));
        double[] audiocollage = normalize(merge(merge(trapbuzz, afrobeat),
                                                helicowpter));
        StdAudio.play(audiocollage);
    }
}
