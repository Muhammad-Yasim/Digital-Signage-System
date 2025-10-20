public class SlideShow {

    MediaItem currentMedia;
    MediaNode last,md;
    int size=0;

    public SlideShow() {
        this.currentMedia = null;
        this.last = null;
        this.md = last;
    }

    public void addMedia(MediaItem item){    //adding on the last
        MediaNode node=new MediaNode(item);

        if(last==null){
            last=node;
            last.next=last;
        }

        else{
            node.next = last.next;
            last.next = node;
            last = node;
        }
        size++;
    }

    void removeMedia(String mediaId){
        if(last==null)
            System.out.println("List is empty");
        //else if(last.next==last)
        else{
            MediaNode temp=last;

            do{
                if(temp.next.getMi().getMediaId()==mediaId){
                    if(temp.next==last)
                        last=temp;
                    temp.next=temp.next.next;
                    size--;
                    return;
                }
                else
                    temp=temp.next;
            } while(temp!=last);
            System.out.println("Media Not Found");

        }
    }

    void playNext(MediaNode current) throws InterruptedException {
        MediaItem mi=current.mi;
        mi.play();

        //return mi;
    }

    void startShow() throws InterruptedException {
        MediaNode current=last;
        for(int i=1;i>0;i++) {
            current=current.next;
            this.playNext(current);
            if(i==12)
                break;
        }
    }

    void jumpToMedia(String mediaId){
        if(last==null)
            System.out.println("List is empty");
        else{
            MediaNode temp=last;

            do{
                if(temp.next.getMi().getMediaId()==mediaId){
                    currentMedia= temp.next.getMi();
                    return;
                }
                else
                    temp=temp.next;
            } while(temp!=last);
            System.out.println("Media Not Found");

        }
    }

    void getPlaylistOrder(){
        MediaNode current=last.next;
        if(last==null)
            System.out.println("Empty list");
        else {
            for (int i = 0; i < size; i++) {
                System.out.println("Slide#" + (i + 1) + " | " + current.mi.getTitle());
                current=current.next;
            }
        }
    }
}
