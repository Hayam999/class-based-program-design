
interface IList<T> {

}

class MtList<T> implements IList<T> {

}

class ConsList<T> implements IList<T> {

}

class Instructor {
    String name;
    IList<Course> courses;

    Instructor(String name) {
        this.name = name;
        this.courses = new MtList<Course>();
    }
}

class Student {
    String name;
    int id;
    IList<Course> courses;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.courses = new MtList<Course>();
    }
}

class Course {
    String name;
    Instructor prof;
    IList<Student> students;

    Course(String name, Instructor prof) {
        this.name = name;
        this.prof = prof;
        this.students = new MtList<Student>();
    }
}