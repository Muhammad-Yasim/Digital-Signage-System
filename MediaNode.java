public class MediaNode {

    MediaItem mi;
    MediaNode next;

    public MediaNode(MediaItem mi) {
        this.mi = mi;
        this.next = null;
    }

    public MediaItem getMi() {
        return mi;
    }

    public void setMi(MediaItem mi) {
        this.mi = mi;
    }

    public MediaNode getNext() {
        return next;
    }

    public void setNext(MediaNode next) {
        this.next = next;
    }
}
