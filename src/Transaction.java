import java.time.LocalDateTime;

public class Transaction {
    private TransactionType type;
    private long amount;
    private LocalDateTime timestamp;

    public Transaction(TransactionType type, long amount){
        this.type=type;
        this.amount=amount;
        this.timestamp=LocalDateTime.now();
    }

    @Override
    public String toString(){
        return  type + " : " + amount + " at " + timestamp;
    }

}
