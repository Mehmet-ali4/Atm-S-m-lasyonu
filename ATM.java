import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;



public class ATM {   
     static int sayac =0;
     static Scanner input = new Scanner(System.in);
     static int bakiye = 10000; 
     static boolean dogrumu = false;




     public static void main(String[] args) throws FileNotFoundException {

        
        

        şifrekulanıcı();
    }
    public static void şifrekulanıcı()throws FileNotFoundException{
        while(sayac<3){
        File file = new File("sifre.txt");

        Scanner ask = new Scanner(file);
        
        System.out.printf("Şifrenizi girinizi: ");
        int sifre = input.nextInt();
        boolean dogrumu = false;
        
        while(ask.hasNextInt()){
            int kontrol =ask.nextInt();
            if(sifre==kontrol){
                dogrumu=true;
                
                break;
            }
        }
        if(dogrumu){
            System.out.println("***Şifre doğru***");
            işlemseçim();
        }else{
            System.out.println("Yanlış şifre Kalan hakkınız: "+(2-sayac)); 
            sayac++;
        }
        
       
        if(sayac==3){son();}
        ask.close();
       }
  input.close();
  
    }
    public static void işlemseçim()throws FileNotFoundException{

        
        System.out.println("---------------------------------------------");
        System.out.println("1) Bakiye sorgulama: ");
        System.out.println("2) Para yatırma");
        System.out.println("3) Para çekme");
        System.out.println("4) Para transferi");
        System.out.println("5) Çıkış");
        System.out.printf("Lütfen yapacağınız işelmi seçin(sayı olarak): ");
        int işlem =input.nextInt();
        switch(işlem){
            case 1:
            bakiye();
            break;
            case 2:
            parayatırma();
            break;
            case 3:
            paraçekme();
            break;
            case 4:
            paratransferi();
            break;
            case 5:
            son();
            break;

        }
    

        
        
    }
    public static void son()throws FileNotFoundException{
    System.out.println("***************************");
    System.out.println("***işelminz sonlanmıştır***");
}
    public static void başkaişlem()throws FileNotFoundException{
    
    System.out.printf("\nBaşka işlem yapmak istermisiniz: ");
    System.out.println("\n1) Evet");
    System.out.println("2) hayır");
    int soru = input.nextInt();
    if(soru==1){
        işlemseçim();
    }else{
        son();
    }
}
    public static void bakiye()throws FileNotFoundException{
    System.out.println("*************************");
    System.out.println("  BAKİYE: "+bakiye);
    System.out.println("**************************");
    başkaişlem();
}
    public static void parayatırma()throws FileNotFoundException{
    
    System.out.printf("Para yatırmak istediğiniz tutarı giriniz: ");
    int eklenen = input.nextInt();
    if(eklenen<0){
        System.out.println("GİRDİĞİNİZ TUTAR HATALDIR!!");
        başkaişlem();
    }else{
    bakiye = bakiye + eklenen;
    System.out.println("Yeni bakiyeniz: "+bakiye);
    başkaişlem();
    }

}
    public static void paraçekme()throws FileNotFoundException{
    System.out.print("Çekmek istediğiniz tutarı giriniz: ");
    int çekilen = input.nextInt();
    if(çekilen>bakiye){
        System.out.println("YETERSİZ BAKİYE!!!");
        başkaişlem();
    }else if(çekilen<0){
        System.out.println("!!GEÇERSİZ TUTAR GİRDİNİZ!!!");
        başkaişlem();
    }else{
        bakiye = bakiye-çekilen;
        System.out.print("Yeni Bakiyeniz: "+bakiye);
        başkaişlem();
    }
        
    
}
    public static void paratransferi()throws FileNotFoundException{
        File file1 = new  File("Bankano.txt");
        Scanner ask =new Scanner(file1);
        System.out.print("Parayı göndereceğiniz kişinin banka no'sunu yazınız: ");
        int bankano = input.nextInt();
        boolean varmi=false;
        while(ask.hasNextInt()){
            int kontrol = ask.nextInt();
            if(bankano==kontrol){
                varmi=true;
                break;
            }


        }

        
        if(varmi){
                System.out.println("DOĞRU NO ");
                System.out.println("***********************************");
                System.out.print("Gönderilicek para miktarını giriniz: ");
                int Gönderilicek = input.nextInt();
                if(Gönderilicek<=0){
                    System.out.println("Geçersiz Tutar girdiniz!!!");
                }else if(Gönderilicek>bakiye){
                    System.out.println("YETERSİZ BAKİYE:(");
                    başkaişlem();
                }
                else{
                System.out.println("Gönderilen para: "+Gönderilicek);
                bakiye = bakiye-Gönderilicek;
                System.out.println("Güncel Bakiyeniz: "+bakiye);
                başkaişlem();
            }
       }else{
         System.out.println("GEÇERSİZ BANKA NO'SU GİEDİNİZ");
                başkaişlem();
       }
       ask.close();
    }
   
}

