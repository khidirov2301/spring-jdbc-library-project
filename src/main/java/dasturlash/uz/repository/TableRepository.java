package dasturlash.uz.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TableRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTabel() {
        String sql = "create table if not exists book(id serial primary key," +
                " title varchar,author varchar,category_id int," +
                " published_date date,available_days int," +
                " visible boolean,created_date timestamp)";
        jdbcTemplate.execute(sql);

        String sql2 = "create table if not exists profile(id serial primary key," +
                "name varchar,surname varchar,login varchar," +
                "password varchar,phone varchar,status varchar," +
                "role varchar,created_date timestamp default now())";
        jdbcTemplate.execute(sql2);

        String sql3 = "create table if not exists category(id serial primary key," +
                "name varchar not null,created_date timestamp,visible boolean)";
        jdbcTemplate.execute(sql3);

        String sql4 = "create table if not exists studentBook(" +
                "id serial primary key,student_id int,book_id int," +
                "created_date timestamp,deadline_date date," +
                "returned_date timestamp,status varchar,taken_count int)";
        jdbcTemplate.execute(sql4);
    }
}
