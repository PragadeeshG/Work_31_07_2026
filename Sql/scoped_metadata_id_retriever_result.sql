create table if not exists scoped_metadata_id_retriever_result(
record_key Integer not null,
retrieving_metadata_con_code Integer null,
retrieving_metadata_con_code_position varchar(255) null,
retrieving_metadata_con_code_length varchar(255) null,
condition_result_digits_position varchar(255) null,
condition_result_digits_length varchar(255) null,
required_tax_position varchar(255) null,
required_tax_length varchar(255) null,
fundrasing_id_length varchar(255) null,
fundrasing_space varchar(255) null,
pulse_space_name varchar(255) null,
future_market varchar(255) null,
constraint scoped_metadata_id_retriever_result_pk primary key(record_key));