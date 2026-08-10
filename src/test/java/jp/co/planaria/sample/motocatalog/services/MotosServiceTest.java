package jp.co.planaria.sample.motocatalog.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.planaria.sample.motocatalog.beans.Motorcycle;

@SpringBootTest
public class MotosServiceTest {

  @Autowired
  MotosService service;

  @Test
  void バイク情報を全検索できる(){
    List<Motorcycle> motos = service.getMotos();
    assertThat(motos.size()).isEqualTo(2);
  }

  @Test
    void dummy() {
      assertTrue(true);
    }
}
