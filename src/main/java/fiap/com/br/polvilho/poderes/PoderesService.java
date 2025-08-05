package fiap.com.br.polvilho.poderes;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PoderesService {

    private final PoderesRepository poderesRepository;

    public PoderesService(PoderesRepository poderesRepository) {
        this.poderesRepository = poderesRepository;
    }

    public List<PoderesModel> getAllPoderes(){
        return poderesRepository.findAll();
    }

}
