package com.casestudy.cricket;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LeagueRepository repo = new LeagueRepository();
        List<Team> teams = repo.getTeams();
        List<Player> players = repo.getPlayers(teams);

        LeagueDao dao = new LeagueDaoImpl();

        Map<Long, Team> teamById = new java.util.HashMap<>();
        for (Team t : teams) {
            teamById.put(t.getId(), t);
        }

     
        System.out.println("=== 1. Players Grouped by Team ID ===");
        Map<Long, List<Player>> playersByTeamId = dao.groupPlayersByTeam(teams, players);
        for (Long teamId : playersByTeamId.keySet()) {
            Team team = teamById.get(teamId);
            String teamLabel = (team != null) ? team.getName() : "Unknown";
            System.out.println("Team ID " + teamId + " (" + teamLabel + "): " + playersByTeamId.get(teamId));
        }

        
        System.out.println("\n=== 2. Total Runs by Team ===");
        Map<String, Integer> totalRuns = dao.totalRunsByTeam(teams, players);
        for (Map.Entry<String, Integer> entry : totalRuns.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " runs");
        }

       
        System.out.println("\n=== 3. Top Scorer of the League ===");
        Player topScorer = dao.getTopScorer(players);
        System.out.println(topScorer);

        
        System.out.println("\n=== 4. Winning Team (Highest Total Runs) ===");
        String winner = dao.getWinningTeam(totalRuns);
        System.out.println("Winner: " + winner + " (" + totalRuns.get(winner) + " runs)");

      
        System.out.println("\n=== 5. Teams with No Players ===");
        for (Team t : teams) {
            List<Player> teamPlayers = dao.getPlayersByTeam(players, t.getId());
            if (teamPlayers.isEmpty()) {
                System.out.println(t);
            }
        }

      
        System.out.println("\n=== 6. Top Scorer of Each Team (Bonus) ===");
        for (Team t : teams) {
            List<Player> teamPlayers = dao.getPlayersByTeam(players, t.getId());
            Player teamTopScorer = dao.getTopScorer(teamPlayers);
            if (teamTopScorer != null) {
                System.out.println(t.getName() + " -> " + teamTopScorer.getName() + " (" + teamTopScorer.getRuns() + " runs)");
            } else {
                System.out.println(t.getName() + " -> No players");
            }
        }
    }
}