package p275r5;

import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: r5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3246o {

    /* JADX INFO: renamed from: r5.o$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f35632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f35633b;

        public /* synthetic */ a(Object obj, byte[] bArr) {
            C3247p.h(obj);
            this.f35633b = obj;
            this.f35632a = new ArrayList();
        }

        @NonNull
        public final void a(Object obj, @NonNull String str) {
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            this.f35632a.add(Dc.a.m(new StringBuilder(length + 1 + strValueOf.length()), str, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf));
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f35633b.getClass().getSimpleName());
            sb2.append('{');
            ArrayList arrayList = this.f35632a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) arrayList.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    private C3246o() {
        throw new AssertionError("Uninstantiable");
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @NonNull
    public static a b(@NonNull Object obj) {
        return new a(obj, null);
    }
}
