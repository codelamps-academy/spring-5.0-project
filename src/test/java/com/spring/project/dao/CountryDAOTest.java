package com.spring.project.dao;

import com.spring.project.config.TestDBConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringBootTest
@ContextConfiguration(classes = {TestDBConfiguration.class})
public class CountryDAOTest {

}
