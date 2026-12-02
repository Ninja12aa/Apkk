package p5;

import g5.C1023q;
import g5.C1024r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1549c extends C1024r {

    /* renamed from: d, reason: collision with root package name */
    public static final C1549c f12368d = new Object();

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, p5.e] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, p5.a] */
    @Override // g5.C1024r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        if (b6 != -127) {
            if (b6 != -126) {
                return super.f(b6, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            ?? obj = new Object();
            Boolean bool = (Boolean) arrayList.get(0);
            if (bool != null) {
                obj.f12366a = bool;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        ?? obj2 = new Object();
        Boolean bool2 = (Boolean) arrayList2.get(0);
        if (bool2 != null) {
            obj2.f12371a = bool2;
            Boolean bool3 = (Boolean) arrayList2.get(1);
            if (bool3 != null) {
                obj2.f12372b = bool3;
                Map map = (Map) arrayList2.get(2);
                if (map != null) {
                    obj2.f12373c = map;
                    return obj2;
                }
                throw new IllegalStateException("Nonnull field \"headers\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
    }

    @Override // g5.C1024r
    public final void k(C1023q c1023q, Object obj) {
        if (obj instanceof C1551e) {
            c1023q.write(129);
            C1551e c1551e = (C1551e) obj;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c1551e.f12371a);
            arrayList.add(c1551e.f12372b);
            arrayList.add(c1551e.f12373c);
            k(c1023q, arrayList);
            return;
        }
        if (obj instanceof C1547a) {
            c1023q.write(130);
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(((C1547a) obj).f12366a);
            k(c1023q, arrayList2);
            return;
        }
        super.k(c1023q, obj);
    }
}
