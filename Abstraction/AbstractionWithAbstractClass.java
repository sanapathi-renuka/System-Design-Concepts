package Abstraction;
// Media Player
abstract class MediaPlayer {
    protected String playerName;

    public MediaPlayer(String playerName) {
        this.playerName = playerName;
    }

    public abstract void play();

    public abstract void pause();

    public abstract void stop();

    public void displayStatus() {
        System.out.println(playerName + " is active");
    }

    public void logAction(String action) {
        System.out.println("Action: " + action);
    }
}

class AudioPlayer extends MediaPlayer {
    public AudioPlayer() {
        super("Audio Player");
    }

    @Override
    public void play() {
        System.out.println("Playing audio");
    }

    @Override
    public void pause() {
        System.out.println("Pausing audio");
    }

    @Override
    public void stop() {
        System.out.println("Stopping audio");
    }
}

class VideoPlayer extends MediaPlayer {

    public VideoPlayer() {
        super("Video Player");
    }
    @Override
    public void play() {
        System.out.println("Playing video");
    }

    @Override
    public void pause() {
        System.out.println("Pausing video");
    }

    @Override
    public void stop() {
        System.out.println("Stopping video");
    }
}

class PlayerController {

    private MediaPlayer player;

    PlayerController(MediaPlayer player) {
        this.player = player;
    }

    public void start() {
        player.play();
        player.displayStatus();
        player.logAction("PLAY");
    }
}


public class AbstractionWithAbstractClass {

    public static void main(String[] args) {
        MediaPlayer audioPlayer = new AudioPlayer();

        PlayerController controller = new PlayerController(audioPlayer);

        controller.start();

        System.out.println("----------------------------------------------------------------------");

        MediaPlayer videoPlayer = new VideoPlayer();

        PlayerController controller2 = new PlayerController(videoPlayer);

        controller2.start();
    }
}

/* OUTPUT:
Playing audio
Audio Player is active
Action: PLAY
----------------------------------------------------------------------
Playing video
Video Player is active
Action: PLAY
 */ 