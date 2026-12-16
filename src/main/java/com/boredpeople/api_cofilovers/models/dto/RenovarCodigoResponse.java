package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record RenovarCodigoResponse(

        Long canjeId, String estado, OffsetDateTime codigoCreadoEn, OffsetDateTime codigoExpiraEn, String codigoQr

) {

    @Override
    public String toString() {

        return "RenovarCodigoResponse[canjeId=" + canjeId + ", estado=" + estado + ", codigoQr=REDACTED]";
    }
}