package com.utheinlwin.springbootapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utheinlwin.springbootapi.Repos.BookRepository;
import com.utheinlwin.springbootapi.models.Book;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class BookController {

	@Autowired
	private BookRepository repository;
	@GetMapping
	public List<Book> getAllBooks(){
		return repository.findAll();
	}
	@PostMapping
	public Book createBook(@RequestBody Book book) {
		return repository.save(book);
	}
	@PutMapping("/{id}")
	public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
	    // ID နဲ့ ရှာမယ်၊ တွေ့ရင် ပြင်မယ်၊ မတွေ့ရင် Error ပြမယ်
	    return repository.findById(id).map(book -> {
	        book.setTitle(bookDetails.getTitle());
	        book.setAuthor(bookDetails.getAuthor());
	        return repository.save(book);
	    }).orElseThrow(() -> new RuntimeException("Book not found with id " + id));
	}
	
	// ၄။ စာအုပ်ဖျက်ခြင်း (Delete)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
	    repository.deleteById(id);
	    // return type ကို ResponseEntity<Void> ပြောင်းလိုက်တဲ့အတွက် 
	    // အောင်မြင်ကြောင်း Status Code (200 OK) ကိုပဲ ပြန်ပို့ပါတော့မယ်
	    return ResponseEntity.ok().build();
	}
}
