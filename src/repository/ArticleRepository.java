package repository;

import dto.Article;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ArticleRepository {
    Connection conn = DBConn.getConnection();

    public List<Article> findAll() {
        List<Article> dtoList = new ArrayList<>();
        // 쿼리를 실행할 도구
        PreparedStatement psmt = null;
        // 검색 결과 레코드 셋을 담을 통
        ResultSet rs = null;
        try {
            // 쿼리 작성
            String sql = "SELECT * FROM article ORDER BY id DESC";
            psmt = conn.prepareStatement(sql);
            // 실행 -> 결관는 rs가 받는다.
            rs = psmt.executeQuery();
            // 받은 결과를 DTO List에 차곡차곡 담는다.
            // rs.next(): 다음 레코드가 있니?
            while (rs.next()) {
                // 읽어온 레코드를 담을 빈 DTO를 생성
                Article dto = new Article();
                dto.setId(rs.getLong("id"));
                dto.setName(rs.getString("name"));
                dto.setTitle(rs.getString("title"));
                // 1개의 게시글을 가져온 것.
                // 가져온 게시글의 id에 해당하는 comment를 다시 가져온다.
                List<Comment> comments = findAllComments(dto.getId());
                // 게시글의  댓글 리스트에 추가
                dto.setCommentList(comments);
                dtoList.add(dto);
            }
            // psmt, rs 닫아주는 작업
            psmt.close();
            rs.close();
        } catch (Exception e) {
            System.out.println("Find All Error: " + e.getMessage());
        }
        return dtoList;
    }
}
