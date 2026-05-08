package dto;

public class Comment {
    private Long commentId;
    private Long article_id;
    private String name;
    private String content;

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }

    public Long getArticle_id() {
        return article_id;
    }

    public void setArticle_id(Long article_id) {
        this.article_id = article_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "commentId=" + commentId +
                ", article_id=" + article_id +
                ", name='" + name + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

    public Comment(Long commentId, Long article_id, String name, String content) {
        this.commentId = commentId;
        this.article_id = article_id;
        this.name = name;
        this.content = content;
    }
}
