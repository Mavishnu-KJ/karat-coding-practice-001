package karatpractice001;

import java.util.*;

public class MainClassForKaratPractice001 {

    /*

    Problem #1: Badge Access Logs
Part 1: Mismatched Entries and Exits
You are given a list of badge records for employees entering and exiting a secure room. Each record consists of [employeeName, action], where action is either "enter" or "exit".
At the beginning of the day, the room is empty. At the end of the day, the room should also be empty.
Write a function that returns two collections (in any order, without duplicates):

    All employees who entered the room without a matching exit (i.e., still inside at the end of the day, or entered twice in a row without exiting).
    All employees who exited the room without a matching entry (i.e., exited when the room was empty, or exited twice in a row without entering).

Example Input:

records = [
  ["Martha",   "exit"],
  ["Paul",     "enter"],
  ["Martha",   "enter"],
  ["Martha",   "exit"],
  ["Jennifer", "enter"],
  ["Paul",     "enter"],
  ["Curtis",   "exit"],
  ["Curtis",   "enter"],
  ["Paul",     "exit"],
  ["Martha",   "enter"],
  ["Martha",   "exit"],
  ["Jennifer", "exit"],
  ["Paul",     "enter"],
  ["Paul",     "enter"],
  ["Martha",   "exit"]
]

Expected Output:

    Entered without exit: ["Curtis", "Paul"] (Curtis entered at the end and never exited; Paul entered twice in a row)
    Exited without enter: ["Martha", "Curtis", "Paul"] (Martha exited first and at the end; Curtis exited first; Paul exited after two enters, leaving an unmatched state depending on rule—note: clarify with interviewer whether a double-enter resets state to "inside")


    */

    /*
    PART 2

    Part 2: Frequent Access Within 1 Hour (Follow-Up)
    You are now given a list of [employeeName, timestamp] records representing badge-in times only, in 24-hour military format (e.g., "1315" means 1:15 PM, "830" means 8:30 AM). Note that the input list is not guaranteed to be sorted.
    Find all employees who badged into the room 3 or more times within any 1-hour period (inclusive, e.g., 1300 to 1400 counts as within 1 hour). Return a map of each qualifying employee to any one qualifying 1-hour window of timestamps (in ascending order).
    Example Input:

    badge_times = [
      ["Paul",     "1355"],
      ["Jennifer", "1910"],
      ["John",      "835"],
      ["John",      "830"],
      ["Paul",     "1315"],
      ["John",     "1615"],
      ["John",     "1640"],
      ["Paul",     "1405"],
      ["John",      "855"],
      ["John",      "930"],
      ["John",      "915"],
      ["John",      "730"],
      ["John",      "940"],
      ["Jennifer", "1335"],
      ["Jennifer",  "730"],
      ["John",     "1630"],
      ["Jennifer",    "5"]
    ]


    Expected Output:
    {
      "John": ["830", "835", "855", "915", "930"], // or ["835", "855", "915", "930"] or ["1615", "1630", "1640"]
      "Paul": ["1315", "1355", "1405"]
    }

    */

    public static Map<String, List<String>> findMismatches(List<String[]> listOfStringArrayRecords){

        //InsideMap, true means inside ODC, false means not inside ODC
        Map<String, Boolean> insideMap = new HashMap<>();

        Set<String> enteredWithoutExitSetOfString = new HashSet<>();
        Set<String> exitedWithoutEnterSetOfString = new HashSet<>();

        //Track the state of employees
        for(String[] stringArrayRecord : listOfStringArrayRecords){

            String employeeName = stringArrayRecord[0];
            String employeeAction = stringArrayRecord[1];

            Boolean isEmployeeCurrentlyInside = insideMap.getOrDefault(employeeName, false);




            if(employeeAction.equals("enter")){

                //Entered twice in a row
                if(isEmployeeCurrentlyInside){
                    enteredWithoutExitSetOfString.add(employeeName);
                }

                insideMap.put(employeeName, true);
            }else if(employeeAction.equals("exit")){

                //Exited when he is not inside
                if(!isEmployeeCurrentlyInside){
                    exitedWithoutEnterSetOfString.add(employeeName);
                }

                //Exited after twice enter
                if(enteredWithoutExitSetOfString.contains(employeeName)){
                    exitedWithoutEnterSetOfString.add(employeeName);
                }

                insideMap.put(employeeName, false);
            }


        }

        //Check if the employee is inside at EOD
        for(Map.Entry<String, Boolean> entry : insideMap.entrySet()){

            if(entry.getValue()){
                enteredWithoutExitSetOfString.add(entry.getKey());
            }

        }

        //resultMap
        Map<String, List<String>> resultMap = new HashMap<>();
        resultMap.put("enteredWithOutExit", new ArrayList<>(enteredWithoutExitSetOfString));
        resultMap.put("exitedWithoutEnter", new ArrayList<>(exitedWithoutEnterSetOfString));

        return resultMap;
    }

