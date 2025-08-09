import java.util.Scanner;
public class UserMain{
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter the no of  users:");
            int size=Integer.parseInt(sc.nextLine());
            
            User[] arr=new User[size];
            String id;
            String name;
            String address;
            String pnum;
            User u;
            for(int i=0;i<size;i++)
            {
                System.out.println("Enter the "+(i+1)+" :");
                System.out.print("id:");
                id=sc.nextLine();
                System.out.print("Name:");
                name=sc.nextLine();
                System.out.print("Address:");
                address=sc.nextLine();
                System.out.print("Mob num:");
                pnum=sc.nextLine();

                u=new User(id,name,address,pnum);
                arr[i]=u;
            }
            
            
        for(User u1:arr ){
                System.out.print("student details:");
                System.out.println(u1.id +" ,"+ u1.name+" ,"+u1.address + " ,"+u1.pnum+" ,"+u1);
        
        }
    }
}