class obj{
      String name;
      int id;
      void run(){
        System.out.println(name + id);
      }
}

public class Main{
    public static void main(String[] args){
        
        obj j = new obj();
        j.name = "Harshith";
        j.id = 21;
        System.out.println(j.name + j.id);
        
    }
}