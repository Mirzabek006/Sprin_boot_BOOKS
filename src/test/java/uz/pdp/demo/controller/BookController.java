package uz.pdp.demo.controller;

import org.springframework.boot.autoconfigure.jdbc.JdbcTemplateAutoConfiguration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import uz.pdp.demo.dto.BookCreateDTO;

@Controller
public class BookController {

  private final JdbcTemplate jdbcTemplate;
  public BookController(JdbcTemplate jdbcTemplate) {
      this.jdbcTemplate = jdbcTemplate;
  }

    @GetMapping("/book/create")
    public String bookCreate(){
        return "book_create";
    }
    @PostMapping("/book/create")
    @ResponseBody
    public String bookCreatePage(@ModelAttribute BookCreateDTO bookCreateDTO) {
      jdbcTemplate.update("INSERT INTO books (title, author) VALUES (?, ?)",bookCreateDTO.getTitle(),bookCreateDTO.getAuthor() );
        System.out.println("bookCreateDTO:"+bookCreateDTO);
        return "redirect:/";
    }
}
