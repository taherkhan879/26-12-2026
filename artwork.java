import java.util.Scanner;
interface Exhibitable {
    // HINT: Declare a method that will display artwork details
    void exhibit();
}

class ArtistProfile {
    // HINT: Create a variable to store artist name
String artistName;
    // HINT: Create a constructor to initialize artist name
    public ArtistProfile(String artistName){
        this.artistName=artistName;
    }
}

class ArtworkRecord extends ArtistProfile {
    // HINT: Create variables to store art form and medium
String artForm;
String medium;
    // HINT: Create constructor with all required inputs
    public ArtworkRecord(String artistName,String artForm,String medium){
        super(artistName);
        this.artForm=artForm;
        this.medium=medium;
    }

}

class ArtGalleryExhibit extends ArtworkRecord implements Exhibitable {

    // HINT: Create a variable to store tier (Premium / Standard)
String tire;
    // HINT: Create constructor with all required inputs
    public ArtGalleryExhibit(String artistName,String artForm,String medium,String tire){
         super(artistName,artForm,medium);
         this.tire=tire;
    }
   
public void exhibit(){
    System.out.println("Artist: "+artistName);
    System.out.println("Art Form: "+artForm);
    System.out.println("Medium: "+medium);
    if(tire.equals("Premium")){
    System.out.println("Tier: This is a Premium artwork. Certificate of authenticity will be issued.");
    }else{
         System.out.println("Tier: This is a Standard artwork. No certificate issued.");

    }
}
    // HINT: Implement exhibit() method
 

}
class main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String artistName=sc.nextLine();String artForm=sc.nextLine();String medium=sc.nextLine();
        String tire=sc.nextLine();
        ArtGalleryExhibit a=new ArtGalleryExhibit(artistName,artForm,medium,tire);
        a.exhibit();
        sc.close();
    }
}
