package com.example.OnlineLibrary.dto;

public class BookDTO {
    private String title;
    private Long authorId;
    private String authorName;
    private String authorSurname;


    public BookDTO(String title, Long authorId, String authorName, String authorSurname) {
        this.title = title;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorSurname = authorSurname;
    }

    public BookDTO() {
    }

    public String getTitle() {
        return this.title;
    }

    public Long getAuthorId() {
        return this.authorId;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public String getAuthorSurname() {
        return this.authorSurname;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setAuthorSurname(String authorSurname) {
        this.authorSurname = authorSurname;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof BookDTO)) return false;
        final BookDTO other = (BookDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        final Object this$authorId = this.getAuthorId();
        final Object other$authorId = other.getAuthorId();
        if (this$authorId == null ? other$authorId != null : !this$authorId.equals(other$authorId)) return false;
        final Object this$authorName = this.getAuthorName();
        final Object other$authorName = other.getAuthorName();
        if (this$authorName == null ? other$authorName != null : !this$authorName.equals(other$authorName))
            return false;
        final Object this$authorSurname = this.getAuthorSurname();
        final Object other$authorSurname = other.getAuthorSurname();
        if (this$authorSurname == null ? other$authorSurname != null : !this$authorSurname.equals(other$authorSurname))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof BookDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final Object $authorId = this.getAuthorId();
        result = result * PRIME + ($authorId == null ? 43 : $authorId.hashCode());
        final Object $authorName = this.getAuthorName();
        result = result * PRIME + ($authorName == null ? 43 : $authorName.hashCode());
        final Object $authorSurname = this.getAuthorSurname();
        result = result * PRIME + ($authorSurname == null ? 43 : $authorSurname.hashCode());
        return result;
    }

    public String toString() {
        return "BookDTO(title=" + this.getTitle() + ", authorId=" + this.getAuthorId() + ", authorName=" + this.getAuthorName() + ", authorSurname=" + this.getAuthorSurname() + ")";
    }
}
