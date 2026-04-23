package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao; // 追加ｗ
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		HttpSession session = req.getSession();
		Teacher teacher = (Teacher)session.getAttribute("user");

		// ローカル変数の指定
		ClassNumDao classNumDao = new ClassNumDao();
		StudentDao studentDao = new StudentDao(); // 学生Daoを追加ｗ
		LocalDate todaysDate = LocalDate.now();
		int year = todaysDate.getYear();

		// リクエストパラメーターの取得ｗ
		// 一覧画面などから送られてきた学生番号を取得しますｗ
		String no = req.getParameter("no");

		// DBからデータ取得
		// 1. クラス番号一覧を取得ｗ
		List<String> list = classNumDao.filter(teacher.getSchool());
		// 2. 更新対象の学生データを取得ｗ
		Student student = studentDao.get(no);

		// ビジネスロジック
		List<Integer> entYearSet = new ArrayList<>();
		for (int i = year - 10; i < year + 11; i++) {
			entYearSet.add(i);
		}

		// レスポンス値をセット
		req.setAttribute("class_num_set", list);
		req.setAttribute("ent_year_set", entYearSet);
		req.setAttribute("student", student); // 取得した学生情報をセットｗ

		// JSPへフォワード
		// ファイル名のタイポ（updete → update）に注意してくださいｗ
		req.getRequestDispatcher("student_update.jsp").forward(req, res);
	}
}