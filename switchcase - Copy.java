public class switchcase {
    public static void main(String[] args) {

        String day = "Tue";
        {
            switch (day) {
                case "Mon":
                    System.out.println("It is monday");
                    break;
                case "Tue":
                    System.out.println("It is tuesday");
                    break;
                case "Wed":
                    System.out.println("It is Wednesday");
                    break;
                case "Thus":
                    System.out.println("It is Thusday");
                    break;
                default:
                    System.out.println("No day");
                    break;
            }
        }
    }
}
