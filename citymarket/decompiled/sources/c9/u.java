package c9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class u {

    public static final class b {

        /* renamed from: c, reason: collision with root package name */
        private static final u f5881c = u.c(Collections.emptyList());

        /* renamed from: a, reason: collision with root package name */
        private final u f5882a;

        /* renamed from: b, reason: collision with root package name */
        private ArrayList f5883b;

        private b(u uVar) {
            b9.b.b(uVar, "parent");
            this.f5882a = uVar;
            this.f5883b = null;
        }

        public u b() {
            ArrayList arrayList = this.f5883b;
            return arrayList == null ? this.f5882a : u.c(arrayList);
        }
    }

    u() {
    }

    public static b b() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u c(List list) {
        b9.b.c(list.size() <= 32, "Invalid size");
        return new e(Collections.unmodifiableList(list));
    }

    public abstract List d();
}
