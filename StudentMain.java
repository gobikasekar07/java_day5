import java.util.Scanner;
public class StudentMain{
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter the no of  students:");
            int size=Integer.parseInt(sc.nextLine());
            
            Student[] arr=new Student [size];
            Integer id;
            String name;
            Student s;
            for(int i=0;i<size;i++)
            {
                System.out.println("Enter the "+(i+1)+" :");
                System.out.print("id:");
                id=Integer.parseInt(sc.nextLine());
                System.out.print("Name:");
                name=sc.nextLine();
                s=new Student(id,name);
                arr[i]=s;
            }
            
            
        for(Student s1:arr ){
                System.out.print("student details");
                System.out.println(s1.id +" "+ s1.name+" "+s1);
        
        }
    }
}