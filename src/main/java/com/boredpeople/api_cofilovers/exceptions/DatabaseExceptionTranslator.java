package com.boredpeople.api_cofilovers.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;

import java.sql.SQLException;

@Slf4j
public final class DatabaseExceptionTranslator {

        private DatabaseExceptionTranslator() {
        }

        // ==========================================
        // TRADUCIR EXCEPCIONES DE COMPRAS
        // ==========================================

        public static BusinessException traducirCompra(
                        DataAccessException exception) {

                String sqlState = obtenerSqlState(exception);

                return switch (sqlState) {

                        case "CF001" ->
                                new BusinessException(
                                                HttpStatus.BAD_REQUEST,
                                                "INVALID_PURCHASE",
                                                "Los datos de la compra no son válidos");

                        case "CF002" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "EMPLOYEE_NOT_AUTHORIZED",
                                                "No tienes autorización para registrar compras");

                        case "CF003" ->
                                new BusinessException(
                                                HttpStatus.NOT_FOUND,
                                                "CLIENT_NOT_AVAILABLE",
                                                "El cliente no está disponible");

                        case "CF004" ->
                                new BusinessException(
                                                HttpStatus.CONFLICT,
                                                "DUPLICATE_ORDER",
                                                "El número de orden ya fue registrado");

                        case "CF005" ->
                                new BusinessException(
                                                HttpStatus.UNPROCESSABLE_ENTITY,
                                                "PRODUCT_NOT_AVAILABLE",
                                                "Uno o más productos no están disponibles");

                        case "CF006" ->
                                new BusinessException(
                                                HttpStatus.UNPROCESSABLE_ENTITY,
                                                "PURCHASE_LIMIT_EXCEEDED",
                                                "La compra supera los límites permitidos");

                        case "CF007" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "INVALID_OPERATIONAL_SHIFT",
                                                "El turno operativo no es valido o ya fue finalizado");

                        case "CF020" -> new BusinessException(HttpStatus.NOT_FOUND, "TICKET_NOT_FOUND", "No se encontró el ticket en la sucursal");

                        case "CF021" -> new BusinessException(HttpStatus.CONFLICT, "TICKET_ALREADY_USED", "El ticket ya fue utilizado");

                        case "CF022" -> new BusinessException(HttpStatus.CONFLICT, "TICKET_CANCELLED", "El ticket fue cancelado");

