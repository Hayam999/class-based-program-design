import tester.*;

interface IFunction<T1, T2, R> {
    R apply(T1 arg1, T2 arg2);
}

interface IList<T> {
    Boolean haveAnyElementsInCommon(IFunction<T, T, Boolean> func, IList<T> otherList);

    Boolean present(IFunction<T, T, Boolean> func, T other);

    public int countCommonElements(IFunction<T, T, Boolean> func, IList<T> otherList, int acc);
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

    public int countCommonElements(IFunction<T, T, Boolean> func, IList<T> otherList, int acc) {
        return acc;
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

    public int countCommonElements(IFunction<T, T, Boolean> func, IList<T> otherList, int acc) {
        if (otherList.present(func, this.first)) {
            return this.rest.countCommonElements(func, otherList, acc + 1);
        } else {
            return this.rest.countCommonElements(func, otherList, acc);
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

    // determines whether the given Student is in more than one of this Instructor’s
    // Courses.
    public boolean dejavu(Student s) {
        return (this.courses.countCommonElements(new sameCourse(), s.getCourses(), 0) >= 2);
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

    // ============================================================
    // dejavu tests
    // Each test builds its own fresh objects so the tests don't
    // depend on each other or on the shared fields above.
    // ============================================================

    // student with no courses at all
    void testDejavuStudentWithNoCourses(Tester t) {
        Instructor prof = new Instructor("Prof A");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Student s = new Student("Sam", 1);

        t.checkExpect(prof.dejavu(s), false);
    }

    // instructor with no courses at all
    void testDejavuInstructorWithNoCourses(Tester t) {
        Instructor emptyProf = new Instructor("Empty Prof");
        Instructor otherProf = new Instructor("Other Prof");
        Course c1 = new Course("Biology", otherProf);
        Course c2 = new Course("Chemistry", otherProf);
        Student s = new Student("Sam", 2);
        s.enroll(c1);
        s.enroll(c2);

        t.checkExpect(emptyProf.dejavu(s), false);
    }

    // both the instructor and the student have no courses
    void testDejavuBothEmpty(Tester t) {
        Instructor prof = new Instructor("Prof B");
        Student s = new Student("Sam", 3);

        t.checkExpect(prof.dejavu(s), false);
    }

    // student is in exactly one of the instructor's courses
    void testDejavuExactlyOneCourse(Tester t) {
        Instructor prof = new Instructor("Prof C");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Student s = new Student("Sam", 4);
        s.enroll(c1);

        t.checkExpect(prof.dejavu(s), false);
    }

    // student is in exactly two of the instructor's courses
    void testDejavuExactlyTwoCourses(Tester t) {
        Instructor prof = new Instructor("Prof D");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Student s = new Student("Sam", 5);
        s.enroll(c1);
        s.enroll(c2);

        t.checkExpect(prof.dejavu(s), true);
    }

    // student is in all three of the instructor's courses
    void testDejavuThreeCourses(Tester t) {
        Instructor prof = new Instructor("Prof E");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course c3 = new Course("Calculus", prof);
        Student s = new Student("Sam", 6);
        s.enroll(c1);
        s.enroll(c2);
        s.enroll(c3);

        t.checkExpect(prof.dejavu(s), true);
    }

    // instructor teaches three courses, student takes two of them
    void testDejavuTwoOfThree(Tester t) {
        Instructor prof = new Instructor("Prof F");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course c3 = new Course("Calculus", prof);
        Student s = new Student("Sam", 7);
        s.enroll(c1);
        s.enroll(c3);

        t.checkExpect(prof.dejavu(s), true);
    }

    // instructor teaches three courses, student takes only one of them
    void testDejavuOneOfThree(Tester t) {
        Instructor prof = new Instructor("Prof G");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course c3 = new Course("Calculus", prof);
        Student s = new Student("Sam", 8);
        s.enroll(c2);

        t.checkExpect(prof.dejavu(s), false);
    }

    // student takes courses with a different instructor only
    void testDejavuCoursesWithOtherInstructor(Tester t) {
        Instructor prof = new Instructor("Prof H");
        Instructor otherProf = new Instructor("Other Prof H");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course o1 = new Course("Physics", otherProf);
        Course o2 = new Course("Chemistry", otherProf);
        Student s = new Student("Sam", 9);
        s.enroll(o1);
        s.enroll(o2);

        t.checkExpect(prof.dejavu(s), false);
        t.checkExpect(otherProf.dejavu(s), true);
    }

    // one course with each of two instructors: neither instructor sees the
    // student more than once
    void testDejavuOneCourseWithEachInstructor(Tester t) {
        Instructor prof1 = new Instructor("Prof I1");
        Instructor prof2 = new Instructor("Prof I2");
        Course a1 = new Course("Algebra", prof1);
        Course a2 = new Course("Geometry", prof1);
        Course b1 = new Course("Physics", prof2);
        Course b2 = new Course("Chemistry", prof2);
        Student s = new Student("Sam", 10);
        s.enroll(a1);
        s.enroll(b1);

        t.checkExpect(prof1.dejavu(s), false);
        t.checkExpect(prof2.dejavu(s), false);
    }

    // two courses with the same name but taught by different instructors
    // are different courses
    void testDejavuSameCourseNameDifferentInstructors(Tester t) {
        Instructor prof1 = new Instructor("Prof J1");
        Instructor prof2 = new Instructor("Prof J2");
        Course calc1 = new Course("Calculus", prof1);
        Course calc2 = new Course("Calculus", prof2);
        Student s = new Student("Sam", 11);
        s.enroll(calc1);
        s.enroll(calc2);

        t.checkExpect(prof1.dejavu(s), false);
        t.checkExpect(prof2.dejavu(s), false);
    }

    // enrolling from the course side (Course.addStudent) should behave the same
    // as Student.enroll
    void testDejavuEnrolledViaCourseAddStudent(Tester t) {
        Instructor prof = new Instructor("Prof K");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Student s = new Student("Sam", 12);
        c1.addStudent(s);
        t.checkExpect(prof.dejavu(s), false);

        c2.addStudent(s);
        t.checkExpect(prof.dejavu(s), true);
    }

    // the result changes as the student enrolls in more courses
    void testDejavuChangesAsStudentEnrolls(Tester t) {
        Instructor prof = new Instructor("Prof L");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course c3 = new Course("Calculus", prof);
        Student s = new Student("Sam", 13);

        t.checkExpect(prof.dejavu(s), false);
        s.enroll(c1);
        t.checkExpect(prof.dejavu(s), false);
        s.enroll(c2);
        t.checkExpect(prof.dejavu(s), true);
        s.enroll(c3);
        t.checkExpect(prof.dejavu(s), true);
    }

    // the result changes as the instructor is assigned more courses
    void testDejavuChangesAsInstructorGainsCourses(Tester t) {
        Instructor prof = new Instructor("Prof M");
        Course c1 = new Course("Algebra", prof);
        Student s = new Student("Sam", 14);
        s.enroll(c1);

        t.checkExpect(prof.dejavu(s), false);

        Course c2 = new Course("Geometry", prof);
        s.enroll(c2);

        t.checkExpect(prof.dejavu(s), true);
    }

    // different students against the same instructor
    void testDejavuMultipleStudents(Tester t) {
        Instructor prof = new Instructor("Prof N");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course c3 = new Course("Calculus", prof);

        Student none = new Student("None", 15);
        Student one = new Student("One", 16);
        Student two = new Student("Two", 17);
        Student all = new Student("All", 18);

        one.enroll(c1);
        two.enroll(c1);
        two.enroll(c2);
        all.enroll(c1);
        all.enroll(c2);
        all.enroll(c3);

        t.checkExpect(prof.dejavu(none), false);
        t.checkExpect(prof.dejavu(one), false);
        t.checkExpect(prof.dejavu(two), true);
        t.checkExpect(prof.dejavu(all), true);
    }

    // a mix: two courses with this instructor plus one with another
    void testDejavuMixedInstructors(Tester t) {
        Instructor prof = new Instructor("Prof O");
        Instructor otherProf = new Instructor("Other Prof O");
        Course c1 = new Course("Algebra", prof);
        Course c2 = new Course("Geometry", prof);
        Course o1 = new Course("Physics", otherProf);
        Student s = new Student("Sam", 19);
        s.enroll(c1);
        s.enroll(o1);
        s.enroll(c2);

        t.checkExpect(prof.dejavu(s), true);
        t.checkExpect(otherProf.dejavu(s), false);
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