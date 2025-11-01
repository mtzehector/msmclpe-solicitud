/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.interfaces.serviciosdigitales.model.Persona;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoRecuperacion;
import mx.gob.imss.dpes.solicitudBack.repository.McltPrestamoRecuperacionRepository;
import mx.gob.imss.dpes.solicitudBack.repository.PrecuperacionByEFSpecification;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author juanf.barragan
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class PrestamoRecuperacionService extends BaseCRUDService<McltPrestamoRecuperacion, McltPrestamoRecuperacion, Long, Long>{

    @Autowired
    private McltPrestamoRecuperacionRepository repository;
    
    @Override
    public JpaSpecificationExecutor<McltPrestamoRecuperacion> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamoRecuperacion, Long> getJpaRepository() {
        return repository;
    }
    

    public List<List<Long>> pendienteMonto(Long numEF){
        
        Date iniComp = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        try{
            iniComp = sdf.parse("18/05/2022 00:00:00"); //inicio compras de cartera por pensionado
        }catch(Exception e){
            log.log(Level.INFO, ">>> pendienteMonto catch  ");
        }
                
        List<McltPrestamoRecuperacion> list = repository.findAll(new PrecuperacionByEFSpecification(numEF, iniComp));
        int tam = list.size();
        int cont =0;
        List<List<Long>> solis = new ArrayList();
        List<Long> solicitudes = new ArrayList();
        for(McltPrestamoRecuperacion mpr :list){
            solicitudes.add(mpr.getSolicitud());
            cont++;
            if(cont == 998){
                solis.add(solicitudes);
                solicitudes = new ArrayList();
                cont =0;
            }      
        }
        if(solicitudes.size() > 0){
            solis.add(solicitudes);
        }
        
        /*if (tam >=1000){
            list = list.subList(0,998);
        }
                
        
        for(McltPrestamoRecuperacion mpr : list){
            solicitudes.add(mpr.getSolicitud());
        }*/
        return solis;
    }
    
    public List<Long> actualizaRecuperacion (Long soli, Persona persona, String nss){
        List<Long> regreso = new ArrayList();
        
        List<McltPrestamoRecuperacion> lista = repository.findBySolicitud(soli);
        
        for(McltPrestamoRecuperacion pre : lista){
            if(pre.getMontoActualizado() == 0){
                if(pre.getReferencia() == null || pre.getReferencia().isEmpty() ){
                    pre.setReferencia(nss+"-"+persona.getNombre()+"-"+persona.getPrimerApellido()+"-"+persona.getSegundoApellido());
                    repository.save(pre);
                    regreso.add(pre.getId());
                }
            }
        }
        
        return regreso;
    }

    
    
    
}
