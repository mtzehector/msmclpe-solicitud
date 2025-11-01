package mx.gob.imss.dpes.solicitudBack.assembler;

import mx.gob.imss.dpes.common.assembler.BaseAssembler;
import mx.gob.imss.dpes.interfaces.entidadfinanciera.model.ReporteEFPorCuentaContable;
import mx.gob.imss.dpes.solicitudBack.model.ReportePorCuentaContable;

import javax.ws.rs.ext.Provider;

@Provider
public class ReportePorCuentaContableAssembler extends BaseAssembler<ReportePorCuentaContable, ReporteEFPorCuentaContable> {

    @Override
    public ReporteEFPorCuentaContable assemble(ReportePorCuentaContable source) {

        if (source == null)
            return null;

        ReporteEFPorCuentaContable reporte = new ReporteEFPorCuentaContable();
        reporte.setCveEntidadFinanciera(source.getID() == null? 0 : source.getID().longValue());
        reporte.setNumeroProveedor(source.getNUMEROPROVEEDOR() == null? 0 : source.getNUMEROPROVEEDOR().intValue());
        reporte.setRazonSocial(source.getRAZONSOCIAL() == null? "" : source.getRAZONSOCIAL());
        reporte.setNombreComercial(source.getNOMBRECOMERCIAL() == null? "" : source.getNOMBRECOMERCIAL());
        reporte.setRetencionNacional(source.getRETENCION_NACIONAL() == null? 0.0 : source.getRETENCION_NACIONAL().doubleValue());
        reporte.setCostoAdministrativo(source.getCOSTO_ADMINISTRATIVO() == null? 0.0 : source.getCOSTO_ADMINISTRATIVO().doubleValue());
        reporte.setIvaCostoAdministrativo(source.getIVA_COSTO_ADMINISTRATIVO() == null? 0.0 : source.getIVA_COSTO_ADMINISTRATIVO().doubleValue());
        reporte.setPermisoItinerante(source.getPERMISO_ITINERANTE() == null? 0.0 : source.getPERMISO_ITINERANTE().doubleValue());
        reporte.setIvaPermisoItinerante(source.getIVA_PERMISO_ITINERANTE() == null? 0.0 :source.getIVA_PERMISO_ITINERANTE().doubleValue());
        reporte.setImporteFallecidos(source.getIMPORTE_FALLECIDOS() == null? 0.0 : source.getIMPORTE_FALLECIDOS().doubleValue());
        reporte.setNetoPagar(source.getNETO_PAGAR() == null? 0.0 : source.getNETO_PAGAR().doubleValue());
        return reporte;
    }

}
