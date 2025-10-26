package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

/**
 * OUTs del SP pcseSPIngresarMateriaAsegurada.
 * Usado internamente entre Repository y Service.
 */
public class IngresarMateriaAseguradaSpOutDto {
    private String vcEstado;
    private String vcEstadoCreacion;

    public IngresarMateriaAseguradaSpOutDto() {}

    public IngresarMateriaAseguradaSpOutDto(String vcEstado, String vcEstadoCreacion) {
        this.vcEstado = vcEstado;
        this.vcEstadoCreacion = vcEstadoCreacion;
    }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }
    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
