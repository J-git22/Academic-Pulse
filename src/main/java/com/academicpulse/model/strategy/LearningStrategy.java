package com.academicpulse.model.strategy;

import java.io.Serializable;

public abstract class LearningStrategy implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String courseName;
    protected String priority;
    protected String priorityReason;

    public LearningStrategy(String courseName, String priority, String priorityReason) {
        this.courseName = courseName;
        this.priority = priority;
        this.priorityReason = priorityReason;
    }

    public String getCourseName() { return courseName; }
    public String getPriority() { return priority; }
    public String getPriorityReason() { return priorityReason; }

    public abstract String getRecommendedApproach();
}
