-- ============================================================================
-- TRIGGER: VALIDAR ENVÍOS
-- ============================================================================

CREATE OR REPLACE FUNCTION validar_envio()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
DECLARE
    v_capacidad_vehiculo DECIMAL(10,2);
BEGIN

    -- Validar que remitente y destinatario sean diferentes
    IF NEW.id_remitente = NEW.id_destinatario THEN
        RAISE EXCEPTION
            'El remitente y el destinatario no pueden ser la misma persona.';
    END IF;

    -- Validar que el peso sea mayor que cero
    IF NEW.peso_kg <= 0 THEN
        RAISE EXCEPTION
            'El peso del envío debe ser mayor que 0 kg. Valor recibido: % kg.',
            NEW.peso_kg;
    END IF;

    -- Validar la capacidad del vehículo asignado a la ruta
    IF NEW.id_ruta IS NOT NULL THEN

        SELECT v.capacidad_kg
        INTO v_capacidad_vehiculo
        FROM rutas r
        INNER JOIN vehiculos v
            ON v.id_vehiculo = r.id_vehiculo
        WHERE r.id_ruta = NEW.id_ruta;

        -- Validar que la ruta tenga un vehículo asociado
        IF v_capacidad_vehiculo IS NULL THEN
            RAISE EXCEPTION
                'La ruta % no tiene un vehículo con capacidad disponible.',
                NEW.id_ruta;
        END IF;

        -- Validar que el peso no supere la capacidad del vehículo
        IF NEW.peso_kg > v_capacidad_vehiculo THEN
            RAISE EXCEPTION
                'El envío de % kg supera la capacidad del vehículo (% kg).',
                NEW.peso_kg,
                v_capacidad_vehiculo;
        END IF;

    END IF;

    -- Permitir que la operación continúe
    RETURN NEW;

END;
$$;

