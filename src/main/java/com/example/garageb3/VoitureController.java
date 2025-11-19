package com.example.garageb3;

import com.example.garageb3.dtos.InVoitureDto;
import com.example.garageb3.dtos.OutVoitureDto;
import com.example.garageb3.entities.VoitureEntity;
import com.example.garageb3.enumerations.CouleurVoiture;
import com.example.garageb3.enumerations.MarqueVoiture;
import com.example.garageb3.repositories.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;

@RestController
@RequestMapping("Voiture")
public class VoitureController {

    @Autowired
    private VoitureRepository repository;

    @GetMapping("test")
    public String test(){
        return "Bonjour";
    }

    @GetMapping("get/{ID}")
    public ResponseEntity get(@PathVariable String ID){
        Integer id = null;
        try {
             id = Integer.valueOf(ID);
        }catch (NumberFormatException nfe){
            return new ResponseEntity("ID incorrect", HttpStatusCode.valueOf(400));
        }

        // on verifie que l'id existe en base
        if (!repository.existsById(id))
            return new ResponseEntity("la voiture n'existe pas", HttpStatusCode.valueOf(204));

        VoitureEntity entity = repository.findById(id).get();

        // on transforme notre entité en dto.
        OutVoitureDto dto = new OutVoitureDto();
        dto.setPlaque(entity.getPlaque());
        dto.setDescription(entity.getMarque() + " " +entity.getColor() + " "
                + entity.getKilometrage() + "km " + entity.getPrix() + "euros" );

        // calculer l'age de la voiture
        Integer age =Period.between(entity.getDate_service(), LocalDate.now()).getYears();
        dto.setAge(age + " ans");
        if (age <= 1)
        {
            age = Period.between(entity.getDate_service(), LocalDate.now()).getMonths();
            dto.setAge(age + " Mois");
        }



       return new ResponseEntity(dto, HttpStatusCode.valueOf(200));
    }

    @PostMapping("add")
    public ResponseEntity ajouter(@RequestBody InVoitureDto dto){

        //on verifie la marque
        try {
            MarqueVoiture.valueOf(dto.getMarque());
        }catch (IllegalArgumentException il){
            return new ResponseEntity("La marque est incorrect", HttpStatusCode.valueOf(400));
        }
        try {
            CouleurVoiture.valueOf(dto.getCouleur());
        }catch (IllegalArgumentException il){
            return new ResponseEntity("La couleur est incorrect", HttpStatusCode.valueOf(400));
        }
       // on construit l'entité
        VoitureEntity entity = new VoitureEntity();
        entity.setMarque(dto.getMarque());
        entity.setColor(dto.getCouleur());
        entity.setPrix(dto.getPrix());
        entity.setKilometrage(dto.getKillometrage());
        entity.setDate_service(dto.getDate_circulation());
        entity.setPlaque(dto.getPlaque());
        repository.saveAndFlush(entity);

        return new ResponseEntity(entity.getID(), HttpStatusCode.valueOf(200));
    }

}
