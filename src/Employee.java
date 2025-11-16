
public class Employee extends Person {
    private String position; // الوظيفة
    private double salary;   // الراتب
    private String notes;    // الملاحظات

    // الباني (constructor)
    public Employee(int id, String name, String position, double salary, String notes) {
        super(id, name); // استدعاء باني الكلاس الأب Person
        this.position = position;
        this.salary = salary;
        this.notes = notes;
    }

    // دوال Getter و Setter
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Polymorphism: تعديل دالة toString لطباعة بيانات الموظف بشكل منسق
    @Override
    public String toString() {
        return "الرقم: " + getId() +
               " | الاسم: " + getName() +
               " | الوظيفة: " + position +
               " | الراتب: " + salary +
               " | الملاحظات: " + (notes == null ? "-" : notes);
    }
}