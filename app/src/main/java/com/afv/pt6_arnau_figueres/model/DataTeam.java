package com.afv.pt6_arnau_figueres.model;

public class DataTeam {
    private String titles;
    private String team_stadium;

    public DataTeam(String titles, String team_stadium) {
        this.titles = titles;
        this.team_stadium = team_stadium;
    }

    public String getTitles() {
        return titles;
    }

    public void setTitles(String titles) {
        this.titles = titles;
    }

    public String getTeam_stadium() {
        return team_stadium;
    }

    public void setTeam_stadium(String team_stadium) {
        this.team_stadium = team_stadium;
    }
}
