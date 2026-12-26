import java.util.Scanner;
interface Processable {

    // Hint: Create a method that will define how a product is processed
    void process();
}


// Base class
class SupplierInfo {
String supplierName;
public SupplierInfo(String supplierName){
    this.supplierName=supplierName;
}
    // Hint: Create a variable to store supplier name
 public void display(){
    System.out.println("Supplier: "+supplierName);
}
    // Hint: Create a constructor to initialize supplier name

    // Hint: Create a method to display supplier name
}


class FoodProcessor extends SupplierInfo implements Processable {
String productName;
int weightGrams;
String processingType;
    /** Hint: Create variables for:
       product name
       weight in grams
       processing type (e.g., Ground / Whole)
    
     */

    /** Hint: Create a constructor to initialize all variables
     Use super() to initialize supplierName*/
public FoodProcessor(String supplierName,String productName,int weightGrams,String processingType){
    super(supplierName);
    this.productName=productName;
    this.weightGrams=weightGrams;
    this.processingType=processingType;
}
    /** Hint: Override process() method
     Steps:
     1. Call method to display supplier name
     2. Print product name
     3. Print weight
     4. Apply condition:
        If processingType is "Ground"
           → print: Ground product is ready for packaging
        Else if "Whole"
           → print: Whole product is ready for packaging
    
     */
     @Override
   public void  process(){
       System.out.println("Supplier: "+supplierName);
       System.out.println("Product: "+productName);
        System.out.println("Weight: "+weightGrams+" grams");
        if(productName.equals("Tea Leaves")){
         System.out.println("Processing: "+processingType+" "+productName.toLowerCase()+" are ready for packaging.");
        } else if(productName.equals("Spice Mix")){
         System.out.println("Processing: Whole spice mix are ready for packaging.");
        } else if(productName.equals("Cashews")){
         System.out.println("Processing: "+processingType+" "+productName.toLowerCase()+" are ready for packaging.");
        }else{
              System.out.println("Processing: "+processingType+" "+productName.toLowerCase()+" is ready for packaging.");
        }
   }

}
class main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
            String supplierName=sc.nextLine();
        String productName=sc.nextLine();
       
        int weightGrams=sc.nextInt();
            sc.nextLine();
                String processingType=sc.nextLine();
    
     FoodProcessor f=new FoodProcessor(supplierName,productName,weightGrams,processingType);

        f.process();
    }
}
