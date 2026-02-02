LOAD
DATA LOCAL INFILE '/flyway/migration/testdata.csv'
INTO TABLE cars_table
CHARACTER SET latin1
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\n'
IGNORE 1 ROWS
(
  @make,
  @model,
  @version,
  @number_of_doors,
  @gross_price,
  @nett_price,
  @hp
)
SET
  id = UUID(),
  make = @make,
  model = @model,
  version = @version,
  number_of_doors = @number_of_doors,
  gross_price = REPLACE(@gross_price, ',', '.'),
  nett_price = REPLACE(@nett_price, ',', '.'),
  hp = @hp;