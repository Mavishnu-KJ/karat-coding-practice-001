package karatpractice002;

import java.util.*;

public class MainClassForKaratPractice002 {

    /*
    002. Subdomain Visit Count & Contiguous Browsing History
    Part 1: Calculate total visit counts for every domain and subdomain from log strings.
    Part 2: Find the longest contiguous sequence of URLs visited by two users.
    Problem #002: Subdomain Visit Count & Contiguous Browsing History
    Part 1: Total Subdomain Visit Counts
    You are given a list of strings counts, where each string represents a visit count paired with a domain name in the format "count,domain" (or "count domain"). A domain consists of one or more labels separated by dots (.).
    When a domain like "leetcode.com" is visited, it implicitly counts as a visit to all its parent domains as well: "leetcode.com", "leetcode.com", and "com".
    Write a function that calculates the total visit count for every domain and subdomain and returns the result as a Map<String, Integer> (or List<String> formatted as "count domain").
    Example Input:
    counts = [
      "900,google.com",
      "60,yahoo.com",
      "10,yahoo.com",
      "40,yahoo.com",
      "300,yahoo.com",
      "10,stackoverflow.com",
      "20,overflow.com",
      "5,com.com",
      "2,en.wikipedia.org",
      "1,m.wikipedia.org",
      "1,mobile.sports",
      "1,google.co.uk"
    ]

    Expected Output:

    {
      "com": 1345,
      "google.com": 900,
      "stackoverflow.com": 10,
      "overflow.com": 20,
      "yahoo.com": 410,
      "yahoo.com": 60,
      "yahoo.com": 10,
      "yahoo.com": 50,
      "com.com": 5,
      "org": 3,
      "wikipedia.org": 3,
      "en.wikipedia.org": 2,
      "m.wikipedia.org": 1,
      "mobile.sports": 1,
      "sports": 1,
      "uk": 1,
      "co.uk": 1,
      "google.co.uk": 1
    }

    (Note: Pay attention to "5,com.com"—both "com.com" and "com" get +5, so you must iterate by dot positions rather than string .replace().

    */

    /*
    Part 2: Longest Contiguous Browsing History (Follow-Up)
    We have some clickstream data that we gathered on our client's website. Using cookies, we collected snippets of users' anonymized URL histories while they browsed the site. The histories are in chronological order, and no URL was visited more than once per person.
    Write a function that takes two users' browsing histories as input (List<String> user1, List<String> user2) and returns the longest contiguous sequence of URLs that appears in both users' histories. If there is no shared sequence, return an empty list [].
    Example Inputs:
    user0 = ["/start", "/green", "/blue", "/pink", "/register", "/orange", "/one/two"]
    user1 = ["/start", "/pink", "/register", "/orange", "/red", "a"]
    user2 = ["a", "/one", "/two"]
    user3 = ["/pink", "/orange", "/yellow", "/plum", "/blue", "/tan", "/red", "/amber", "/HotRodPink", "/CornflowerBlue", "/LightGoldenRodYellow", "/BritishRacingGreen"]
    user4 = ["/pink", "/orange", "/amber", "/BritishRacingGreen", "/plum", "/blue", "/tan", "/red", "/lavender", "/HotRodPink", "/CornflowerBlue", "/LightGoldenRodYellow"]
    user5 = ["a"]
    user6 = ["/pink", "/orange", "/six", "/plum", "/seven", "/tan", "/red", "/amber"]

    Sample Test Cases:

        findContiguousHistory(user0, user1) \(\rightarrow \) ["/pink", "/register", "/orange"]
        findContiguousHistory(user0, user2) \(\rightarrow \) [] (note: "/one/two" is not equal to "/one", "/two")
        findContiguousHistory(user2, user1) \(\rightarrow \) ["a"]
        findContiguousHistory(user5, user2) \(\rightarrow \) ["a"]
        findContiguousHistory(user3, user4) \(\rightarrow \) ["/plum", "/blue", "/tan", "/red"]
        findContiguousHistory(user4, user3) \(\rightarrow \) ["/plum", "/blue", "/tan", "/red"]
        findContiguousHistory(user3, user6) \(\rightarrow \) ["/tan", "/red", "/amber"]

    */

