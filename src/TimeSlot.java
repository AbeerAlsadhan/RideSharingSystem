
public class TimeSlot implements ITimeSlot{
    
    private final IDateTime Start;
    private final IDateTime End ;

    public TimeSlot(IDateTime start , IDateTime end) {
        if(start.compareTo(end)>=0)
            throw new IllegalArgumentException("start date after end");
        
     this.Start=start;
     this.End=end;
    }
    
    @Override
    public IDateTime getStart(){
       return Start ;
    }
    
    @Override
    public IDateTime getEnd(){
      return End;  
    }

    @Override
    public int compareTo(ITimeSlot other) {
     if(this.End.compareTo(other.getStart())<=0)
         return -1;
     else
         if(this.Start.compareTo(other.getEnd())>=0)
         return 1;
     
     return 0;
     
    }
    
    @Override
    public String toString(){
        return "["+Start.format()+","+End.format()+")";
    }
    
    
}
