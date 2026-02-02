CREATE TABLE IF NOT EXISTS customers_table
(
    id          VARCHAR(36)  NOT NULL PRIMARY KEY,
    naam        VARCHAR(100) NOT NULL,
    straat      VARCHAR(100) NOT NULL,
    huisnummer  VARCHAR(50),
    zipcode     VARCHAR(50),
    email       VARCHAR(50),
    phonenumber VARCHAR(50),
    place       VARCHAR(50)


);
