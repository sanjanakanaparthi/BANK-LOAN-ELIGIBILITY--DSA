import java.util.*;

class Applicant {

    String name;
    int age;
    double income;
    int creditScore;
    double loanAmount;
    int tenure;
    int loanType;

    Applicant(String name,int age,double income,int creditScore,double loanAmount,int tenure,int loanType){

        this.name=name;
        this.age=age;
        this.income=income;
        this.creditScore=creditScore;
        this.loanAmount=loanAmount;
        this.tenure=tenure;
        this.loanType=loanType;
    }
}

class LoanSystem {

    // ---------------- HASHING ----------------
    // HashMap used for fast interest rate lookup
    static HashMap<Integer, Double> interestRates = new HashMap<>();

    static{
        interestRates.put(1,8.5);
        interestRates.put(2,9.0);
        interestRates.put(3,8.0);
        interestRates.put(4,11.5);
        interestRates.put(5,12.0);
    }

    static String loanName(int type){

        switch(type){
            case 1: return "Home Loan";
            case 2: return "Car Loan";
            case 3: return "Education Loan";
            case 4: return "Personal Loan";
            case 5: return "Business Loan";

            // -------- DEFAULT CASE ADDED --------
            default: return "Invalid Loan Type";
        }
    }

    static boolean checkEligibility(Applicant a){

        boolean eligible=true;
        ArrayList<String> reasons=new ArrayList<>();

        switch(a.loanType){

            case 1:

                if(a.age<21 || a.age>60){
                    reasons.add("Age must be between 21 and 60");
                    eligible=false;
                }

                if(a.income<30000){
                    reasons.add("Monthly income must be at least 30000");
                    eligible=false;
                }

                if(a.creditScore<700){
                    reasons.add("Credit score must be at least 700");
                    eligible=false;
                }

                if(a.tenure>30){
                    reasons.add("Tenure cannot exceed 30 years");
                    eligible=false;
                }

                break;

            case 2:

                if(a.age<21 || a.age>65){
                    reasons.add("Age must be between 21 and 65");
                    eligible=false;
                }

                if(a.income<20000){
                    reasons.add("Monthly income must be at least 20000");
                    eligible=false;
                }

                if(a.creditScore<700){
                    reasons.add("Credit score must be at least 700");
                    eligible=false;
                }

                if(a.tenure>7){
                    reasons.add("Car loan tenure cannot exceed 7 years");
                    eligible=false;
                }

                break;

            case 3:

                if(a.age<18){
                    reasons.add("Minimum age must be 18");
                    eligible=false;
                }

                if(a.creditScore<650){
                    reasons.add("Credit score must be at least 650");
                    eligible=false;
                }

                if(a.tenure>15){
                    reasons.add("Education loan tenure cannot exceed 15 years");
                    eligible=false;
                }

                break;

            case 4:

                if(a.age<21 || a.age>58){
                    reasons.add("Age must be between 21 and 58");
                    eligible=false;
                }

                if(a.income<25000){
                    reasons.add("Monthly income must be at least 25000");
                    eligible=false;
                }

                if(a.creditScore<700){
                    reasons.add("Credit score must be at least 700");
                    eligible=false;
                }

                if(a.tenure>6){
                    reasons.add("Personal loan tenure cannot exceed 6 years");
                    eligible=false;
                }

                break;

            case 5:

                if(a.age<25 || a.age>65){
                    reasons.add("Age must be between 25 and 65");
                    eligible=false;
                }

                if(a.income<50000){
                    reasons.add("Monthly income must be at least 50000");
                    eligible=false;
                }

                if(a.creditScore<750){
                    reasons.add("Credit score must be at least 750");
                    eligible=false;
                }

                if(a.tenure>10){
                    reasons.add("Business loan tenure cannot exceed 10 years");
                    eligible=false;
                }

                break;

            default:
                System.out.println("Invalid loan type selected.");
                return false;
        }

        if(eligible){

            System.out.println("\nResult: ELIGIBLE");
        }
        else{

            System.out.println("\nResult: NOT ELIGIBLE");

            System.out.println("\nReasons:");

            for(String r:reasons)
                System.out.println(r);
        }

        return eligible;
    }

