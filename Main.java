import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Student
        System.out.print("Nama Student: ");
        String nama = input.nextLine();

        System.out.print("Alamat: ");
        String alamat = input.nextLine();

        Student s = new Student(nama, alamat);

        System.out.print("Jumlah MK: ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Nama MK: ");
            String mk = input.nextLine();

            System.out.print("Nilai: ");
            int nilai = input.nextInt();
            input.nextLine();

            s.addCourseGrade(mk, nilai);
        }

        System.out.println("\n" + s);
        s.printGrades();
        System.out.println("Rata-rata: " + s.getAverageGrade());

        System.out.print("\nNama Teacher: ");
        String namaT = input.nextLine();

        System.out.print("Alamat Teacher: ");
        String alamatT = input.nextLine();

        Teacher t = new Teacher(namaT, alamatT);

        System.out.print("Tambah MK: ");
        String mkT = input.nextLine();

        if (t.addCourse(mkT)) {
            System.out.println("Berhasil ditambahkan");
        } else {
            System.out.println("MK sudah ada");
        }

        System.out.println(t);
    }
}