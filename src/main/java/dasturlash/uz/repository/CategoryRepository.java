package dasturlash.uz.repository;

import dasturlash.uz.dto.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Category getByName(String name) {
        String sql = "select * from category where name = ?";
        List<Category> categoryList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class), name);
        if (!categoryList.isEmpty()) return categoryList.getFirst();
        return null;
    }

    public int save(Category category) {
        String sql = "insert into category(name,created_date,visible) values (?,?,?)";
        return jdbcTemplate.update(sql, category.getName(), category.getCreatedDate(), category.isVisible());
    }

    public List<Category> getAll() { //
        String sql = "select * from category";
        List<Category> categoryList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class));
        return categoryList;
    }

    public int deleteById(Integer id) {
        String sql = "delete from category where id = ?";
        return jdbcTemplate.update(sql, id);

    }


    public Category getById(Integer id) {
        String sql = "select * from category where id = ?";
        List<Category> categoryList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class), id);
        if (!categoryList.isEmpty()) return categoryList.getFirst();
        return null;
    }

}
