package Test;

public class Prison {
    public static void main(String[] args) {
        //=================
        //Latihan 1 Bagian 1
        //=================
        Prisoner bubba = new Prisoner();
        bubba.name  = "Daffa";
        bubba.age = 24;
        bubba.height = 1.8;
        bubba.sentence = 5; // in years

        Prisoner twitch = new Prisoner();
        twitch.name = "Bambung";
        twitch.age = 25;
        twitch.height = 1.65;
        twitch.sentence = 3; // in years

        System.out.println("Prisoner 1 : " + bubba.name + ", Age : " + bubba.age + ", Height : " + bubba.height + ", Sentence : " + bubba.sentence + "Years" + ",  Alamat memori : " + bubba);
        System.out.println("Prisoner 2: " + twitch.name + ", Age: " + twitch.age + ", Height: " + twitch.height + " m, Sentence: " + twitch.sentence + " years,"+" Alamat memori: "+twitch);
        //=================
        //Latihan 1 Bagian 2
        System.out.println("=================");

        Prisoner bubba2 = new Prisoner();
        bubba2.name  = "Daffa";
        bubba2.age = 24;
        bubba2.height = 1.8;
        bubba2.sentence = 5; // in years
        
        Prisoner twitch2 = new Prisoner();
        twitch2.name = "Bambung";
        twitch2.age = 25;
        twitch2.height = 1.65;
        twitch2.sentence = 3; // in years

        System.out.println("bubba2 = twitch?" +(bubba2 ==  twitch2));//false

        //mengubah prefensi
        bubba2 = twitch2; // sekarang bubba2 mengarah ke objek yang sama dengan twitch2
        System.out.println("bubba2 == twitch2?"+ (bubba2  == twitch2) ); //true
        System.out.println("bubba2.name: "+bubba2.name); //Daffa

        System.out.println();

        //cameraPrisoner

        CameraPrisoner remote1 = new CameraPrisoner();
        CameraPrisoner remote2 = new CameraPrisoner();

        remote1.play();
        remote2.play();
    
        CameraPrisoner remote3 = new CameraPrisoner();
        CameraPrisoner remote4 = new CameraPrisoner();

        remote3.play();
        remote4.stop();

        CameraPrisoner remote5 = remote4;
        CameraPrisoner remote6 = remote5;

        remote5.play();
        remote6.menu();

        //Tv

        TV tv1 = new TV();
        tv1.on();
        tv1.menu();

        TV tv2 = new TV();
        tv2.on();
        tv2.off();

        System.out.println();

        //Bubba
        bubba.think();



    }
}
