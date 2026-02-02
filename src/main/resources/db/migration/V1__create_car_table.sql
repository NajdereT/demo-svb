CREATE TABLE IF NOT EXISTS cars_table
(
    id              VARCHAR(36)    NOT NULL PRIMARY KEY,

    make            VARCHAR(100)   NOT NULL,
    model           VARCHAR(100)   NOT NULL,
    version         VARCHAR(50),

    number_of_doors INT            NOT NULL,

    gross_price     DECIMAL(10, 2) NOT NULL,
    nett_price      DECIMAL(10, 2) NOT NULL,
    hp              INT            NOT NULL
);