    public static List<String> findContiguousHistory(List<String> user1List, List<String> user2List){

        //user1 = ["/start", "/green", "/blue", "/pink", "/register", "/orange", "/one/two"]
        //user2 = ["/start", "/pink", "/register", "/orange", "/red", "a"]

        int m = user1List.size();
        int n = user2List.size();

        //DP 2D array
        int[][] dp = new int[m+1][n+1];

        //Tracking and filling DP
        int maxLength = 0;
        int endIndexInUser1 = 0;

        /*
                " "          start   pink    register    orange  red    a
        ""       0              0       0       0           0       0   0
        start                   1
        green
        blue
        pink                            1
        register                                2
        orange                                              3
        one/two

        */

        //for loop - start
        for(int i=1; i<=m; i++){

            for(int j=1; j<=n; j++){

                if(user1List.get(i-1).equals(user2List.get(j-1))){
                    dp[i][j] = dp[i-1][j-1] + 1;
                }

                if(dp[i][j] > maxLength){
                    maxLength = dp[i][j];
                    endIndexInUser1 = i;
                }

            }

        }
        //for loop - end

        //Result list
        List<String> resultList = new ArrayList<>();

        for(int i=endIndexInUser1-maxLength; i<endIndexInUser1; i++){
            resultList.add(user1List.get(i));
        }

        return resultList;
    }

    public static Map<String, Integer> countDomainVisits(List<String> listOfCountWithDomainString){

        //LISTEN

        //resultMap - domain, count
        Map<String, Integer> domainCountMap = new HashMap<>();

        //Iterate the listOfCountWithDomainString - start
        for(String countWithDomainString : listOfCountWithDomainString){

            //Split the count and domain : 900,google.com
            String[] countWithDomainStringArray = countWithDomainString.split("[, ]"); //[900, google.com]

            int domainCount = Integer.parseInt(countWithDomainStringArray[0]); //900
            String domainString = countWithDomainStringArray[1]; //google.com

            //Split the domainString into domains
            String[] domainStringArray = domainString.split("\\.");//[google, com]

            //Iterate the domainStringArray, right to left

            String currentDomainString = "";
            for(int i=domainStringArray.length - 1; i>=0; i--){

                if(currentDomainString.isEmpty()){
                    currentDomainString = domainStringArray[i]; //com
                }else{
                    currentDomainString = currentDomainString + "." + domainStringArray[i]; //google.com
                }

                domainCountMap.put(currentDomainString,
                        domainCountMap.getOrDefault(currentDomainString,0) + domainCount);

            }

        }
        //Iterate the listOfCountWithDomainString - end

        return domainCountMap;

    }

    public static void main(String[] args){

        System.out.println("MainClassForKaratPractice002");

        List<String> listOfCountWithDomainString = Arrays.asList(
                "900,google.com",
                "60,yahoo.com",
                "10,yahoo.com",
                "40,yahoo.com",
                "300,yahoo.com",
                "10,stackoverflow.com",
                "20,overflow.com",
                "5,com.com",
                "2,en.wikipedia.org",
                "1,m.wikipedia.org",
                "1,mobile.sports",
                "1,google.co.uk"
        );

        Map<String, Integer> part1ResultMap = countDomainVisits(listOfCountWithDomainString);
        System.out.println("PART 1 RESULT");
        part1ResultMap.forEach((domain, vistCount) -> {
            System.out.println(domain+" : "+vistCount);
        });
        //Time Complexity : O(n*l), n - number of Strings, l-average number of domains/subdomains
        //Space Complexity : O(u), u - number of unique domains/subdomains

        //PART 2
        //LISTEN
        List<String> listOfStringsInUser0 = Arrays.asList(
                "/start", "/green", "/blue", "/pink", "/register", "/orange", "/one/two"
        );

        List<String> listOfStringsInUser1 = Arrays.asList(
                "/start", "/pink", "/register", "/orange", "/red", "a"
        );

        List<String> listOfStringsInUser2 = Arrays.asList(
                "a", "/one", "/two"
        );

        List<String> listOfStringsInUser3 = Arrays.asList(
                "/pink", "/orange", "/yellow", "/plum", "/blue", "/tan", "/red", "/amber", "/HotRodPink", "/CornflowerBlue", "/LightGoldenRodYellow", "/BritishRacingGreen"
        );

        List<String> listOfStringsInUser4 = Arrays.asList(
                "/pink", "/orange", "/amber", "/BritishRacingGreen", "/plum", "/blue", "/tan", "/red", "/lavender", "/HotRodPink", "/CornflowerBlue", "/LightGoldenRodYellow"
        );

        List<String> listOfStringsInUser5 = Arrays.asList(
                "a"
        );

        List<String> listOfStringsInUser6 = Arrays.asList(
                "/pink", "/orange", "/six", "/plum", "/seven", "/tan", "/red", "/amber"
        );


        List<String> part2ResultList = findContiguousHistory(listOfStringsInUser0, listOfStringsInUser1);
        System.out.println("PART 2 RESULT");
        System.out.println(part2ResultList);
        //Time Complexity : O(m*n)
        //Space Complexity : O(m*n)

        List<String> part2ResultList1 = findContiguousHistory(listOfStringsInUser0, listOfStringsInUser2);
        System.out.println("PART 2 RESULT");
        System.out.println(part2ResultList1);

    }

}
