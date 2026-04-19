class Student extends Person {
    private int numCourses;
    private String[] courses;
    private int[] grades;

    // Constructor
    public Student(String name, String address) {
        super(name, address);
        this.numCourses = 0;
        this.courses = new String[10];
        this.grades = new int[10];
    }

    // Method tambah nilai
    public void addCourseGrade(String course, int grade) {
        this.courses[this.numCourses] = course;
        this.grades[this.numCourses] = grade;
        this.numCourses++;
    }

    // Print nilai
    public void printGrades() {
        System.out.print("Grades: ");
        for (int i = 0; i < this.numCourses; i++) {
            System.out.print(this.grades[i] + " ");
        }
        System.out.println();
    }

    // Rata-rata
    public double getAverageGrade() {
        int sum = 0;
        for (int i = 0; i < this.numCourses; i++) {
            sum += this.grades[i];
        }
        return (double) sum / this.numCourses;
    }

    public String toString() {
        return "Student: " + super.toString();
    }
}