package utez.edu.mx.examenRecu.services.tiro;

import org.springframework.stereotype.Service;
import utez.edu.mx.examenRecu.models.tiro.TiroRepository;

@Service
public class TiroServices {

    private TiroRepository tiroRepository;

    public TiroServices(TiroRepository tiroRepository){
        this.tiroRepository = tiroRepository;
    }


}