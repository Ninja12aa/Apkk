package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class L {
    public static K a(Object obj, Object obj2) {
        K k6 = (K) obj;
        K k7 = (K) obj2;
        if (!k7.isEmpty()) {
            if (!k6.f5668S) {
                k6 = k6.e();
            }
            k6.b();
            if (!k7.isEmpty()) {
                k6.putAll(k7);
            }
        }
        return k6;
    }
}
