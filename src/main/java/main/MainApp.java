package main;

import entities.Colis;
import entities.Livreur;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import services.ColisService;
import services.LivreurService;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("config/applicationContext.xml");
//
        LivreurService livreurService = context.getBean(LivreurService.class);

        Livreur l = new Livreur();
        l.setNom("rida");
        l.setPrenom("chaanoun");
        l.setVehicule("truck");
        l.setTelephone("0666666666");

        livreurService.save(l);

//            Livreur livreurU = livreurService.findById(1L);
//            livreurU.setNom("chaanoun_rida");
//            livreurService.save(livreurU);
//
        livreurService.findAll().forEach(livreur ->
                System.out.println(livreur.getNom() + " " + livreur.getPrenom()));

        ColisService colisService = context.getBean(ColisService.class);

        Colis colis = new Colis();
        colis.setDestinataire("Rida Chaanoun hbj");
        colis.setAdresse("Casablanca, Morocco");
        colis.setPoids(2.5);
        colis.setStatut("En préparation");
        colis.setLivreur(livreurService.findById(1L)); // existing Livreur

        colisService.save(colis);

        colisService.findByLivreurId(1L).forEach(c ->
                System.out.println(c.getDestinataire() + " - " + c.getStatut()));


    }


}
