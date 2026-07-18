package com.academicpulse.model.strategy;

public class ProgrammingStrategy extends LearningStrategy {
    private static final long serialVersionUID = 1L;

    public ProgrammingStrategy(String courseName, String priority, String priorityReason) {
        super(courseName, priority, priorityReason);
    }

    @Override
    public String getRecommendedApproach() {
        return "- Study programming 4 days per week.\n" +
               "- Spend 60% of study time writing code.\n" +
               "- Practice one programming problem after every topic.\n" +
               "- Review errors from previous programs.\n" +
               "- Begin revision at least 3 weeks before examinations.";
    }
}
