package org.iclass.spring_3mybatis.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.iclass.spring_3mybatis.dto.ProductDto;

@Mapper // 설정의 xml 파일로 구현체 정의합니다.-> 빈 생성
public interface ProductMapper {
  org.iclass.spring_3mybatis.dto.ProductDto selectByPk(String pcode);

  List<org.iclass.spring_3mybatis.dto.ProductDto> selectByKeyword(String keyword);

  int insert(org.iclass.spring_3mybatis.dto.ProductDto dto);

  int update(org.iclass.spring_3mybatis.dto.ProductDto dot);

  int delete(String pcode);
}