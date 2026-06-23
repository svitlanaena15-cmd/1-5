public class Student {
    private String lastName;
    private String firstName;
    private String faculty;
    private int course;
    private String studyForm; // бюджет / контракт

    public Student(String lastName, String firstName, String faculty, int course, String studyForm) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.faculty = faculty;
        this.course = course;
        this.studyForm = studyForm;
    }

    public String getLastName() {
        return lastName;
    }

    public int getCourse() {
        return course;
    }

    public String getStudyForm() {
        return studyForm;
    }

    @Override
    public String toString() {
        return String.format("%-12s %-10s Факультет: %-8s Курс: %d  Форма: %s",
                lastName, firstName, faculty, course, studyForm);
    }
}