package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O {
    public static N a(Object obj, Object obj2) {
        N n6 = (N) obj;
        N n7 = (N) obj2;
        if (!n7.isEmpty()) {
            if (!n6.f5850H) {
                n6 = n6.b();
            }
            n6.a();
            if (!n7.isEmpty()) {
                n6.putAll(n7);
            }
        }
        return n6;
    }
}
