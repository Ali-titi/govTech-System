import java.util.HashMap;
import java.util.Map;

public class ManagerClass {

    private Map<String,ServiceApplication> applications ;

    public ManagerClass(){
        applications = new HashMap<>();
    }

    public void addApplication(ServiceApplication application){
        applications.put(application.appId,application);
        System.out.println("application added");

    }

    public void approve( String id){
        if(!applications.containsKey(id)){
            System.out.println("application not found");
            return;
        }
        ServiceApplication app = applications.get(id);
        if(app.status == ApplicationStatus.APPROVED){
            System.out.println("already approved");
            return;
        }
        else{
            app.status = ApplicationStatus.APPROVED;
            System.out.println("application approved");
        }




    }
    public void search(String id){
        if(!applications.containsKey(id)){
            System.out.println("application not found");
            return;
        }
        else {
            System.out.println(applications.get(id));
        }


    }

    public void display(){
        if(applications.isEmpty()){
            System.out.println("no application");
            return;

        }


        for(ServiceApplication app:applications.values()){
            System.out.println(app);
        }


    }

}