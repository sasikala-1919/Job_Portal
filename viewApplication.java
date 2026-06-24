
import java.util.*;
public void ViewApplicants(ArrayList<ApplicantDetails> applications) {
    for (ApplicantDetails ap : applications) {
        ap.viewApplicants();
    }
    if (applications.isEmpty()) {
        System.out.println("No applications");
        System.out.println("--------------------");
    }
}