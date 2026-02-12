public class Citizen {
    private int IdNumber;
    String Name;
    String Email;

    public Citizen(int IdNumber, String Name, String Email){
        this.IdNumber= IdNumber;
        this.Name = Name;
        this.Email =Email;
    }
    public int getIdNumber(){
        return IdNumber;
    }


}
