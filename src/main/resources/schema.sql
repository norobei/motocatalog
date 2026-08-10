
DROP TABLE IF EXISTS m_motocycle;
CREATE TABLE m_motocycle( 
    moto_no INT NOT NULL PRIMARY KEY COMMENT 'バイク番号'
    , moto_name VARCHAR (100) COMMENT 'バイク名'
    , seat_height INT COMMENT 'シート高'
    , cylinder INT
    , cooling VARCHAR (20)
    , price INT
    , comment VARCHAR(200)
    , brand_id VARCHAR (2)
    , version INT
    , ins_dt DATETIME
    , upd_dt DATETIME
) COMMENT 'モーターサイクルマスタ';

DROP TABLE IF EXISTS m_brand;
create table m_brand( 
    brand_id varchar (2) not null primary key
    , brand_name varchar (20)
);