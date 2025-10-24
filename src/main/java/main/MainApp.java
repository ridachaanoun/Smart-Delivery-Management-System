package main;

import entities.Colis;
import entities.DeliveryStatus;
import entities.Livreur;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import services.ColisService;
import services.LivreurService;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("config/applicationContext.xml");

        LivreurService livreurService = context.getBean(LivreurService.class);

//        Livreur l = livreurService.findById("71706a44-43c4-4a85-96a1-56d9c924a96a");
//        Livreur l = new Livreur();
//        l.setNom("rida");
//        l.setPrenom("chaanoun mvc");
//        l.setVehicule("truck");
//        l.setTelephone("0666666666");
//        l.setStatus(DeliveryStatus.DELIVERED);
////
//        livreurService.save(l);
//        livreurService.updateStatus("71706a44-43c4-4a85-96a1-56d9c924a96a",DeliveryStatus.IN_TRANSIT);

//            Livreur livreurU = livreurService.findById("");
//            livreurU.setNom("chaanoun_rida");
//            livreurService.save(livreurU);

//        livreurService.findAll().forEach(livreur ->
//                System.out.println(livreur.getNom() + " " + livreur.getPrenom()));
////
        ColisService colisService = context.getBean(ColisService.class);

        Colis colis = colisService.findById("ee741ba0-7847-4f82-8b31-f6b1b9660713");
//        colis.setDestinataire("Rida Chaanoun hbj");
//        colis.setAdresse("Casablanca, Morocco");
//        colis.setPoids(2.5);
//        colis.setStatut("En préparation");
        colis.setLivreur(livreurService.findById("1db41a94-7a18-41ee-9320-55dad9932730")); // existing Livreur
////
        colisService.save(colis);
////
//        colisService.findByLivreurId(1L).forEach(c ->
//                System.out.println(c.getDestinataire() + " - " + c.getStatut()));

    System.out.println(livreurService.getDeliveriesByCourierId("ee741ba0-7847-4f82-8b31-f6b1b9660713").getTelephone());


    }


}
