-- noinspection SqlDialectInspectionForFile

-- noinspection SqlNoDataSourceInspectionForFile

---- person paket

insert into accident_history(description, is_deleted, time_happened, was_responsiible, driver_id)
values ("Car crash", false, "2023-01-01", FALSE, 1);

insert into address(is_deleted, street, street_number, city_id, zip_id)
values (false, "Knez Mihailova", "3", 2, 1);

insert into address(is_deleted, street, street_number, city_id, zip_id)
values (false, "Njegoseva", "11", 2, 1);

insert into address(is_deleted, street, street_number, city_id, zip_id)
values (false, "Jovana Cvijica", "28", 2, 1);

insert into address(is_deleted, street, street_number, city_id, zip_id)
values (false, "Gogoljeva", "30", 2, 1);

insert into address(is_deleted, street, street_number, city_id, zip_id)
values (false, "Narodnog fronta", "5", 2, 1);

insert into city(is_deleted, name, country_id)
values (false, "Tokyo", 1);

insert into city(is_deleted, name, country_id)
values (false, "Belgrade", 2);

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("peraperic@gmail.com", "021772834", false, "+381609988765");

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("pesraperic@gmail.com", "021772834", false, "+381609988765");

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("mrakic@gmail.com", "021723445", false, "+381657783548");

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("jovanstanic66@gmail.com", "021724122", false, "+381638254198");

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("mandicc@gmail.com", "021724724", false, "+381625567343");

insert into contact(email, home_phone, is_deleted, mobile_phone)
values ("uros33@gmail.com", "021724130", false, "+3816555776532");

insert into driver(licence_num, licence_obtained, years_insured, birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
values ("BG-5682-GG", "1998-07-07", 5, "1978-03-03", "Pera", 1, false, "03030978323433", "Peric", 2, 1, 1);

insert into driver(licence_num, licence_obtained, years_insured, birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
values ("NS-77889-GP", "1999-06-09", 5, "1989-05-04", "Milan", 1, false, "13050988323430", "Rakic", 2, 2, 3);

insert into driver(licence_num, licence_obtained, years_insured, birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
values ("VS-90237-SW", "1999-06-09", 5, "1992-01-08", "Jovan", 1, false, "01089923234820", "Stanic", 1, 3, 4);

insert into driver(licence_num, licence_obtained, years_insured, birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
values ("VS-90237-SU", "1998-06-06", 5, "2000-03-08", "Nikola", 1, false, "06098992323440", "Mandic", 3, 4, 5);

insert into driver(licence_num, licence_obtained, years_insured, birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
values ("NS-90237-SS", "2000-05-05", 5, "2008-03-08", "Uros", 1, false, "03088992323440", "Maric", 2, 5, 6);

insert into country(is_deleted, name)
values (false, "Japan");

insert into country(is_deleted, name)
values (false, "Serbia");

--insert into person(birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
--values ("1978-03-03", "Pera", 1, false, "03030978323433", "Peric", 2, 1, 1);

--insert into person(birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id)
--values ("1978-03-03", "Miki", 1, false, "03030978323433", "Peric", 2, 1, 2);

insert into risk(description, is_deleted)
values ("High", false);

insert into risk(description, is_deleted)
values ("Medium", false);

insert into risk(description, is_deleted)
values ("Low", false);

insert into subscriber(birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id, subscriber_role_id)
values ("1978-03-03", "Pera", 1, false, "03030978323433", "Peric", 2, 1, 1, 1);

insert into subscriber(birth, first_name, gender, is_deleted, jmbg, last_name, marital_status, address_id, contact_id, subscriber_role_id)
values ("1978-03-03", "Miki", 1, false, "03030978323433", "Peric", 2, 1, 2, 1);

insert into subscriber_role(is_deleted, name)
values (false, "Subscriber");

insert into subscriber_role(is_deleted, name)
values (false, "Premium subscriber");

insert into zip(is_deleted, zip_number, city_id)
values (false, 21000, 2);

---- car paket

insert into brand(is_deleted, name)
values (false, "Toyota");

insert into car(image, is_deleted, year, model_id)
values ("httpjpg", false, 2019, 1);

insert into car(image, is_deleted, year, model_id)
values ("httpjpg2", true, 2018, 1);

insert into model(is_deleted, name, brand_id)
values (false, "RAV4", 1);

--// payment paket

insert into bank_payment(bank_name, is_deleted, transaction_no, payment_id)
values ("Erste Bank", false, "1232", 1);

insert into card_payment(card_holder, card_number, is_deleted, card_type_id, payment_id)
values ("Pera Peric", "3221 2323 4444 2311", false, 1, 1);

insert into card_type(is_deleted, name)
values (false, "MasterCard");

insert into cheque_payment(cheque_date, cheque_no, is_deleted, payment_id)
values ("2022-12-12", "232", false, 1);

insert into payment(is_deleted, payment_mode_id, policy_id)
values (false, 2, 1);

insert into payment_mode(is_deleted, name)
values (false, "Cheque");

insert into payment_mode(is_deleted, name)
values (false, "Bank");

insert into payment_mode(is_deleted, name)
values (false, "Card");

---- proposal paket

insert into driver_proposal(driver_id, proposal_id)
values (1, 1);


insert into franchise(is_deleted, percentage, insurance_item_id, proposal_id)
values (false, 80, 2, 1);

insert into insurance_item(amount, franchise_percentage, is_deleted, is_optional, name)
values (999.99, 50, false, false, "Fire damage");

insert into insurance_item(amount, franchise_percentage, is_deleted, is_optional, name)
values (599.99, 80, false, true, "Scratches");

insert into insurance_plan(is_deleted, is_premium, name)
values (false, false, "Basic plan");

insert into insurance_plan(is_deleted, is_premium, name)
values (false, true, "Premium plan");

insert into insurance_item_insurance_plan(insurance_item_id, insurance_plan_id)
values (1, 1);

insert into insurance_item_insurance_plan(insurance_item_id, insurance_plan_id)
values (2, 1);

insert into insurance_item_insurance_plan(insurance_item_id, insurance_plan_id)
values (2, 2);

insert into insurance_item_insurance_plan(insurance_item_id, insurance_plan_id)
values (1, 2);

insert into policy(amount, date_signed, is_deleted, money_received_date)
values (10000.00, "2021-12-12", false, "2031-12-12");

insert into proposal(amount, creation_date, is_deleted, is_valid, licence_num, proposal_status, car_id, insurance_plan_id, policy_id, subscriber_id)
values (12000.00, "2022-10-10", false, 1, "6748", 7, 1, 1, 1, 1);

insert into proposal(amount, creation_date, is_deleted, is_valid, licence_num, proposal_status, car_id, insurance_plan_id)
values (28000.00, "2021-10-10", false, 1, "434", 4, 1, 1);

-- user paket

insert into user(email, is_deleted, password, username, user_role_id)
values ("mirko@gmail.com", false, "123", "mirkom", 1);

insert into user_role(is_deleted, name)
values (false, "admin");

insert into model_years(model_id, years)
values (1, 1921);

insert into model_years(model_id, years)
values (1, 2019);

