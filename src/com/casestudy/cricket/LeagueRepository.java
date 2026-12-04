package com.casestudy.cricket;
import java.util.*;

public class LeagueRepository {
    public List<Team> getTeams()
    {
        List<Team> teams=new ArrayList<>();
        teams.add(new Team(1,"Mumbai Strikes"));
         teams.add(new Team(2,"Chennai Kings"));
          teams.add(new Team(3,"Benguluru Blasters"));
           teams.add(new Team(4,"Delhi Dynamous"));
            
            return teams;

    }
    public List<Player> getPlayers(List<Team> teams)
    {
        Team ms=getTeamById(teams,1);
        Team ck=getTeamById(teams,2);
         Team bb=getTeamById(teams,3);
         // Team dd=getTeamById(teams,4);
          

        List<Player> players=new ArrayList<>();
        players.add(new Player(1, "Rohan", 420, ms));
        players.add(new Player(2, "Aman", 310, ms));
        players.add(new Player(3, "Vikram", 530, ck));
        players.add(new Player(4, "Sanjay", 290, ck));
        players.add(new Player(5, "Farhan", 610, bb));
        players.add(new Player(6, "Dev", 180, bb));
        players.add(new Player(7, "Nikhil", 240, ms));

       return players;
    }
    private Team getTeamById(List<Team> teams,long id)
    {
        for (Team t : teams) {
        if (t.getId() == id) {
                return t;
            }
           
        } 
         return null;
    }
    
}
