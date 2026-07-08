CREATE OR REPLACE PROCEDURE display_message(
    msg IN VARCHAR2
)
AS
BEGIN
    DBMS_OUTPUT.PUT_LINE(msg);
END;
/

SET SERVEROUTPUT ON;

BEGIN
    display_message('Hello World');
END;
/