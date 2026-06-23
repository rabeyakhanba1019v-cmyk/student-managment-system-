public class StudentCourse {
    private int id;
    private String course;

    public StudentCourse(int id, String course) {
        this.id = id;
        this.course = course;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }
}
