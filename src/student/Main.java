package student;

import Model.Student;
import View.StudentView;
import Controller.StudentController;
public class Main {
	public static void main(String[] args) {
		Student Model=new Student(4718,"Prathap","Araku valley");
		StudentView View=new StudentView();
		StudentController controller=new StudentController(Model,View);
		controller.display();
	}
}