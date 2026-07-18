package com.academicpulse.model;

import java.io.Serializable;

public class UpcomingCourse extends Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean isPractical;
    private boolean isTheoretical;
    private boolean isMathematicsBased;
    private boolean isProgrammingBased;
    private boolean isContinuation;

    public UpcomingCourse(String courseCode, String courseName, int creditHours, 
                          boolean isPractical, boolean isTheoretical, 
                          boolean isMathematicsBased, boolean isProgrammingBased, 
                          boolean isContinuation) {
        super(courseCode, courseName, creditHours);
        this.isPractical = isPractical;
        this.isTheoretical = isTheoretical;
        this.isMathematicsBased = isMathematicsBased;
        this.isProgrammingBased = isProgrammingBased;
        this.isContinuation = isContinuation;
    }

    public boolean isPractical() { return isPractical; }
    public boolean isTheoretical() { return isTheoretical; }
    public boolean isMathematicsBased() { return isMathematicsBased; }
    public boolean isProgrammingBased() { return isProgrammingBased; }
    public boolean isContinuation() { return isContinuation; }
}
