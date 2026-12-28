package com.example.OnlineLibrary.dto;

import java.util.List;

public class AuthorDto {
    private String authorName;
    private String authorSurname;
    private List<BookDTO> books;

    public AuthorDto(String authorName, String authorSurname, List<BookDTO> books) {
        this.authorName = authorName;
        this.authorSurname = authorSurname;
        this.books = books;
    }

    public AuthorDto() {
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public String getAuthorSurname() {
        return this.authorSurname;
    }

    public List<BookDTO> getBooks() {
        return this.books;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setAuthorSurname(String authorSurname) {
        this.authorSurname = authorSurname;
    }

    public void setBooks(List<BookDTO> books) {
        this.books = books;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof AuthorDto)) return false;
        final AuthorDto other = (AuthorDto) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$authorName = this.getAuthorName();
        final Object other$authorName = other.getAuthorName();
        if (this$authorName == null ? other$authorName != null : !this$authorName.equals(other$authorName))
            return false;
        final Object this$authorSurname = this.getAuthorSurname();
        final Object other$authorSurname = other.getAuthorSurname();
        if (this$authorSurname == null ? other$authorSurname != null : !this$authorSurname.equals(other$authorSurname))
            return false;
        final Object this$books = this.getBooks();
        final Object other$books = other.getBooks();
        if (this$books == null ? other$books != null : !this$books.equals(other$books)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof AuthorDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $authorName = this.getAuthorName();
        result = result * PRIME + ($authorName == null ? 43 : $authorName.hashCode());
        final Object $authorSurname = this.getAuthorSurname();
        result = result * PRIME + ($authorSurname == null ? 43 : $authorSurname.hashCode());
        final Object $books = this.getBooks();
        result = result * PRIME + ($books == null ? 43 : $books.hashCode());
        return result;
    }

    public String toString() {
        return "AuthorDto(authorName=" + this.getAuthorName() + ", authorSurname=" + this.getAuthorSurname() + ", books=" + this.getBooks() + ")";
    }
}
