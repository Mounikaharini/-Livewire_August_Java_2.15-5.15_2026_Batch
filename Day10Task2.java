class Demo1 {
    public static void method1() {
        String name = "Ravi";
        try {// Serialization
            ObjectOutputStream out = new ObjectOutputStream( newFileOutputStream("C:\\Users\\Livewire\\Desktop\\student.txt"));
            out.writeObject(name);
            out.close();
            System.out.println("Serialization completed.");
            // Deserialization
            ObjectInputStream in =  new ObjectInputStream( new FileInputStream("C:\\Users\\Livewire\\Desktop\\student.txt"));
            String result = (String) in.readObject();
            in.close();
            System.out.println("Deserialization completed.");
            System.out.println("Name: " + result);
        } catch (Exception e) {
            System.out.println(e); }}}




class Student implements Serializable {
    int id;
    String name;
    Student(int id, String name) {
        this.id = id;
        this.name = name;}}
class Demo2 {
    public static void method2() {
        	// ---------- Serialization ----------
        Student s1 = new Student(101, "Ravi");
        try {
            ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("C:\\Users\\Livewire\\Desktop\\student.txt"));
            out.writeObject(s1);
            out.close();
            System.out.println("Serialization completed.");
// ---------- Deserialization ----------
            ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("C:\\Users\\Livewire\\Desktop\\student.txt"));
            Student s2 = (Student) in.readObject();
            in.close();
            System.out.println("Deserialization completed.");
            System.out.println("ID   : " + s2.id);
            System.out.println("Name : " + s2.name);} 
        catch (Exception e) {
            System.out.println(e);}}}
public class SerializationDemo {
    public static void main(String[] args) {
    	Demo1 d1 = new Demo1();
    	d1.method1();
   	Demo2 d2 = new Demo2();
    	d2.method2();}}
   

      
