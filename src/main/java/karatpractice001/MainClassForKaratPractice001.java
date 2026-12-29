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

    public static void main(String[] args){

        System.out.println("MainClassForKaratPractice001");

        //Part 1
        //LISTEN
        List<String[]> listOfStringArrayRecords = Arrays.asList(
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

        Map<String, List<String>> part1ResultMap = findMismatches(listOfStringArrayRecords);
        System.out.println("PART 1 RESULT");
        System.out.println(part1ResultMap);

        //Time complexity : O(n), Space Complexity : O(u)
        //n - number of records, u - number of unique employees


    }

}
