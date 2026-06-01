package com.seha.books.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class BookRequest {

    @Size(min = 3, max = 30, message = "title is between 3 and 30 characters")
    private String title;

    @Size(min = 3, max = 30, message = "author is between 3 and 30 characters")
    private String author;

    @Size(min = 3, max = 30, message = "category is between 3 and 30 characters")
    private String category;

    @Max(value = 5, message = "rating is between 1 and 5")
    @Min(value = 1, message = "rating is between 1 and 5")
    private int rating;


    public BookRequest() {
    }

    public BookRequest(String title, String author, String category, int rating) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.rating = rating;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "BookRequest{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                '}';
    }
}
