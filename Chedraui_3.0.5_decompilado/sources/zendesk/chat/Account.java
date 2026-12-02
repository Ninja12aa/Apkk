package zendesk.chat;

import com.zendesk.util.CollectionUtils;
import java.util.List;

/* loaded from: classes3.dex */
public class Account {
    private final List<Department> departments;
    private final AccountStatus status;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Account(AccountStatus accountStatus, List<Department> list) {
        this.status = accountStatus;
        this.departments = list;
    }

    public AccountStatus getStatus() {
        return this.status;
    }

    public List<Department> getDepartments() {
        return CollectionUtils.copyOf(this.departments);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Account account = (Account) obj;
        if (this.status != account.status) {
            return false;
        }
        List<Department> list = this.departments;
        List<Department> list2 = account.departments;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public int hashCode() {
        AccountStatus accountStatus = this.status;
        int hashCode = (accountStatus != null ? accountStatus.hashCode() : 0) * 31;
        List<Department> list = this.departments;
        return hashCode + (list != null ? list.hashCode() : 0);
    }
}
