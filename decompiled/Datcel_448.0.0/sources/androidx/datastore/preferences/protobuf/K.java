package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class K {
    public static J a(Object obj, Object obj2) {
        J j9 = (J) obj;
        J j10 = (J) obj2;
        if (!j10.isEmpty()) {
            if (!j9.f8887a) {
                j9 = j9.b();
            }
            j9.a();
            if (!j10.isEmpty()) {
                j9.putAll(j10);
            }
        }
        return j9;
    }
}
