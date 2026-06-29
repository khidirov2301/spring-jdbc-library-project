package dasturlash.uz.repository;

import dasturlash.uz.dto.Book;
import dasturlash.uz.dto.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CategoryRepository categoryRepository;


    public int save(Book book) {
        String sql = "insert into book(title,author,category_Id,published_date," +
                "available_days,visible,created_date) values(?,?,?,?,?,?,?)";
        int update = jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(),
                book.getCategoryId(), book.getPublishDate(), book.getAvailableDay(),
                book.getVisible(), book.getCreatedDate());
        return update;
    }

    public List<Book> getAll() {
        String sql = "select b.*,c.name from book b inner join category c on b.category_id = c.id";
        RowMapper<Book> rowMapper = (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setVisible(rs.getBoolean("visible"));
            book.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            book.setAvailableDay(rs.getInt("available_days"));
            Category category = new Category();
            category.setName(rs.getString("name"));
            book.setCategory(category);
            return book;
        };

        List<Book> bookList = jdbcTemplate.query(sql, rowMapper);
        return bookList;
    }

    public List<Book> search(String query) {
        query = "%" + query + "%";
        String sql = "select b.*,c.name from book b inner join category c on b.category_id = c.id" +
                " where lower(title) like ? or lower(author) like ?";
        RowMapper<Book> rowMapper = (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setVisible(rs.getBoolean("visible"));
            book.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            book.setAvailableDay(rs.getInt("available_days"));
            Category category = new Category();
            category.setName(rs.getString("name"));
            book.setCategory(category);
            return book;
        };

        List<Book> bookList = jdbcTemplate.query(sql, rowMapper, query, query);
        return bookList;
    }

    public int delete(Integer bookId) {
        String sql = "delete from book where id = ?";
        int n = jdbcTemplate.update(sql, bookId);
        return n;
    }

    public Book getById(Integer id) {
        String sql = "select * from book b inner join category c on b.category_id = c.id where b.id = ?";
        RowMapper<Book> rowMapper = (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setVisible(rs.getBoolean("visible"));
            book.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            book.setAvailableDay(rs.getInt("available_days"));
            Category category = new Category();
            category.setName(rs.getString("name"));
            book.setCategory(category);
            return book;
        };

        List<Book> bookList = jdbcTemplate.query(sql, rowMapper, id);
        if (!bookList.isEmpty()) return bookList.getFirst();
        return null;
    }

    public List<Book> getAllByCategoryId(Integer categoryId) {
        String sql = "select * from book where category_id = ?";
        List<Book> bookList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Book.class), categoryId);
        return bookList;
    }

    public Book get(Integer id) {
        String sql = "select * from book where id = ?";
        List<Book> bookList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Book.class), id);
        if (!bookList.isEmpty()) {
            return bookList.getFirst();
        }
        return null;
    }
}