    static double calculateEMI(double loanAmount,double rate,int tenure){

        double monthlyRate = rate / (12 * 100);
        int months = tenure * 12;

        double emi = (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return emi;
    }

    // ---------------- BUBBLE SORT ----------------
    // Sorting applicants by credit score
    static void sortApplicants(LinkedList<Applicant> list){

        for(int i=0;i<list.size()-1;i++){

            for(int j=0;j<list.size()-i-1;j++){

                if(list.get(j).creditScore < list.get(j+1).creditScore){

                    Applicant temp=list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }
    }

    // ---------------- LINEAR SEARCH ----------------
    // Searching applicant by name
    static Applicant searchApplicant(LinkedList<Applicant> list,String name){

        for(Applicant a:list){

            if(a.name.equalsIgnoreCase(name))
                return a;
        }

        return null;
    }
}

public class Main {

    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        // ---------------- LINKED LIST ----------------
        LinkedList<Applicant> applicants=new LinkedList<>();

        // ---------------- QUEUE ----------------
        Queue<Applicant> loanQueue=new LinkedList<>();

        // ---------------- STACK ----------------
        Stack<String> process=new Stack<>();

        System.out.println("------ Bank Loan Eligibility Checker ------");

        System.out.println("\nSelect Loan Type");
        System.out.println("1 Home Loan");
        System.out.println("2 Car Loan");
        System.out.println("3 Education Loan");
        System.out.println("4 Personal Loan");
        System.out.println("5 Business Loan");

        System.out.print("\nEnter choice: ");
        int loanType=sc.nextInt();
        sc.nextLine();

        // -------- INVALID INPUT CHECK --------
        if(loanType<1 || loanType>5){
            System.out.println("\nInvalid loan type selected.");
            System.out.println("Please restart the program and choose a valid option.");
            return;
        }

        System.out.println("\nEnter Customer Details");

        System.out.print("Name: ");
        String name=sc.nextLine();

        System.out.print("Age: ");
        int age=sc.nextInt();

        System.out.print("Monthly Income: ");
        double income=sc.nextDouble();

        System.out.print("Credit Score: ");
        int creditScore=sc.nextInt();

        System.out.print("Required Loan Amount: ");
        double loanAmount=sc.nextDouble();

        System.out.print("Loan Tenure (years): ");
        int tenure=sc.nextInt();

        Applicant a=new Applicant(name,age,income,creditScore,loanAmount,tenure,loanType);

        applicants.add(a);       // LinkedList insertion
        loanQueue.add(a);        // Queue enqueue

        System.out.println("\nProcessing Application...");

        Applicant current=loanQueue.poll();   // Queue dequeue

        System.out.println("\nLoan Type: "+LoanSystem.loanName(loanType));
        System.out.println("Applicant: "+current.name);

        boolean eligible=LoanSystem.checkEligibility(current);

        // ---------------- STACK ----------------
        process.push("Application Submitted");
        process.push("Verification");
        process.push("Approval");

        if(eligible){

            double rate=LoanSystem.interestRates.get(loanType);

            double emi=LoanSystem.calculateEMI(loanAmount,rate,tenure);

            System.out.println("\nInterest Rate: "+rate+"%");
            System.out.println("Estimated EMI: "+Math.round(emi));
        }

        // sorting applicants
        LoanSystem.sortApplicants(applicants);

        // searching applicant
        System.out.print("\nSearch Applicant Name: ");
        sc.nextLine();
        String searchName=sc.nextLine();

        Applicant result=LoanSystem.searchApplicant(applicants,searchName);

        if(result!=null)
            System.out.println("Applicant Found: "+result.name);
        else
            System.out.println("Applicant Not Found");

        System.out.println("\nProcessing Stages (Stack):");

        while(!process.isEmpty())
            System.out.println(process.pop());

        System.out.println("\nThank you for using Bank Loan Eligibility System");
    }
}