                        case "CF023" -> new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY, "INVALID_TICKET_DETAIL", "El detalle del ticket no es válido");

                        default -> {

                                log.error(
                                                "Error inesperado al registrar compra. SQLSTATE={}",
                                                sqlState);

                                yield new BusinessException(
                                                HttpStatus.INTERNAL_SERVER_ERROR,
                                                "PURCHASE_REGISTRATION_ERROR",
                                                "No fue posible registrar la compra");
                        }
                };
        }

        // ==========================================
        // TRADUCIR EXCEPCIONES DE CANJES
        // ==========================================

        public static BusinessException traducirCanje(
                        DataAccessException exception) {

                String sqlState = obtenerSqlState(exception);

                return switch (sqlState) {

                        case "CF001" ->
                                new BusinessException(
                                                HttpStatus.BAD_REQUEST,
                                                "INVALID_REDEMPTION_REQUEST",
                                                "Los datos de la solicitud no son válidos");

                        case "CF002" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "EMPLOYEE_NOT_AUTHORIZED",
                                                "No tienes autorización para confirmar canjes");

                        case "CF003" ->
                                new BusinessException(
                                                HttpStatus.NOT_FOUND,
                                                "CLIENT_NOT_AVAILABLE",
                                                "El cliente no está disponible");

                        case "CF007" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "CLIENT_NOT_AUTHORIZED",
                                                "El cliente no está autorizado");

                        case "CF008" ->
                                new BusinessException(
                                                HttpStatus.CONFLICT,
                                                "PENDING_REDEMPTION_EXISTS",
                                                "Ya tienes un canje pendiente");

                        case "CF009" ->
                                new BusinessException(
                                                HttpStatus.UNPROCESSABLE_ENTITY,
                                                "INCOMPLETE_LOYALTY_CARD",
                                                "Debes completar tu tarjeta de lealtad");

                        case "CF010" ->
                                new BusinessException(
                                                HttpStatus.UNPROCESSABLE_ENTITY,
                                                "REWARD_NOT_AVAILABLE",
                                                "La recompensa no está disponible");

                        case "CF011" ->
                                new BusinessException(
                                                HttpStatus.UNPROCESSABLE_ENTITY,
                                                "INSUFFICIENT_POINTS",
                                                "No tienes suficientes puntos");

                        case "CF012" ->
                                new BusinessException(
                                                HttpStatus.NOT_FOUND,
                                                "INVALID_REDEMPTION_CODE",
                                                "El código de canje no es válido");

                        case "CF013" ->
                                new BusinessException(
                                                HttpStatus.GONE,
                                                "REDEMPTION_CODE_EXPIRED",
                                                "El código de canje ha expirado");

                        case "CF014" ->
                                new BusinessException(
                                                HttpStatus.CONFLICT,
                                                "REDEMPTION_CODE_UNAVAILABLE",
                                                "El código ya fue utilizado o revocado");

                        case "CF015" ->
                                new BusinessException(
                                                HttpStatus.CONFLICT,
                                                "REDEMPTION_NOT_PENDING",
                                                "El canje ya no se encuentra pendiente");

                        case "CF016" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "REDEMPTION_CAFETERIA_MISMATCH",
                                                "El canje pertenece a otra cafetería");

                        case "CF017" ->
                                new BusinessException(
                                                HttpStatus.CONFLICT,
                                                "REWARD_MODIFIED",
                                                "Las condiciones de la recompensa cambiaron");

                        case "CF018" ->
                                new BusinessException(
                                                HttpStatus.NOT_FOUND,
                                                "REDEMPTION_NOT_FOUND",
                                                "No se encontró el canje solicitado");

                        case "CF019" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "INVALID_OPERATIONAL_SHIFT",
                                                "El turno operativo no es valido o ya fue finalizado");

                        default -> {

                                log.error(
                                                "Error inesperado en operación de recompensas. SQLSTATE={}",
                                                sqlState);

                                yield new BusinessException(
                                                HttpStatus.INTERNAL_SERVER_ERROR,
                                                "REDEMPTION_OPERATION_ERROR",
                                                "No fue posible completar la operación");
                        }
                };
        }

        // ==========================================
        // TRADUCIR EXCEPCIONES DEL CATALOGO
        // ==========================================

        public static BusinessException traducirCatalogo(
                        DataAccessException exception) {

                String sqlState = obtenerSqlState(exception);

                return switch (sqlState) {

                        case "CF019" ->
                                new BusinessException(
                                                HttpStatus.FORBIDDEN,
                                                "INVALID_OPERATIONAL_SHIFT",
                                                "El turno operativo no es valido o ya fue finalizado");

                        default -> {

                                log.error(
                                                "Error inesperado al consultar catalogo. SQLSTATE={}",
                                                sqlState);

                                yield new BusinessException(
                                                HttpStatus.INTERNAL_SERVER_ERROR,
                                                "CATALOG_QUERY_ERROR",
                                                "No fue posible consultar el catálogo de productos");
                        }
                };
        }

        // ==========================================
        // EXTRAER SQLSTATE DE LA EXCEPCION
        // ==========================================

        private static String obtenerSqlState(Throwable exception) {

                Throwable causa = exception;

                while (causa != null) {

                        if (causa instanceof SQLException sqlException
                                        && sqlException.getSQLState() != null) {

                                return sqlException.getSQLState();
                        }

                        causa = causa.getCause();
                }

                return "UNKNOWN";
        }
    public static BusinessException traducirCanjeOperativo(DataAccessException exception) {
        String state = obtenerSqlState(exception);
        return switch (state) {
            case "CF007" -> new BusinessException(HttpStatus.FORBIDDEN, "INVALID_OPERATIONAL_SHIFT", "El turno operativo no es válido");
            case "CF001", "CF002", "CF003", "CF008", "CF009", "CF010", "CF011" -> traducirCanje(exception);
            default -> new BusinessException(HttpStatus.INTERNAL_SERVER_ERROR, "REDEMPTION_ERROR", "No fue posible completar la operación de canje");
        };
    }
}
