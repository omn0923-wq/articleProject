import db.DBConn;
import view.MainView;

public class Main {
    public static void main(String[] args) {
        DBConn.getConnection();
        MainView mainView = new MainView();
        mainView.view();
    }
}
