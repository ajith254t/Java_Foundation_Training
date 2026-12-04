package com.casestudy.cricket;

import java.util.*;

public class LeagueDaoImpl implements LeagueDao {

    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {
        List<Player> result = new ArrayList<>();
        if (pList == null) {
            return result;
        }
        for (Player p : pList) {
            if (p.getTeam() != null && p.getTeam().getId() == teamId) {
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
        Map<Long, List<Player>> grouped = new LinkedHashMap<>();
        if (tList != null) {
            for (Team t : tList) {
                grouped.put(t.getId(), new ArrayList<>());
            }
        }
        if (pList != null) {
            for (Player p : pList) {
                if (p.getTeam() != null) {
                    long tId = p.getTeam().getId();
                    grouped.computeIfAbsent(tId, k -> new ArrayList<>()).add(p);
                }
            }
        }
        return grouped;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {
        Map<String, Integer> totals = new LinkedHashMap<>();
        if (tList != null) {
            for (Team t : tList) {
                totals.put(t.getName(), 0);
            }
        }
        if (pList != null) {
            for (Player p : pList) {
                if (p.getTeam() != null) {
                    String teamName = p.getTeam().getName();
                    int current = totals.getOrDefault(teamName, 0);
                    totals.put(teamName, current + p.getRuns());
                }
            }
        }
        return totals;
    }

    @Override
    public Player getTopScorer(List<Player> pList) {
        if (pList == null || pList.isEmpty()) {
            return null;
        }
        Player top = pList.get(0);
        for (Player p : pList) {
            if (p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        return top;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {
        if (totals == null || totals.isEmpty()) {
            return null;
        }
        String winner = null;
        int maxRuns = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            if (entry.getValue() > maxRuns) {
                maxRuns = entry.getValue();
                winner = entry.getKey();
            }
        }
        return winner;
    }
}