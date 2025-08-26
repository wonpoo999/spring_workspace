package org.iclass.spring_3mybatis.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.iclass.spring_3mybatis.dto.CustomerDto;

// @Component    // 이 어노테이션은 bean 은 만들지만 sql 매퍼 구현체는 아닙니다.
@Mapper
public interface CustomerMapper {
  org.iclass.spring_3mybatis.dto.CustomerDto selectByPk(String customerid);

  List<org.iclass.spring_3mybatis.dto.CustomerDto> selectAll();

  int insert(org.iclass.spring_3mybatis.dto.CustomerDto dto);

  int update(org.iclass.spring_3mybatis.dto.CustomerDto dto);

  int delete(String customerid);
}