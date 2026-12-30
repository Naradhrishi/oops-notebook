class InvalidMarksException extends RuntimeException{
    public InvalidMarksException(String msg){
        super(msg);
    }
}

class Marksheet{

    public int calculateGrade(int marks) throws InvalidMarksException{
        if(marks < 0 || marks > 100){
            throw new InvalidMarksException("Marks must be within 0 to 100 included.");

        }
        return 6;
    }
   
}

class UserDefinedException{
    public static void main(String[] args) {
        int gpa = 0;
        Marksheet m = new Marksheet();
        try{
            gpa = m.calculateGrade(101);

        }catch(InvalidMarksException e){
            System.out.println(e);
        }

        System.out.println("my GPA : "+ gpa);
    }
}