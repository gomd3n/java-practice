package com.example.day02;

public class Ticket {
    private final int id;
    private final String title;
    private final String status;
    private final String priority;
    private final String assignee;
    private final int hoursOpen;

    public Ticket(int id, String title, String status, String priority,
                  String assignee, int hoursOpen){
        this.id=id;
        this.title=title;
        this.status=status;
        this.priority=priority;
        this.assignee=assignee;
        this.hoursOpen=hoursOpen;
    }
    public int getId(){ return id; }
    public String getTitle(){ return title; }
    public String getStatus(){ return status; }
    public String getPriority(){ return priority; }
    public String getAssignee(){ return assignee; }
    public int getHoursOpen(){ return hoursOpen; }

    //HIGH = 0, MEDIUM = 1, LOW = 2, so a smaller number means more urgent
    public int priorityRank(){
        if (priority.equals("HIGH")) return 0;
        if (priority.equals("MEDIUM")) return 1;
        return 2;
    }

    @Override
    public String toString(){
        return id + " " + title + " [" + status + ", " + priority + ", " + assignee + ", " + hoursOpen + "h]";
    }

}
