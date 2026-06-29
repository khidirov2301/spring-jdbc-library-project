package dasturlash.uz.repository;

import dasturlash.uz.dto.Profile;
import dasturlash.uz.enums.ProfileRole;
import dasturlash.uz.enums.ProfileStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class ProfileRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Profile getByLogin(String v_login) {
        String sql = "select * from profile where login = ?";
        List<Profile> profileList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Profile.class), v_login);
        if (!profileList.isEmpty()) {
            return profileList.getFirst();
        }
        return null;
    }

    public int create(Profile profile) {
        String sql = "insert into profile(name,surname,login,password," +
                " phone,status,role,created_date) values(?,?,?,?,?,?,?,?)";

        return jdbcTemplate.update(sql, profile.getName(), profile.getSurname(),
                profile.getLogin(), profile.getPassword(), profile.getPhone(),
                profile.getStatus().toString(), profile.getRole().toString(),
                Timestamp.valueOf(profile.getCreatedDate()));

    }

    public List<Profile> getAll(ProfileRole... roles) {  // ProfileRole[] roles   ADMIN,STAFF    STUDENT
        if (roles.length > 1) {
            String sql = "select * from profile where role = ? or role = ?";
            RowMapper<Profile> rowMapper = (rs, rowNum) -> {
                Profile profile = new Profile();
                profile.setId(rs.getInt("id"));
                profile.setName(rs.getString("name"));
                profile.setSurname(rs.getString("surname"));
                profile.setLogin(rs.getString("login"));
                profile.setPassword(rs.getString("password"));
                profile.setPhone(rs.getString("phone"));
                profile.setRole(ProfileRole.valueOf(rs.getString("role")));
                profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
                return profile;
            };

            List<Profile> profileList = jdbcTemplate.query(sql, rowMapper, roles[0].toString(), roles[1].name());
            return profileList;
        } else {
            String sql = "select * from profile where role = ?";
            RowMapper<Profile> rowMapper = (rs, rowNum) -> {
                Profile profile = new Profile();
                profile.setId(rs.getInt("id"));
                profile.setName(rs.getString("name"));
                profile.setSurname(rs.getString("surname"));
                profile.setLogin(rs.getString("login"));
                profile.setPassword(rs.getString("password"));
                profile.setPhone(rs.getString("phone"));
                profile.setRole(ProfileRole.valueOf(rs.getString("role")));
                profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
                return profile;
            };
            List<Profile> profileList = jdbcTemplate.query(sql, rowMapper, roles[0].name());
            return profileList;
        }
    }


    public List<Profile> search(String query, ProfileRole... roles) {
        query = "%" + query + "%";
        if (roles.length > 1) {
            String sql = "select * from profile where lower(name) like ? or lower(surname) like ? or phone like ?" +
                    " and role = ? or role = ?";
            RowMapper<Profile> rowMapper = (rs, rowNum) -> {
                Profile profile = new Profile();
                profile.setId(rs.getInt("id"));
                profile.setName(rs.getString("name"));
                profile.setSurname(rs.getString("surname"));
                profile.setLogin(rs.getString("login"));
                profile.setPassword(rs.getString("password"));
                profile.setPhone(rs.getString("phone"));
                profile.setRole(ProfileRole.valueOf(rs.getString("role")));
                profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
                return profile;
            };

            List<Profile> profileList = jdbcTemplate.query(sql, rowMapper,
                    query, query, query, roles[0].toString(), roles[1].name());
            return profileList;
        } else {
            String sql = "select * from profile where lower(name) like ? or lower(surname) like ? or phone like ?" +
                    " and role = ?";


            RowMapper<Profile> rowMapper = (rs, rowNum) -> {
                Profile profile = new Profile();
                profile.setId(rs.getInt("id"));
                profile.setName(rs.getString("name"));
                profile.setSurname(rs.getString("surname"));
                profile.setLogin(rs.getString("login"));
                profile.setPassword(rs.getString("password"));
                profile.setPhone(rs.getString("phone"));
                profile.setRole(ProfileRole.valueOf(rs.getString("role")));
                profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
                return profile;
            };
            List<Profile> profileList = jdbcTemplate.query(sql, rowMapper,
                    query, query, query, roles[0].name());
            return profileList;
        }

    }

    public Profile getById(Integer id) {
        String sql = "select * from profile where id = ?";
        RowMapper<Profile> rowMapper = (rs, rowNum) -> {
            Profile profile = new Profile();
            profile.setId(rs.getInt("id"));
            profile.setName(rs.getString("name"));
            profile.setSurname(rs.getString("surname"));
            profile.setLogin(rs.getString("login"));
            profile.setPassword(rs.getString("password"));
            profile.setPhone(rs.getString("phone"));
            profile.setRole(ProfileRole.valueOf(rs.getString("role")));
            profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
            return profile;
        };
        List<Profile> query = jdbcTemplate.query(sql, rowMapper, id);
        if (!query.isEmpty()) {
            return query.getFirst();
        }
        return null;
    }

    public int updateStatus(Integer id, ProfileStatus status) {
        String sql = "update profile set status = ? where id = ?";
        int update = jdbcTemplate.update(sql, status.name(), id);
        return update;

    }

    public Profile get(Integer id) {
        String sql = "select * from profile where id = ?";
        RowMapper<Profile> rowMapper = (rs, rowNum) -> {
            Profile profile = new Profile();
            profile.setId(rs.getInt("id"));
            profile.setName(rs.getString("name"));
            profile.setSurname(rs.getString("surname"));
            profile.setLogin(rs.getString("login"));
            profile.setPassword(rs.getString("password"));
            profile.setPhone(rs.getString("phone"));
            profile.setRole(ProfileRole.valueOf(rs.getString("role")));
            profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
            return profile;
        };

        List<Profile> profileList = jdbcTemplate.query(sql, rowMapper, id);
        if (!profileList.isEmpty()) {
            return profileList.getFirst();
        }
        return null;
    }
}
