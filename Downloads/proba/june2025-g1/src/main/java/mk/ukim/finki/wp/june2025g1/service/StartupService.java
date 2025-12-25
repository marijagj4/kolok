package mk.ukim.finki.wp.june2025g1.service;

import mk.ukim.finki.wp.june2025g1.model.Industry;
import mk.ukim.finki.wp.june2025g1.model.Startup;
import mk.ukim.finki.wp.june2025g1.model.exceptions.InvalidStartupIdException;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StartupService {

    List<Startup> listAll();

    Startup findById(Long id) throws InvalidStartupIdException;

    Startup create(String name, Double valuation, Integer yearFounded, Industry industry, Long founderId);

    Startup update(Long id, String name, Double valuation, Integer yearFounded, Industry industry, Long founderId)
            throws InvalidStartupIdException;

    Startup delete(Long id) throws InvalidStartupIdException;

    Startup deactivate(Long id) throws InvalidStartupIdException;

    Page<Startup> findPage(String name, Double valuation, Integer yearFounded, Industry industry, Long founderId,
                           int pageNum, int pageSize);
}
