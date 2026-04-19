class Teacher extends Person {
    private int numCourses;
    private String[] courses;

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
        this.numCourses = 0;
        this.courses = new String[10];
    }

    // Tambah course
    public boolean addCourse(String course) {
        for (int i = 0; i < this.numCourses; i++) {
            if (this.courses[i].equals(course)) {
                return false; // sudah ada
            }
        }
        this.courses[this.numCourses] = course;
        this.numCourses++;
        return true;
    }

    // Hapus course
    public boolean removeCourse(String course) {
        for (int i = 0; i < this.numCourses; i++) {
            if (this.courses[i].equals(course)) {
                for (int j = i; j < this.numCourses - 1; j++) {
                    this.courses[j] = this.courses[j + 1];
                }
                this.numCourses--;
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Teacher: " + super.toString();
    }
}