import java.util.*;

public class FriendsMapExample {

    // a. create HashMap (Person -> List of friends)
    private static Map<String, List<String>> friendsMap = new HashMap<>();

    // b. add friendship (both directions)
    public static void addFriend(String person1, String person2) {
        // Add person1 -> person2
        friendsMap.putIfAbsent(person1, new ArrayList<>());
        if (!friendsMap.get(person1).contains(person2)) {
            friendsMap.get(person1).add(person2);
        }

        // add person2 -> person1
        friendsMap.putIfAbsent(person2, new ArrayList<>());
        if (!friendsMap.get(person2).contains(person1)) {
            friendsMap.get(person2).add(person1);
        }
    }

    // c. remove friendship (both directions)
    public static void removeFriend(String person1, String person2) {
        if (friendsMap.containsKey(person1)) {
            friendsMap.get(person1).remove(person2);
        }

        if (friendsMap.containsKey(person2)) {
            friendsMap.get(person2).remove(person1);
        }
    }

    //  method to print the map
    public static void printMap() {
        for (String person : friendsMap.keySet()) {
            System.out.println(person + " -> " + friendsMap.get(person));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // add friendships
        addFriend("Ali", "Sadi");
        addFriend("Ali", "John");
        addFriend("Sadi", "Emma");

        System.out.println("After adding friends:");
        printMap();

        // remove friendship
        removeFriend("Ali", "Sadi");

        System.out.println("After removing Ali - Sadi:");
        printMap();
    }
}