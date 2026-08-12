package jp.co.planaria.sample.motocatalog.mappers;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;

import jp.co.planaria.sample.motocatalog.beans.Motorcycle;

@Mapper
public interface MotorcycleMapper {
  /**
   * バイク情報を全権検索する
   * @return バイク検索リスト
   */
  public List<Motorcycle> selectAll();
  

}
