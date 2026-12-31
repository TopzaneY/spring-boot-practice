package cn.xiaoze.practice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest
@AutoConfigureMockMvc
public class HelloControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloWithNameReturnsOk() throws Exception {
        mockMvc.perform(get("/hello").param("name", "小明"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string("你好，小明！"));
    }

    @Test
    void helloWithEmptyNameReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/hello").param("name", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void helloWithoutNameReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void helloWithBlankNameReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/hello").param("name", "  "))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(content().string(""));
    }
}
