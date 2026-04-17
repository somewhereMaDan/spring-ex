package com.dev_madan.store.service;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Service;

import com.dev_madan.store.dtos.UserDto;
import com.dev_madan.store.entities.User;
import com.dev_madan.store.exceptions.ResourceNotFoundException;
import com.dev_madan.store.mappers.UserMapper;
import com.dev_madan.store.repositories.UserRepository;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JdbcTemplate jdbcTemplate;

    public List<UserDto> getAllUsers(String sortBy, String sortOrder) {
        List<User> user;
        if("desc".equalsIgnoreCase(sortOrder)){
            user = userRepository.findAll(Sort.by(sortBy).descending());
        }else{
            user = userRepository.findAll(Sort.by(sortBy));
        }
        return user.stream()
                .map(userMapper::toDto) // short for .map(user -> userMapper.toDto(user))
                // .map helps for each User, calling userMapper.toDto(user)
                .toList();
    }
//    List<User>
//      ↓
//    stream()
//      ↓
//    map(User → UserDto)
//      ↓
//    toList()
//      ↓
//    List<UserDto>

// when the column name and java fields does not match we have to do custom RowMapping with jdbc template
//        return jdbcTemplate.query(query, (rs, rowNum) ->{
//           UserDto user = new UserDto();
//           user.setId(rs.getString("id"));
//           user.setName(rs.getString("name"));
//           user.setEmail(rs.getString("email"));
//           return user;
//        });


    public UserDto getUser(String id) {
        String query = "select * from users where id = ?";
        try{
            return jdbcTemplate.queryForObject(
                    query,
                    new BeanPropertyRowMapper<>(UserDto.class),
                    id);
        }catch (EmptyResultDataAccessException e){
            throw new ResourceNotFoundException("user not found with this id: " + id);
        }
//        .map(user -> new UserDto(user.getId(), user.getName(), user.getEmail()))
    }
}

//        return userRepository.findById(id)
/// /
//                .map(userMapper:: toDto)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found with the id: " + id));