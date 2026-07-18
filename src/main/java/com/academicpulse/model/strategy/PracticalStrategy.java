package com.academicpulse.model.strategy;

public class PracticalStrategy extends LearningStrategy {
    private static final long serialVersionUID = 1L;

    public PracticalStrategy(String courseName, String priority, String priorityReason) {
        super(courseName, priority, priorityReason);
    }

    @Override
    public String getRecommendedApproach() {
        return "- Familiarize yourself with the lab equipment and software.\n" +
               "- Read lab manuals before the practical session.\n" +
               "- Record observations meticulously.\n" +
               "- Relate practical findings to theoretical concepts.";
    }
}
