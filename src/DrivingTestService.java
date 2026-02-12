public class DrivingTestService extends GovernmentService{

        int age;
        public  DrivingTestService(int age){
            this.age = age;
        }
        public void isValid(){
            if(age>18){
                System.out.println("you can drive");

            }
            else {
                System.out.println("you can not drive");
            }
        }
    @Override
    public void processApplication(String ServiceName,Double ServiceFees){
            System.out.println("this is " + ServiceName + " and it is paid " + ServiceFees);
        }



}
