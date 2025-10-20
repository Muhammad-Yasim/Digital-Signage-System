public class MediaItem {

    String mediaId;
    String title,filePath;
    int duration;   //in seconds

    public MediaItem(String mediaId, String title, String filePath, int duration) {
        this.mediaId = mediaId;
        this.title = title;
        this.filePath = filePath;
        this.duration = duration;
    }

    void play() throws InterruptedException {
        System.out.println("Playing simulation for...."+duration+" seconds");
        Thread.sleep(duration*1000);
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
