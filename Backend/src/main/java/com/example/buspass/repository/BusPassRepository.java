package com.example.buspass.repository;

import com.example.buspass.model.BusPass;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BusPassRepository {
	
	@Autowired
    JdbcTemplate jdbcTemplate;


    private  RowMapper<BusPass> mapper = new RowMapper<>() {
        @Override
        public BusPass mapRow(ResultSet rs, int rowNum) throws SQLException {
            BusPass p = new BusPass();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setEmail(rs.getString("email"));
            p.setPassType(rs.getString("pass_type"));
            p.setStartDate(rs.getString("start_date"));
            p.setEndDate(rs.getString("end_date"));
            return p;
        }
    };

    public List<BusPass> findAll() {
        return jdbcTemplate.query("SELECT * FROM bus_pass", mapper);
    }

    public BusPass findById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM bus_pass WHERE id=?", mapper, id);
    }

    public int save(BusPass p) {
        return jdbcTemplate.update(
            "INSERT INTO bus_pass(name,email,pass_type,start_date,end_date) VALUES (?,?,?,?,?)",
            p.getName(), p.getEmail(), p.getPassType(), p.getStartDate(), p.getEndDate()
        );
    }

    public int update(BusPass p) {
        return jdbcTemplate.update(
            "UPDATE bus_pass SET name=?, email=?, pass_type=?, start_date=?, end_date=? WHERE id=?",
            p.getName(), p.getEmail(), p.getPassType(), p.getStartDate(), p.getEndDate(), p.getId()
        );
    }

    public int delete(int id) {
        return jdbcTemplate.update("DELETE FROM bus_pass WHERE id=?", id);
    }
}
