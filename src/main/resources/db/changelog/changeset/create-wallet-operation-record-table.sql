create table if not exists wallet_operation_record (
    id serial primary key,
    wallet_id bigint references wallet(id) not null,
    amount real not null,
    type varchar(200) not null,
    datetime timestamp not null default now()
);