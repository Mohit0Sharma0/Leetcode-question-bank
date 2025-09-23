import java.util.*;

public class RandomTeams{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of players: ");
        int totalPlayers = sc.nextInt();
        System.out.print("Enter number of players per team: ");
        int teamSize = sc.nextInt();
        sc.nextLine(); 
        List<String> players = new ArrayList<>();
        for (int i = 1; i <= totalPlayers; i++) {
            System.out.print("Enter name of player " + i + ": ");
            players.add(sc.nextLine());
        }
        Collections.shuffle(players);
        int teamCount = 1;
        for (int i = 0; i < players.size(); i += teamSize) {
            List<String> team = players.subList(i, Math.min(i + teamSize, players.size()));
            System.out.println("Team " + teamCount + ": " + team);
            teamCount++;
        }
        sc.close();
    }
}
