public class  BirthCertificateService extends GovernmentService {
    String yourName;
    String location;
    String parentName;
    int age;
    public BirthCertificateService(String yourName, String location, String parentName, int age){
        this.yourName = yourName;
        this.location = location;
        this.parentName = parentName;
        this.age = age;

    }
    public void dispay(){
        System.out.println("your name is "+yourName + " from " +location + "and your parent is "
                +parentName+ " you have "+ age+ "years old");
    }
    @Override
    public void processApplication(String ServiceName,Double ServiceFees){
        System.out.println(ServiceName+"is applied successful and "+ServiceFees +" is paid as fees");
    }


}
