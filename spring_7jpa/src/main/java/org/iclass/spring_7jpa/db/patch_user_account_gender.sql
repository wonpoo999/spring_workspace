-- 1) 새 컬럼 추가
ALTER TABLE user_account ADD (gender_tmp VARCHAR2(10 CHAR));

-- 2) 데이터 복사 (CHAR → VARCHAR2 자동 캐스팅 됨)
UPDATE user_account SET gender_tmp = gender;

-- 3) 기존 컬럼 삭제
ALTER TABLE user_account DROP COLUMN gender;

-- 4) 새 컬럼 이름 변경
ALTER TABLE user_account RENAME COLUMN gender_tmp TO gender;
