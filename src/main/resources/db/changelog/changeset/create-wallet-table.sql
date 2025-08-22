create table if not exists wallet (
    id bigserial primary key,
    balance real not null default 0,
    created_at timestamp not null default now(),
    updated_at timestamp,
    constraint updatedat_constraint check ( wallet.updated_at >= created_at )
);