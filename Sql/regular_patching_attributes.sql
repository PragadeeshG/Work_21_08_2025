create table if not exists regular_patching_attributes(
regular_patching_attributes_code bigint not null,
regular_patching_attributes_name varchar(255) null,
regular_patching_attributes_desc varchar(255) null,
remarks varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint regular_patching_attributes_pk primary key(regular_patching_attributes_code));