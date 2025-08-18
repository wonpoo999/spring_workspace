package org.iclass.spring_4restapi.service;

import java.util.List;

import org.iclass.spring_4restapi.dto.ProductDto;
import org.iclass.spring_4restapi.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Transactional
@Service
public class ProductService {

  private final ProductMapper mapper;

  public List<ProductDto> search(String keyword) {
    return mapper.selectByKeyword(keyword);
  }

  public ProductDto get(String pcode) {
    return mapper.selectByPk(pcode);
  }

  public int create(ProductDto dto) {
    return mapper.insert(dto);
  }

  public int update(ProductDto dto) {
    return mapper.update(dto);
  }

  public int delete(String pcode) {
    return mapper.delete(pcode);
  }
}
