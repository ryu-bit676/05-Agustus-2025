import java.util.Scanner;
public class belanjabarangriyu {
    public static void main(String[] args) {
       Scanner input = new Scanner (System.in);
       System.out.println("masukan nama barang :");
       String namabarang = input.nextLine();
       System.out.println("masukkan harga barang");
       int harga = input.nextInt();
       System.out.println("nama barang :" + namabarang);
       System.out.println("harga barang :" + harga);
       input.nextLine();
       
    
       System.out.println("masukan nama barang 2 :");
       String namabarang1 = input.nextLine();
       System.out.println("masukkan harga barang 2");
       int harga1 = input.nextInt();
       System.out.println("nama barang :" + namabarang);
       System.out.println("harga barang :" + harga);
       System.out.println("total barang :"+ namabarang + "dan barang" + namabarang1);
       System.out.println("total harga : " +  (harga + harga1));       
        


    
       

       

       
    
     
       


    

        
    }
    
}
