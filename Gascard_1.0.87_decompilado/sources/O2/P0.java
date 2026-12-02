package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class P0 {
    public static final int a(L5.e eVar) {
        J5.d dVar = J5.e.f1592H;
        int i6 = eVar.f1943H;
        if (!eVar.isEmpty()) {
            int i7 = eVar.f1944L;
            if (i7 < Integer.MAX_VALUE) {
                return J5.e.f1593L.d(i6, i7 + 1);
            }
            if (i6 > Integer.MIN_VALUE) {
                return J5.e.f1593L.d(i6 - 1, i7) + 1;
            }
            return J5.e.f1593L.b();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + eVar);
    }
}
