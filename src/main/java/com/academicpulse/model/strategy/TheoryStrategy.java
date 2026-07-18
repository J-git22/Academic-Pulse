package com.academicpulse.model.strategy;

public class TheoryStrategy extends LearningStrategy {
    private static final long serialVersionUID = 1L;

    public TheoryStrategy(String courseName, String priority, String priorityReason) {
        super(courseName, priority, priorityReason);
    }

    @Override
    public String getRecommendedApproach() {
        return "- Read the topic before class.\n" +
               "- Create short summary notes.\n" +
               "- Review the topic within 24 hours.\n" +
               "- Use active recall every weekend.\n" +
               "- Practice explaining concepts without looking at notes.";
    }
}
