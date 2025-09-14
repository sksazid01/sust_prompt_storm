package com.sust_prompt_storm.member;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sust_prompt_storm.member.dto.MemberRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MemberControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    @DisplayName("Create member successfully")
    void createMember_success() throws Exception {
        MemberRequest request = new MemberRequest(1L, "Alice", 22);
        mockMvc.perform(post("/api/members")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.member_id").value(1))
                .andExpect(jsonPath("$.name").value("Alice"))
                .andExpect(jsonPath("$.age").value(22))
                .andExpect(jsonPath("$.has_borrowed").value(false));
    }

    @Test
    @DisplayName("Duplicate member id returns 400")
    void createMember_duplicate() throws Exception {
        MemberRequest request1 = new MemberRequest(2L, "Bob", 30);
        MemberRequest request2 = new MemberRequest(2L, "Bobby", 25);

        mockMvc.perform(post("/api/members")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/members")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Member with id 2 already exists"));
    }

    @Test
    @DisplayName("Get member successfully")
    void getMember_success() throws Exception {
        // Create first
        MemberRequest request = new MemberRequest(3L, "Carol", 40);
        mockMvc.perform(post("/api/members")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/members/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.member_id").value(3))
                .andExpect(jsonPath("$.name").value("Carol"))
                .andExpect(jsonPath("$.age").value(40))
                .andExpect(jsonPath("$.has_borrowed").value(false));
    }

    @Test
    @DisplayName("Get member not found returns 404")
    void getMember_notFound() throws Exception {
        mockMvc.perform(get("/api/members/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("member with id: 999 was not found"));
    }
}
