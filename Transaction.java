/**
 * @author sreek
 **/
public record Transaction(String type,double amount,String currency) {
    public static Transaction of(String type,double amount,String currency){
        if(amount>0.0)
            return new Transaction(type,amount,currency);
        return null;
    }
    public static double calculateValue(Object ob){
        if(ob instanceof Transaction(String type,double amount,String currency)){
            if(type.equalsIgnoreCase("DEPOSIT"))
                return amount;
            if(type.equalsIgnoreCase("WITHDRAWAL"))
                return -1*amount;
        }
        return 0.0;
    }

        public static void main(String[] args){
            Transaction validT = Transaction.of("WITHDRAWAL", 500.00, "USD");
            System.out.println(Transaction.calculateValue(validT)); // Output: -500.0
        }

}
