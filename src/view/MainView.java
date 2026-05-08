package view;

import dto.Article;
import service.ArticleService;

import java.util.List;
import java.util.Scanner;

public class MainView {

    ArticleService service = new ArticleService();

    public void view() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("메뉴 선택");
            System.out.println("1. 전체 게시글 2. 종료");
            int num = scanner.nextInt();
            switch (num) {
                case 1:
                    // 서비스 호출
                    List<Article> articles = service.findAll();
//                    System.out.println(articles);
                    for (Article article : articles) {
                        // 게시글 출력
                        System.out.println(article.getId() + "\t" + article.getName() + "\t" + article.getTitle());
                        // 댓글 출력
                        for (Comment comment : article.getCommentList()) {
                            System.out.println("\t" + comment.getName() + "\t" + comment.getContent());
                        }
                    }
                    System.out.println("===============");
//                    System.out.println(articles);
                    break;
                case 2:
                    return;
            }
        }
    }
}
