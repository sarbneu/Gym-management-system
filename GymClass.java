// File: GymClass.java
// Save inside folder: GymManagement/

public class GymClass {

    private String classCode;
    private String className;
    private String day;
    private String classTime;
    private int    maxClassSize;
    private Staff  instructor;

    public GymClass(String classCode, String className, String day,
                    String classTime, int maxClassSize, Staff instructor) {
        this.classCode    = classCode;
        this.className    = className;
        this.day          = day;
        this.classTime    = classTime;
        this.maxClassSize = maxClassSize;
        this.instructor   = instructor;
    }

    public String getClassCode()    { return classCode;    }
    public String getClassName()    { return className;    }
    public String getDay()          { return day;          }
    public String getClassTime()    { return classTime;    }
    public int    getMaxClassSize() { return maxClassSize; }
    public Staff  getInstructor()   { return instructor;   }

    @Override
    public String toString() {
        return classCode + " | " + className + " | " + day + " " + classTime
             + " | Instructor: " + instructor.getFullName();
    }
}
