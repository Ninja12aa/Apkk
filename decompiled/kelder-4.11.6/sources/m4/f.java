package m4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class f implements Serializable {
    public static final long serialVersionUID = 1;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f10973S = new ArrayList();

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f10973S.addAll(list);
    }

    public final String toString() {
        return "TTAppEventPersist{appEvents=" + this.f10973S + '}';
    }
}
