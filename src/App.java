public class App {
    static void main(String[] args) {
        String phonenumber = "(a8)-(22222222)";
            if(PhoneNumber.validate(phonenumber)){
                System.out.println("Hop le");
            }
            else{
                System.out.println("khong hop le");
            }
    }
}
