package com.healthfromhome.api.auth;

import com.healthfromhome.MemoryTest;
import com.healthfromhome.api.entity.User;
import com.healthfromhome.api.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class AuthControllerTest extends MemoryTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	UserRepository userRepository;

}
