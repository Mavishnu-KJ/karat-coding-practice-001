package karatpractice003;

import java.util.*;

public class MainClassForKaratPractice003 {

    /*
    003. Parent-Child Relationships (Ancestors)
Part 1: Return individuals with 0 parents and individuals with 1 parent from [parent, child] pairs.
Part 2: Check if two individuals share a common ancestor (or find the earliest ancestor).
Problem #003: Parent-Child Relationships (Ancestors)
Part 1: Individuals With 0 Parents and 1 Parent
Suppose we have some input data describing a graph of relationships between parents and children over multiple generations. The data is formatted as a list of (parent, child) pairs, where each individual is assigned a unique positive integer identifier.
For example, in this diagram, 3 is a child of 1 and 2, and 5 is a child of 4:
1   2     14       15
 \ /      |        |
  3       4        13
   \     /|\       |
    \   5 8 \      12
     \ / \   \    /
      6   7    9
               |
               11


Write a function that takes this data as input and returns two collections:

    One containing all individuals with zero known parents.
    One containing all individuals with exactly one known parent.

Sample Input:
pairs = [
  [1, 3], [2, 3], [3, 6], [5, 6], [5, 7], [4, 5],
  [4, 8], [4, 9], [9, 11], [14, 4], [13, 12], [12, 9],
  [15, 13]
]

Expected Output (in any order):

    Zero parents: [1, 2, 14, 15]
    One parent: [4, 5, 7, 8, 11, 12, 13]

(Tip: Remember to track all unique nodes—both parents and children—in a Set<Integer> so nodes that only appear as parents with 0 incoming edges aren't missed!)

Part 2: Do Two Individuals Share a Common Ancestor? (Follow-Up)
Write a function that takes the graph (pairs) and two individual IDs as input, and returns true if they share at least one common ancestor, or false otherwise.
(Note: An individual is not considered an ancestor of themselves. For example, for 1 and 3, even though 1 is a parent of 3, they do not share a common ancestor unless 1 and 3 both have another common ancestor above 1.)
Sample Test Cases (using the diagram above):
pairs = [
  [1, 3], [2, 3], [3, 6], [5, 6],
  [5, 7], [4, 5], [4, 8], [4, 9], [9, 11]
]


    hasCommonAncestor(pairs, 3, 8) \(\rightarrow \) false
    hasCommonAncestor(pairs, 5, 8) \(\rightarrow \) true (both have parent 4)
    hasCommonAncestor(pairs, 6, 8) \(\rightarrow \) true (both share ancestor 4)
    hasCommonAncestor(pairs, 6, 9) \(\rightarrow \) true (both share ancestor 4)
    hasCommonAncestor(pairs, 1, 3) \(\rightarrow \) false (a person is not their own ancestor)
    hasCommonAncestor(pairs, 3, 1) \(\rightarrow \) false
    hasCommonAncestor(pairs, 7, 11) \(\rightarrow \) true (both share ancestor 4)
    hasCommonAncestor(pairs, 6, 5) \(\rightarrow \) true (both share ancestor 4)
    hasCommonAncestor(pairs, 5, 6) \(\rightarrow \) true

     */

    public static Boolean hasCommonAncestor(List<int[]> listOfIntArrayPair, Integer node1, Integer node2){


        //Group the child by parent list
        Map<Integer, List<Integer>> childToParentListMap = new HashMap<>();

        //for loop 1 - start
        for(int[] intArrayPair : listOfIntArrayPair){
            int parent = intArrayPair[0];
            int child = intArrayPair[1];

            childToParentListMap.computeIfAbsent(
                    child, k -> new ArrayList<>())
                    .add(parent);

        }
        //for loop 1 - end

        Set<Integer> setOfIndividualAncestorForNode1 = new HashSet<>();
        Set<Integer> setOfIndividualAncestorForNode2 = new HashSet<>();

        /*
        //for loop 2 - start
        for(Map.Entry<Integer, List<Integer>> entry : childToParentListMap.entrySet()){

            if(entry.getKey().equals(node1)){

                List<Integer> integerList1 = entry.getValue();
                for(Integer integer : integerList1){
                    setOfIndividualAncestorForNode1.add(integer);
                }

            }

            if(entry.getKey().equals(node2)){

                List<Integer> integerList2 = entry.getValue();
                for(Integer integer : integerList2){
                    setOfIndividualAncestorForNode2.add(integer);
                }

            }
        }
        //for loop 2 - end
        */

        collectCommonAncestor(childToParentListMap, node1, setOfIndividualAncestorForNode1);
        collectCommonAncestor(childToParentListMap, node2, setOfIndividualAncestorForNode2);

        //for loop 3 - start
        for(Integer integer : setOfIndividualAncestorForNode1){

            if(setOfIndividualAncestorForNode2.contains(integer)){
                return true; //Common ancestor found
            }

        }
        //for loop 3 - end

        return false;

    }

