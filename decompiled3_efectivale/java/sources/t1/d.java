package t1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f14671a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f14672b;

        /* synthetic */ a(Object obj, y yVar) {
            e.m(obj);
            this.f14672b = obj;
            this.f14671a = new ArrayList();
        }

        public a a(String str, Object obj) {
            e.m(str);
            this.f14671a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f14672b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f14671a.size();
            for (int i6 = 0; i6 < size; i6++) {
                sb.append((String) this.f14671a.get(i6));
                if (i6 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
