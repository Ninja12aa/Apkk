package zendesk.chat;

/* loaded from: classes3.dex */
public class Department {
    private final long id;
    private final String name;
    private final DepartmentStatus status;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Department(long j, String str, DepartmentStatus departmentStatus) {
        this.id = j;
        this.name = str;
        this.status = departmentStatus;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public DepartmentStatus getStatus() {
        return this.status;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Department department = (Department) obj;
        if (this.id != department.id) {
            return false;
        }
        String str = this.name;
        if (str == null ? department.name == null : str.equals(department.name)) {
            return this.status == department.status;
        }
        return false;
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        DepartmentStatus departmentStatus = this.status;
        return hashCode + (departmentStatus != null ? departmentStatus.hashCode() : 0);
    }
}
