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

    static String loanName(int type){

        switch(type){
            case 1: return "Home Loan";
            case 2: return "Car Loan";
            case 3: return "Education Loan";
            case 4: return "Personal Loan";
            case 5: return "Business Loan";
        }

        return "";
    }

    static double interestRate(int type){

        switch(type){
            case 1: return 8.5;
            case 2: return 9.0;
            case 3: return 8.0;
            case 4: return 11.5;
            case 5: return 12.0;
        }

        return 10;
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
        }

        if(eligible){
            System.out.println("\nResult: ELIGIBLE");
        }
        else{

            System.out.println("\nResult: NOT ELIGIBLE");

            System.out.println("\nReason:");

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
}

public class Main {

    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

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

        System.out.println("\nProcessing Application...");

        System.out.println("\nLoan Type: "+LoanSystem.loanName(loanType));
        System.out.println("Applicant: "+name);
        System.out.println("Loan Amount: "+loanAmount);
        System.out.println("Tenure: "+tenure+" years");

        boolean eligible=LoanSystem.checkEligibility(a);

        if(eligible){

            double rate=LoanSystem.interestRate(loanType);

            double emi=LoanSystem.calculateEMI(loanAmount,rate,tenure);

            System.out.println("\nInterest Rate: "+rate+"%");
            System.out.println("Estimated EMI: "+Math.round(emi));
        }

        System.out.println("\nThank you for using Bank Loan Eligibility System");
    }
}
