-- 컬럼/길이/널허용
SELECT column_name, data_type, data_length, nullable
FROM user_tab_columns
WHERE table_name = 'TBL_PRODUCT';

-- 제약 조건(FK/체크)
SELECT constraint_name, constraint_type, search_condition
FROM user_constraints
WHERE table_name = 'TBL_PRODUCT';


UPDATE TBL_PRODUCT
SET pname = '광축 키보드',
    price = 69000,
    category = 'ELEC'
WHERE pcode = 'P100';

-- 1) CATEGORY를 CHAR(2) → VARCHAR2(10) 로 변경 (NOT NULL은 유지됨)
ALTER TABLE TBL_PRODUCT MODIFY CATEGORY VARCHAR2(10);

-- 2) REG_DATE 컬럼을 새로 추가 (원하면)
ALTER TABLE TBL_PRODUCT ADD REG_DATE DATE DEFAULT SYSDATE NOT NULL;

-- 3) 샘플 데이터가 필요하면(없다면)
INSERT INTO TBL_PRODUCT (PCODE, CATEGORY, PNAME, PRICE)
VALUES ('P100', 'ELEC', '광축 키보드', 69000);
