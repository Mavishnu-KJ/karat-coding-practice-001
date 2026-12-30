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


    }

}
