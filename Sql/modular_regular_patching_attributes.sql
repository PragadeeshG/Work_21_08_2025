create table if not exists modular_regular_patching_attributes(
regular_patching_attributes_code bigint not null,
modular_data varchar(255) null,
data_reqion varchar(255) null,
regular_patching_attributes_team varchar(255) null,
contact varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint modular_regular_patching_attributes_pk primary key(regular_patching_attributes_code));