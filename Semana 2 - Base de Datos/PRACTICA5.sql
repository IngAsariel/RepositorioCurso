--1.- CALCULAR LA SUMA DE LOS DIGITOS DE UN NUMERO 
--EJEMPLO: V:=1234, SALIDA = 10.
DECLARE
    NUMERO NUMBER := 1234;
    SUMA   NUMBER := 0;
BEGIN
    WHILE NUMERO > 0 
        LOOP
            SUMA := SUMA + MOD(NUMERO, 10); --MOD(numero,divisor) Sirve para obtener el residuo de una division
            NUMERO := TRUNC(NUMERO / 10); --TRUNC(numero/divisor) trunc quita la parte decimal de nuestro numero    
        END LOOP;
    DBMS_OUTPUT.PUT_LINE('TOTAL SUMA = ' || SUMA);
END;
/

--2.- MOSTRAR LA CUENTA REGRESIVA DE 20 A 0 EN NUMEROS
--PARES
BEGIN
    FOR i IN REVERSE 0..20 
    LOOP
        IF MOD(i, 2) = 0 THEN 
            DBMS_OUTPUT.PUT_LINE('NUMERO PAR: ' || i);
        END IF;
    END LOOP;
END;
/

--3.-CALCULAR LA POTENCIA DE UN NUMERO(3^4)
DECLARE 
    NUMERO NUMBER := 3;
    EXPONENTE NUMBER := 8;
    RESULTADO NUMBER := 1;
BEGIN 
    FOR i IN 1..EXPONENTE 
        LOOP
            RESULTADO := RESULTADO*NUMERO;
        END LOOP;
    DBMS_OUTPUT.PUT_LINE('EL RESULTADO ES: '||RESULTADO);
END;
/

--4.-MOSTRAR LOS CARACTERES DE TU NOMBRE 
--'VALOR' = A
--'VALOR' = L
DECLARE 
    NOMBRE VARCHAR2(100) := 'ASARIEL';
BEGIN
    FOR i IN 1..LENGTH(NOMBRE)
        LOOP
            --SUBSTR: Sirve para extraer una parte (subcadena) de un texto
            --SINTAXIS: 
            --SUBSTR(cadena, posición_inicial, longitud)
            --- cadena → el texto del cual quieres extraer.
            --- posición_inicial → desde qué carácter empiezas (el primer carácter es 1).
            --- longitud → cuántos caracteres quieres extraer.
            DBMS_OUTPUT.PUT_LINE('LETRA: '||SUBSTR(NOMBRE, i, 1));
        END LOOP;
END;
/

--5.-MOSTRAR SI UN NUMERO ES PRIMO
DECLARE
    NUMERO NUMBER := 10;
    DIVISOR NUMBER := 0;
BEGIN
    FOR i IN 1..NUMERO LOOP
        IF MOD(NUMERO, i) = 0 THEN
            DIVISOR := DIVISOR + 1;
        END IF;
    END LOOP;

    IF DIVISOR = 2 THEN
        DBMS_OUTPUT.PUT_LINE(NUMERO || ' ES PRIMO');
    ELSE
        DBMS_OUTPUT.PUT_LINE(NUMERO || ' NO ES PRIMO');
    END IF;
END;
/

--6.- MOSTRAR LAS TABLAS DE MULTIPLICAR DEL 1 AL 10 
--EJEMPLO TABLA DEL 1
--        1 * 1 = 1
--        ...
--        TABLA DEL 2
BEGIN
    FOR i IN 1..10 
        LOOP
            DBMS_OUTPUT.PUT_LINE('TABLA DEL ' || i);
            FOR j IN 1..10 
                LOOP
                DBMS_OUTPUT.PUT_LINE(i || ' * ' || j || ' = ' || (i*j));
                END LOOP;
        DBMS_OUTPUT.PUT_LINE('----------------------');
        END LOOP;
END;
/
    