    public static Map<String, List<String>> findFrequentBadges(List<String[]> listOfStringArrayBadge){

        //Form the Map. Employee -> ListOfTimeStamp
        Map<String, List<String>> employeeToListOfTimeStampMap = new HashMap<>();

        for(String[] stringArrayBadge : listOfStringArrayBadge){

            String employeeName = stringArrayBadge[0];
            String timeStampString = stringArrayBadge[1];

            employeeToListOfTimeStampMap.computeIfAbsent(employeeName, k -> new ArrayList<>())
                    .add(timeStampString);

        }

        //Result Map : Employee -> QualifyingWindow
        Map<String, List<String>> resultMap = new HashMap<>();

        //Iterate the employeeToListOfTimeStampMap, do sorting for timestamp and then use sliding window approach
        for(Map.Entry<String, List<String>> entry : employeeToListOfTimeStampMap.entrySet()){


            //John -> 830, 850, 870
            String employeeName = entry.getKey();
            List<String> listOfTimeStampString = entry.getValue();

            //[0] -> String timeStampString, [1] -> int Minutes
            List<String[]> listOfTimeStampStringArray = new ArrayList<>();

            for(String timeStampString : listOfTimeStampString){

                int minutes = convertTimeStampIntoMinutes(timeStampString);

                listOfTimeStampStringArray.add(new String[]{timeStampString, String.valueOf(minutes)});

            }

            //Sorting
            listOfTimeStampStringArray.sort(Comparator.comparingInt(a -> Integer.parseInt(a[1])));

            //Sliding window approach
            //John -> 830, 850, 870
            int left = 0;
            for(int right=0; right < listOfTimeStampStringArray.size(); right++){

                int leftMinutes = Integer.parseInt(listOfTimeStampStringArray.get(left)[1]);
                int rightMinutes = Integer.parseInt(listOfTimeStampStringArray.get(right)[1]);

                while(rightMinutes - leftMinutes > 60){
                    left++;
                    leftMinutes = Integer.parseInt(listOfTimeStampStringArray.get(left)[1]);
                }

                //window size : right - left + 1
                if(right-left+1 >=3){
                    //Qualifying window found
                    List<String> qualifyingWindow = new ArrayList<>();

                    for(int i=left; i<=right; i++){
                        qualifyingWindow.add(listOfTimeStampStringArray.get(i)[0]);
                    }

                    Collections.sort(qualifyingWindow);

                    resultMap.put(employeeName, qualifyingWindow);
                    break; //Since one valid window is found

                }



            }


        }

        return resultMap;



    }

    //1350 -> 13*60 + 50
    private static int convertTimeStampIntoMinutes(String timeStampString){

        int length = timeStampString.length();

        if(length <=2){
            return Integer.parseInt(timeStampString);
        }

        int hours = Integer.parseInt(timeStampString.substring(0, length-2));
        int minutes = Integer.parseInt(timeStampString.substring(length-2));

        return hours*60 + minutes;

    }

    public static void main(String[] args){

        System.out.println("MainClassForKaratPractice001");

        //Part 1
        //LISTEN
        List<String[]> listOfStringArrayRecord = Arrays.asList(
                new String[]{"Martha",   "exit"},
        new String[]{"Paul",     "enter"},
        new String[]{"Martha",   "enter"},
        new String[]{"Martha",   "exit"},
        new String[]{"Jennifer", "enter"},
        new String[]{"Paul",     "enter"},
        new String[]{"Curtis",   "exit"},
        new String[]{"Curtis",   "enter"},
        new String[]{"Paul",     "exit"},
        new String[]{"Martha",   "enter"},
        new String[]{"Martha",   "exit"},
        new String[]{"Jennifer", "exit"},
        new String[]{"Paul",     "enter"},
        new String[]{"Paul",     "enter"},
        new String[]{"Martha",   "exit"}
        );

        Map<String, List<String>> part1ResultMap = findMismatches(listOfStringArrayRecord);
        System.out.println("PART 1 RESULT");
        System.out.println(part1ResultMap);

        //Time complexity : O(n), Space Complexity : O(u)
        //n - number of records, u - number of unique employees

        //PART 2
        //LISTEN
        List<String[]> listOfStringArrayBadge = Arrays.asList(
                new String[] {"Paul",     "1355"},
                new String[] {"Jennifer", "1910"},
                new String[] {"John",      "835"},
                new String[] {"John",      "830"},
                new String[] {"Paul",     "1315"},
                new String[] {"John",     "1615"},
                new String[] {"John",     "1640"},
                new String[] {"Paul",     "1405"},
                new String[] {"John",      "855"},
                new String[] {"John",      "930"},
                new String[] {"John",      "915"},
                new String[] {"John",      "730"},
                new String[] {"John",      "940"},
                new String[] {"Jennifer", "1335"},
                new String[] {"Jennifer",  "730"},
                new String[] {"John",     "1630"},
                new String[] {"Jennifer",    "5"}
        );

        Map<String, List<String>> part2ResultMap = findFrequentBadges(listOfStringArrayBadge);
        System.out.println("PART 2 RESULT");
        for(Map.Entry<String, List<String>> entry : part2ResultMap.entrySet()){
            System.out.println(entry.getKey()+" - "+entry.getValue());
        }
        //Time Complexity : O(n log n) because sorting domination
        //Space Complexity : O(n)

    }

}
