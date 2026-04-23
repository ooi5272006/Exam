package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		// ローカル変数の指定
		HttpSession session = req.getSession();
		Teacher teacher = (Teacher)session.getAttribute("user");
		
		// リクエストパラメーターの取得
		int ent_year = Integer.parseInt(req.getParameter("ent_year"));
		String student_no = req.getParameter("no");
		String student_name = req.getParameter("name");
		String class_num = req.getParameter("class_num");
		// 在学フラグ（チェックボックス等を想定ｗ）
		boolean is_attend = req.getParameter("is_attend") != null;

		StudentDao studentDao = new StudentDao();
		Map<String, String> errors = new HashMap<>();

		// ビジネスロジック
		// 1. 既存の学生データを取得ｗ
		Student student = studentDao.get(student_no);

		if (student == null) { 
			// 学生が存在しない場合はエラーｗ
			errors.put("1", "学生情報が存在しません");
		} else {
			// 2. 取得した学生インスタンスに新しい情報をセットｗ
			student.setName(student_name);
			student.setEntYear(ent_year);
			student.setClassNum(class_num);
			student.setAttend(is_attend);
			// 3. updateメソッド（またはsave）で情報を更新ｗ
			studentDao.save(student); 
		}

		// レスポンス値をセット
		if (!errors.isEmpty()) {
			req.setAttribute("errors", errors);
			req.setAttribute("ent_year", ent_year);
			req.setAttribute("no", student_no);
			req.setAttribute("name", student_name);
			req.setAttribute("class_num", class_num);
		}

		// JSPへフォワード
		if (errors.isEmpty()) {
			// 更新完了画面へｗ
			req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
		} else {
			// エラーがある場合は編集画面へ戻るｗ
			req.getRequestDispatcher("StudentUpdate.action").forward(req, res);
		}
	}
}