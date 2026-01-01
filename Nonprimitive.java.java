class Nonprimitive{
    enum Day{
    Monday,Tuesday,Wednesday;
}
    public static void main(String[] args){
        String a="Yuva";
        int[] numbers={10,20,30};
        Day sc=Day.Monday;
    System.out.println("User name:"+a);
     System.out.println("Numbers:");
     for(int i=0;i<numbers.length;i++){
         System.out.println(numbers[i]);
     }
    System.out.println("DAY:"+sc);
        
    }
}-