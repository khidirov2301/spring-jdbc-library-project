package dasturlash.uz.repository;

import dasturlash.uz.dto.Book;
import dasturlash.uz.dto.Category;
import dasturlash.uz.dto.Profile;
import dasturlash.uz.dto.StudentBook;
import dasturlash.uz.enums.StudentBookStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class StudentBookRepository {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;


    public int save(StudentBook studentBook) {
        String sql = "insert into studentBook(student_id,book_id," +
                "created_date,deadline_date,returned_date,status,taken_count) values(?,?,?,?,?,?,?)";
        if (studentBook.getReturnedDate() != null) {
            return jdbcTemplate.update(sql, studentBook.getStudentId(), studentBook.getBookId(),
                    Timestamp.valueOf(studentBook.getCreatedDate()), Date.valueOf(studentBook.getDeadlineDate()), Timestamp.valueOf(studentBook.getReturnedDate()),
                    studentBook.getStatus().toString(), studentBook.getTakenCount());
        } else {
            return jdbcTemplate.update(sql, studentBook.getStudentId(), studentBook.getBookId(),
                    Timestamp.valueOf(studentBook.getCreatedDate()), Date.valueOf(studentBook.getDeadlineDate()), null,
                    studentBook.getStatus().toString(), studentBook.getTakenCount());
        }


    }

    public List<StudentBook> studentBookOnHand(Integer sId, StudentBookStatus status) {
        String sql = "select * from studentBook s inner join book b on s.book_id = b.id " +
                "inner join category c on b.category_id = c.id where student_id = ? and status = ?";
        RowMapper<StudentBook> studentBookRowMapper = (rs, rowNum) -> {
            Category category = new Category();
            category.setName(rs.getString("name"));
            Book book = new Book();
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setAvailableDay(rs.getInt("available_days"));
            book.setCategory(category);

            StudentBook studentBook = new StudentBook();
            studentBook.setId(rs.getInt("id"));
            studentBook.setStudentId(rs.getInt("student_id"));
            studentBook.setBookId(rs.getInt("book_id"));
            studentBook.setStatus(StudentBookStatus.valueOf(rs.getString("status")));
            if (rs.getTimestamp("returned_date") != null) {
                studentBook.setReturnedDate(rs.getTimestamp("returned_date").toLocalDateTime());
            }
            studentBook.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            studentBook.setDeadlineDate(rs.getDate("deadline_date").toLocalDate());
            studentBook.setBook(book);
            return studentBook;
        };

        List<StudentBook> studentBookList = jdbcTemplate.query(sql, studentBookRowMapper, sId, StudentBookStatus.TAKEN.toString());
        return studentBookList;
    }

    public StudentBook getStudentBook(Integer sId, Integer bId) {
        String sql = "select * from studentBook where student_id = ? and book_id = ?";
        RowMapper<StudentBook> studentBookRowMapper = (rs, rowNum) -> {
            StudentBook studentBook = new StudentBook();
            studentBook.setId(rs.getInt("id"));
            studentBook.setStudentId(rs.getInt("student_id"));
            studentBook.setBookId(rs.getInt("book_id"));
            studentBook.setStatus(StudentBookStatus.valueOf(rs.getString("status")));
            studentBook.setReturnedDate(rs.getTimestamp("returned_date").toLocalDateTime());
            studentBook.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            studentBook.setDeadlineDate(rs.getDate("deadline_date").toLocalDate());
            return studentBook;
        };
        List<StudentBook> studentBookList = jdbcTemplate.query(sql, studentBookRowMapper, sId, bId);
        if (!studentBookList.isEmpty()) return studentBookList.getFirst();
        return null;

    }

    public int returnBook(Integer sId, Integer bId) {
        String sql = "select * from studentBook where student_id = ? and book_id = ? and status = RETURNED";
        RowMapper<StudentBook> studentBookRowMapper = (rs, rowNum) -> {
            StudentBook studentBook = new StudentBook();
            studentBook.setId(rs.getInt("id"));
            studentBook.setStudentId(rs.getInt("student_id"));
            studentBook.setBookId(rs.getInt("book_id"));
            studentBook.setStatus(StudentBookStatus.valueOf(rs.getString("status")));
            studentBook.setReturnedDate(rs.getTimestamp("returned_date").toLocalDateTime());
            studentBook.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            studentBook.setDeadlineDate(rs.getDate("deadline_date").toLocalDate());
            return studentBook;
        };
        List<StudentBook> studentBookList = jdbcTemplate.query(sql, studentBookRowMapper, sId, bId);
        return studentBookList.size();

    }


    public List<StudentBook> bookHistory(Integer bId) {
        String sql = "select * from studentBook sb inner join profile p on sb.student_id = p.id where book_id = ?";
        RowMapper<StudentBook> studentBookRowMapper = (rs, rowNum) -> {
            Profile profile = new Profile();
            profile.setName(rs.getString("name"));
            profile.setSurname(rs.getString("surname"));
            profile.setPhone(rs.getString("phone"));
            StudentBook studentBook = new StudentBook();
            studentBook.setId(rs.getInt("id"));
            studentBook.setStudentId(rs.getInt("student_id"));
            studentBook.setBookId(rs.getInt("book_id"));
            studentBook.setStatus(StudentBookStatus.valueOf(rs.getString("status")));
            if (rs.getTimestamp("returned_date") != null) {
                studentBook.setReturnedDate(rs.getTimestamp("returned_date").toLocalDateTime());
            }
            studentBook.setStudent(profile);
            studentBook.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            studentBook.setDeadlineDate(rs.getDate("deadline_date").toLocalDate());
            return studentBook;
        };
        List<StudentBook> studentBookList = jdbcTemplate.query(sql, studentBookRowMapper, bId);
        return studentBookList;
    }

    public List<StudentBook> bestBooks() {
        String sql = "select * from studentBook sb inner join book b on sb.book_id = b.id inner join category c on b.category_id = c.id" +
                " order by taken_count desc limit 5";
        RowMapper<StudentBook> studentBookRowMapper = (rs, rowNum) -> {
            Category category = new Category();
            category.setName(rs.getString("name"));
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setCategory(category);
            StudentBook studentBook = new StudentBook();
            studentBook.setId(rs.getInt("id"));
            studentBook.setStudentId(rs.getInt("student_id"));
            studentBook.setBookId(rs.getInt("book_id"));
            studentBook.setStatus(StudentBookStatus.valueOf(rs.getString("status")));
            if (rs.getTimestamp("returned_date") != null) {
                studentBook.setReturnedDate(rs.getTimestamp("returned_date").toLocalDateTime());
            }
            studentBook.setBook(book);
            studentBook.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
            studentBook.setDeadlineDate(rs.getDate("deadline_date").toLocalDate());
            return studentBook;
        };
        List<StudentBook> studentBookList = jdbcTemplate.query(sql, studentBookRowMapper);
        return studentBookList;
    }

}
