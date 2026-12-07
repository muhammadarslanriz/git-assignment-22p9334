public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "001", new int[]{80, 90, 70});
        Student s2 = new Student("Sara", "002", new int[]{95, 85, 90});
        Student s3 = new Student("Omar", "003", new int[]{60, 75, 65});
        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
