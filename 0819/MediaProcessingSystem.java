abstract class MediaFile {
    private final String fileName;
    protected MediaFile(String fileName) { this.fileName = fileName; }
    public String getFileName() { return fileName; }
    public abstract void process();
}
class ImageFile extends MediaFile implements MediaProcessingSystem.Compressible {
    ImageFile(String fileName) { super(fileName); }
    @Override public void process() { System.out.println(getFileName() + "：調整圖片尺寸"); }
    @Override public void compress() { System.out.println(getFileName() + "：壓縮圖片"); }
}
class AudioFile extends MediaFile implements MediaProcessingSystem.Playable, MediaProcessingSystem.Compressible {
    AudioFile(String fileName) { super(fileName); }
    @Override public void process() { System.out.println(getFileName() + "：正規化音量"); }
    @Override public void play() { System.out.println(getFileName() + "：播放音訊"); }
    @Override public void compress() { System.out.println(getFileName() + "：壓縮音訊"); }
}
class VideoFile extends MediaFile implements MediaProcessingSystem.Playable, MediaProcessingSystem.Compressible {
    VideoFile(String fileName) { super(fileName); }
    @Override public void process() { System.out.println(getFileName() + "：轉碼影片"); }
    @Override public void play() { System.out.println(getFileName() + "：播放影片"); }
    @Override public void compress() { System.out.println(getFileName() + "：壓縮影片"); }
}
public class MediaProcessingSystem {
    interface Playable { void play(); }
    interface Compressible { void compress(); }

    public static void main(String[] args) {
        MediaFile[] files = { new ImageFile("photo.png"), new AudioFile("song.mp3"), new VideoFile("movie.mp4") };
        for (MediaFile file : files) {
            file.process();
            if (file instanceof Playable playable) playable.play();
            if (file instanceof Compressible compressible) compressible.compress();
        }
    }
}
