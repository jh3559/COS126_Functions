public class AudioPlayer {
    public static void main(String[] args) {
        double[] a = StdAudio.read("cow.wav");
        StdAudio.play(a);
    }
}
