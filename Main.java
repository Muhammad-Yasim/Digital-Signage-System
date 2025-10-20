public class Main {
    public static void main(String[] args) throws InterruptedException {
        SlideShow sh=new SlideShow();
        sh.addMedia(new MediaItem("1","Media-1","file.path",3));
        sh.addMedia(new MediaItem("2","Media-2","file.path",7));
        sh.addMedia(new MediaItem("3","Media-3","file.path",5));
        sh.addMedia(new MediaItem("4","Media-4","file.path",9));
        sh.addMedia(new MediaItem("5","Media-5","file.path",2));

        sh.getPlaylistOrder();
        sh.removeMedia("3");
        System.out.println();
        sh.getPlaylistOrder();
        System.out.println();

        sh.addMedia(new MediaItem("6","Media-6","file.path",5));

        sh.startShow();
        sh.removeMedia("2");
        sh.startShow();

    }
}