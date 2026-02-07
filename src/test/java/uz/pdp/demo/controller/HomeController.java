package uz.pdp.demo.controller;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import uz.pdp.demo.demo.entity.Book;
import uz.pdp.demo.dto.MailingConfigDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final JdbcTemplate jdbcTemplate;
    @Value("${g52.message}")
    private String message;
    private final MailingConfigDTO mailingConfigDTO;

    public HomeController(MailingConfigDTO mailingConfigDTO, JdbcTemplate jdbcTemplate) {
        this.mailingConfigDTO = mailingConfigDTO;
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/")
    public String homePage(Model model) {
        String sql="select * from books";
        List<Book> books=jdbcTemplate.query(sql,BeanPropertyRowMapper.newInstance(Book.class));
        model.addAttribute("books", books);
    return "home_page";
}

}
