import tester.*;

interface IFunction<T1, T2, R> {
    R apply(T1 arg1, T2 arg2);
}

interface IList<T> {
    Boolean haveAnyElementsInCommon(IFunction<T, T, Boolean> func, IList<T> otherList);

    Boolean present(IFunction<T, T, Boolean> func, T other);
}

// function object for checking if 2 courses are the same
class sameCourse implements IFunction<Course, Course, Boolean> {
    public Boolean apply(Course c1, Course c2) {
        return (c1.name == c2.name && c1.prof == c2.prof);
    }

}

class MtList<T> implements IList<T> {
    public Boolean haveAnyElementsInCommon(IFunction<T, T, Boolean> func, IList<T> otherList) {
        return false;
    }

    public Boolean present(IFunction<T, T, Boolean> func, T other) {
        return false;
    }
}

class ConsList<T> implements IList<T> {
    T first;
    IList<T> rest;

    ConsList(T first, IList<T> rest) {
        this.first = first;
        this.rest = rest;
    }

    public Boolean haveAnyElementsInCommon(IFunction<T, T, Boolean> func, IList<T> otherList) {
        if (otherList.present(func, this.first)) {
            return true;
        } else {
            return this.rest.haveAnyElementsInCommon(func, otherList);
        }
    }

    public Boolean present(IFunction<T, T, Boolean> func, T other) {
        if (func.apply(this.first, other)) {
            return true;
        } else {
            return this.rest.present(func, other);
        }
    }
}

class Instructor {
    String name;
    IList<Course> courses;

    Instructor(String name) {
        this.name = name;
        this.courses = new MtList<Course>();
    }

    public void addCourse(Course c) {
        this.courses = new ConsList<Course>(c, this.courses);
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

    public void enroll(Course c) {
        this.courses = new ConsList<Course>(c, this.courses);
        c.addStudentHelper(this);
    }

    public void enrollHelper(Course c) {
        this.courses = new ConsList<Course>(c, this.courses);
    }

    // determines whether the given Student is in any of the same classes as this
    // Student.
    public boolean classmates(Student s) {
        return this.courses.haveAnyElementsInCommon(new sameCourse(), s.getCourses());
    }

    public IList<Course> getCourses() {
        return this.courses;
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
        prof.addCourse(this);
    }

    Course(String name, Instructor prof, IList<Student> students) {
        this.name = name;
        this.prof = prof;
        this.students = students;
    }

    public void addStudent(Student s) {
        this.students = new ConsList<Student>(s, this.students);
        s.enrollHelper(this);
    }

    public void addStudentHelper(Student s) {
        this.students = new ConsList<Student>(s, this.students);
    }

}

class ExamplesRegistrar {

    Student radwa = new Student("Radwa", 9);
    Instructor sherif = new Instructor("Sherif");
    Course marketing = new Course("Digital Marketing", sherif);
    Course oneStudentEnrolled = new Course("Digital Marketing", sherif,
            new ConsList<Student>(radwa, new MtList<Student>()));

    Student reham = new Student("Reham", 0);
    Student omar = new Student("Omar", 93);

    Course testEnrolling() {
        this.radwa.enroll(this.marketing);
        return marketing;
    }

    Course Enroll(Student s, Course c) {
        return new Course(c.name, c.prof, new ConsList<Student>(s, c.students));
    }

    void testCyclicEnrollement(Tester t) {
        t.checkExpect(testEnrolling(), oneStudentEnrolled);

    }

    void testClassMates(Tester t) {
        radwa.enroll(marketing);
        reham.enroll(marketing);
        t.checkExpect(this.radwa.classmates(this.reham), true);
        t.checkExpect(this.omar.classmates(this.reham), false);
    }

    public static void main(String[] args) {
        // ============================================================
        // DEBUG MODE: use this when you want to set a breakpoint and
        // step through a specific method. Tester.runReport is NOT used
        // here, so there's no 60ms watchdog timeout to fight with the
        // debugger -- you can pause for as long as you want.
        //
        // To use it: comment out the "NORMAL MODE" line below, uncomment
        // this block, edit the method call to whatever you're currently
        // debugging, put your breakpoint inside that method, then hit
        // Debug (F5) on this file/config.
        // ------------------------------------------------------------
        // ExamplesRegistrar reg = new ExamplesRegistrar();

        // Course result = reg.Enroll(reg.reham, reg.Enroll(reg.radwa, reg.marketing));

        // reg.radwa.classmates(reg.reham);

        // System.out.println(result.students);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExamplesRegistrar(), false, false);
    }
}