    //DFS - Recursive method
    public static Set<Integer> collectCommonAncestor(Map<Integer, List<Integer>> childToParentListMap,
                                                     Integer node,
                                                     Set<Integer> setOfIndividualAncestorForNode){

        //for loop - start
        for(Map.Entry<Integer, List<Integer>> entry : childToParentListMap.entrySet()){

            if(entry.getKey().equals(node)){
                List<Integer> parentList = entry.getValue();
                //inner for loop - start
                for(Integer parent : parentList){
                    if(!setOfIndividualAncestorForNode.contains(parent)){
                        setOfIndividualAncestorForNode.add(parent);

                        //Also find grand parents via recursive call
                        collectCommonAncestor(childToParentListMap, parent, setOfIndividualAncestorForNode);
                    }
                }
                //inner for loop - end
            }

        }
        //for loop - end

        return setOfIndividualAncestorForNode;

    }

    public static Map<String, List<Integer>> findIndividualParentMap(List<int[]> listOfIntArrayPair){

        //Parent count map
        //HashMap, key - child, value - parent count
        Map<Integer, Integer> parentCountMap = new HashMap<>();
        Set<Integer> setOfIndividualInteger = new HashSet<>();


        //for loop - start
        /*
        new int[] {1, 3},
        new int[] {2, 3},
         */


        for(int[] intArrayPair : listOfIntArrayPair){
            int parent = intArrayPair[0];
            int child = intArrayPair[1];

            parentCountMap.put(child,
                    parentCountMap.getOrDefault(child, 0) + 1);

            //Record the individual nodes
            setOfIndividualInteger.add(parent);
            setOfIndividualInteger.add(child);
        }
        //for loop - end

        //result map
        Map<String, List<Integer>> resultMap = new HashMap<>();

        //for loop - start
        for(Integer individualInteger : setOfIndividualInteger){

            int parentCount = parentCountMap.getOrDefault(individualInteger, 0);

            if(parentCount == 0){
                resultMap.computeIfAbsent("IndividualWithZeroParents", k-> new ArrayList())
                        .add(individualInteger);
            }else if(parentCount == 1){
                resultMap.computeIfAbsent("IndividualWithOneParent", k -> new ArrayList<>())
                        .add(individualInteger);
            }
        }
        //for loop - end

        return resultMap;

    }
    public static void main(String[] args){

        System.out.println("MainClassForKaratPractice003");

        List<int[]> listOfIntArrayPair = Arrays.asList(
                new int[] {1, 3},
                new int[] {2, 3},
                new int[] {3, 6},
                new int[] {5, 6},
                new int[] {5, 7},
                new int[] {4, 5},
                new int[] {4, 8},
                new int[] {4, 9},
                new int[] {9, 11},
                new int[] {14, 4},
                new int[] {13, 12},
                new int[] {12, 9},
                new int[] {15, 13}
        );

        //Part 1
        Map<String, List<Integer>> part1ResultMap = findIndividualParentMap(listOfIntArrayPair);

        System.out.println("PART 1 RESULT");
        System.out.println("IndividualWithZeroParents : "+part1ResultMap.get("IndividualWithZeroParents"));
        System.out.println("IndividualWithOneParent : "+part1ResultMap.get("IndividualWithOneParent"));
        //Time Complexity : O(n) - n is number of pairs
        //Space Complexity : O(u), here n is number of individual nodes

        //Part 2
        Boolean part2Result_1 = hasCommonAncestor(listOfIntArrayPair, 3,8);
        Boolean part2Result_2 = hasCommonAncestor(listOfIntArrayPair, 5,8);
        Boolean part2Result_3 = hasCommonAncestor(listOfIntArrayPair, 6,8);
        Boolean part2Result_4 = hasCommonAncestor(listOfIntArrayPair, 6,9);
        Boolean part2Result_5 = hasCommonAncestor(listOfIntArrayPair, 1,3);
        Boolean part2Result_6 = hasCommonAncestor(listOfIntArrayPair, 3,1);
        Boolean part2Result_7 = hasCommonAncestor(listOfIntArrayPair, 7,11);
        Boolean part2Result_8 = hasCommonAncestor(listOfIntArrayPair, 6,5);
        Boolean part2Result_9 = hasCommonAncestor(listOfIntArrayPair, 5,6);

        System.out.println("PART 2 RESULT");
        System.out.println("part2Result_1 : "+part2Result_1);//false
        System.out.println("part2Result_2 : "+part2Result_2);//true
        System.out.println("part2Result_3 : "+part2Result_3);//true
        System.out.println("part2Result_4 : "+part2Result_4);//true
        System.out.println("part2Result_5 : "+part2Result_5);//false
        System.out.println("part2Result_6 : "+part2Result_6);//false
        System.out.println("part2Result_7 : "+part2Result_7);//true
        System.out.println("part2Result_8 : "+part2Result_8);//true
        System.out.println("part2Result_9 : "+part2Result_9);//true
        //Time Complexity : O(n + u), here n is number of pairs, u is unique individuals
        //Space complexity : O(u), u is unique individuals




    }

}
