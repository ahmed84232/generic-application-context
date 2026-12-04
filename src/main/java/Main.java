import controller.StudentController;
import model.Student;
import org.springframework.context.support.GenericApplicationContext;
import repository.StudentDAO;
import service.StudentService;

public class Main {
	public static void main(String[] args) {
		var context = new GenericApplicationContext();

		context.registerBean("studentDAO", StudentDAO.class);
		context.registerBean("studentService", StudentService.class);
		context.registerBean("studentController", StudentController.class);
		context.refresh();

		try {
			StudentController controller = context.getBean("studentController", StudentController.class);
			System.out.println(controller);
			controller.saveStudent(1, "Ada", 20);
			Student student =  controller.getStudent(1);
			System.out.printf("Student: id=%d, name=%s, age=%d%n",
			student.getId(), student.getName(), student.getAge());
		} finally {
			context.close();
		}
	}
	
}