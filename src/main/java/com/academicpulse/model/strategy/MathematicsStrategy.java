package com.academicpulse.model.strategy;

public class MathematicsStrategy extends LearningStrategy {
    private static final long serialVersionUID = 1L;

    public MathematicsStrategy(String courseName, String priority, String priorityReason) {
        super(courseName, priority, priorityReason);
    }

    @Override
    public String getRecommendedApproach() {
        return "- Practice problems regularly.\n" +
               "- Study concepts before memorizing formulas.\n" +
               "- Solve at least 5 problems after each topic.\n" +
               "- Keep a mistake log.";
    }
}
