package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.a6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0161a6 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [a0.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [a0.n, java.lang.Object] */
    public static a0.m a(a0.k kVar) {
        ?? obj = new Object();
        obj.f5386c = new Object();
        a0.m mVar = new a0.m(obj);
        obj.f5385b = mVar;
        obj.f5384a = kVar.getClass();
        try {
            Object d6 = kVar.d(obj);
            if (d6 != null) {
                obj.f5384a = d6;
                return mVar;
            }
            return mVar;
        } catch (Exception e5) {
            mVar.f5390L.k(e5);
            return mVar;
        }
    }
}
