interface AudioPlayable{
    void playAudio(String file);
}
interface VideoPlayable{
    void playVideo(String file);
}
class AudioPlayer implements AudioPlayable{
    @Override
    public void playAudio(String file) {
        System.out.println("playing: " + file);
    }
}
class VideoPlayer implements VideoPlayable{
    @Override
    public void playVideo(String file) {
        System.out.println("playing: " + file);
    }
}
class MediaPlayer {
    private AudioPlayable audio;
    private VideoPlayable video;
    public MediaPlayer(AudioPlayable audio, VideoPlayable video){
        this.audio = audio;
        this.video = video;
    }
    public void playAudio(String file){
        audio.playAudio(file);
    }
    public void playVideo(String file){
        video.playVideo(file);
    }
}
public class Main {
    public static void main(String[] args){
        AudioPlayable myAudioPlayer = new AudioPlayer();
        VideoPlayer myVideoPlayer = new VideoPlayer();
        MediaPlayer mediaCenter = new MediaPlayer(myAudioPlayer, myVideoPlayer);
        mediaCenter.playAudio("tungtungtung");
        mediaCenter.playVideo("sahur");
    }
}
