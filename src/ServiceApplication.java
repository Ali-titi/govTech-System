public class ServiceApplication {

    String appId;
    Citizen citizen ;
    GovernmentService governmentService;
    ApplicationStatus status;

    //String status;
    public ServiceApplication(String appId ,Citizen citizen,GovernmentService governmentService,ApplicationStatus status){
        this.appId =appId;
        this.status=status;
        this.citizen=citizen;
        this.governmentService=governmentService;

    }

    @Override
    public String toString(){
        return  "ID" + appId +
                "Citizen" + citizen.Name +
                "Service" + governmentService +
                "Status" + status;


    }












}