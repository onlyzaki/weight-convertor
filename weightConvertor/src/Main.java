import java.util.Scanner;
import java.util.HashMap;
public class Main {
    public static void main(String[] args){
        // Declare variables:
        String weight;
        String oldWeightStr;
        String unit;

        int spaceIndex;
        double oldWeight;
        double newWeight;
        double conversion;

        HashMap<String, String> map = new HashMap<>();
        map.put("kgs", "lbs");
        map.put("lbs", "kgs");
        HashMap<String, Boolean> map2 = new HashMap<>();
        map2.put("break",true);
        map2.put("stop", true);
        HashMap<String, Double> map3 = new HashMap<>();
        map3.put("lbs", 2.20462);
        map3.put("kgs", 0.453592);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to this weight conversion app, by onlyzaki");
        while (true){
            System.out.print("enter the weight in Kgs/lbs: ");
            weight = scanner.nextLine().trim().toLowerCase();

            if (map2.containsKey(weight)){
                break;
            }
            if (!weight.contains("kgs") && !weight.contains("lbs")) {
                System.out.println("Invalid input, you should add a unit");


            } else if (!weight.contains(" ")) {
                System.out.println("Invalid input,please leave a space between num and unit!");
            } else {
                spaceIndex = weight.indexOf(" ");
                oldWeightStr = weight.substring(0, spaceIndex);
                unit = weight.substring(spaceIndex + 1);
                unit = map.get(unit);
                oldWeightStr = oldWeightStr.replace("," , ".");
                oldWeight = Double.parseDouble(oldWeightStr);
                conversion = map3.get(unit);
                newWeight = oldWeight * conversion;
                System.out.printf("new weight is: %.2f %s\n", newWeight, unit);
            }
        }
        scanner.close();
        System.out.println("Thank you for using my weight conversion app 🏋️, by onlyzaki");
    }
}