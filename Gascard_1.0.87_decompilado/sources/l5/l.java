package l5;

import g5.C1023q;
import g5.C1024r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends C1024r {

    /* renamed from: d, reason: collision with root package name */
    public static final l f11576d = new Object();

    /* JADX WARN: Type inference failed for: r7v1, types: [l5.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [l5.g, java.lang.Object] */
    @Override // g5.C1024r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        if (b6 != -127) {
            if (b6 != -126) {
                return super.f(b6, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            ?? obj = new Object();
            String str = (String) arrayList.get(0);
            if (str != null) {
                obj.f11568a = str;
                C1388f c1388f = (C1388f) arrayList.get(1);
                if (c1388f != null) {
                    obj.f11569b = c1388f;
                    obj.f11570c = (Boolean) arrayList.get(2);
                    Map map = (Map) arrayList.get(3);
                    if (map != null) {
                        obj.f11571d = map;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        ?? obj2 = new Object();
        String str2 = (String) arrayList2.get(0);
        if (str2 != null) {
            obj2.f11555a = str2;
            String str3 = (String) arrayList2.get(1);
            if (str3 != null) {
                obj2.f11556b = str3;
                String str4 = (String) arrayList2.get(2);
                if (str4 != null) {
                    obj2.f11557c = str4;
                    String str5 = (String) arrayList2.get(3);
                    if (str5 != null) {
                        obj2.f11558d = str5;
                        obj2.f11559e = (String) arrayList2.get(4);
                        obj2.f11560f = (String) arrayList2.get(5);
                        obj2.f11561g = (String) arrayList2.get(6);
                        obj2.f11562h = (String) arrayList2.get(7);
                        obj2.f11563i = (String) arrayList2.get(8);
                        obj2.j = (String) arrayList2.get(9);
                        obj2.f11564k = (String) arrayList2.get(10);
                        obj2.f11565l = (String) arrayList2.get(11);
                        obj2.f11566m = (String) arrayList2.get(12);
                        obj2.f11567n = (String) arrayList2.get(13);
                        return obj2;
                    }
                    throw new IllegalStateException("Nonnull field \"projectId\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
    }

    @Override // g5.C1024r
    public final void k(C1023q c1023q, Object obj) {
        if (obj instanceof C1388f) {
            c1023q.write(129);
            C1388f c1388f = (C1388f) obj;
            ArrayList arrayList = new ArrayList(14);
            arrayList.add(c1388f.f11555a);
            arrayList.add(c1388f.f11556b);
            arrayList.add(c1388f.f11557c);
            arrayList.add(c1388f.f11558d);
            arrayList.add(c1388f.f11559e);
            arrayList.add(c1388f.f11560f);
            arrayList.add(c1388f.f11561g);
            arrayList.add(c1388f.f11562h);
            arrayList.add(c1388f.f11563i);
            arrayList.add(c1388f.j);
            arrayList.add(c1388f.f11564k);
            arrayList.add(c1388f.f11565l);
            arrayList.add(c1388f.f11566m);
            arrayList.add(c1388f.f11567n);
            k(c1023q, arrayList);
            return;
        }
        if (obj instanceof C1389g) {
            c1023q.write(130);
            C1389g c1389g = (C1389g) obj;
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(c1389g.f11568a);
            arrayList2.add(c1389g.f11569b);
            arrayList2.add(c1389g.f11570c);
            arrayList2.add(c1389g.f11571d);
            k(c1023q, arrayList2);
            return;
        }
        super.k(c1023q, obj);
    }
}
