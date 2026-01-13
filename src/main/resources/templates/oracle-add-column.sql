DECLARE
num NUMBER;
BEGIN
SELECT COUNT(1)
INTO num
FROM user_tab_columns
WHERE table_name = '#{0}'
  AND column_name = '#{1}';
IF num = 0 THEN
    EXECUTE IMMEDIATE 'ALTER TABLE #{0} ADD #{1} #{2}';
END IF;
END;
/

COMMENT ON COLUMN #{0}.#{1} IS '#{3}';
