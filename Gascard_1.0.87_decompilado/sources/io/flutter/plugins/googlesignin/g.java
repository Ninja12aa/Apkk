package io.flutter.plugins.googlesignin;

import g5.C1023q;
import g5.C1024r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends C1024r {

    /* renamed from: d, reason: collision with root package name */
    public static final g f8341d = new Object();

    /* JADX WARN: Type inference failed for: r8v2, types: [io.flutter.plugins.googlesignin.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, io.flutter.plugins.googlesignin.i] */
    @Override // g5.C1024r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        switch (b6) {
            case -127:
                Object e5 = e(byteBuffer);
                if (e5 == null) {
                    return null;
                }
                return h.values()[((Long) e5).intValue()];
            case -126:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                ?? obj = new Object();
                List list = (List) arrayList.get(0);
                if (list != null) {
                    obj.f8334a = list;
                    h hVar = (h) arrayList.get(1);
                    if (hVar != null) {
                        obj.f8335b = hVar;
                        obj.f8336c = (String) arrayList.get(2);
                        obj.f8337d = (String) arrayList.get(3);
                        obj.f8338e = (String) arrayList.get(4);
                        Boolean bool = (Boolean) arrayList.get(5);
                        if (bool != null) {
                            obj.f8339f = bool;
                            obj.f8340g = (String) arrayList.get(6);
                            return obj;
                        }
                        throw new IllegalStateException("Nonnull field \"forceCodeForRefreshToken\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"signInType\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"scopes\" is null.");
            case -125:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                ?? obj2 = new Object();
                obj2.f8342a = (String) arrayList2.get(0);
                String str = (String) arrayList2.get(1);
                if (str != null) {
                    obj2.f8343b = str;
                    String str2 = (String) arrayList2.get(2);
                    if (str2 != null) {
                        obj2.f8344c = str2;
                        obj2.f8345d = (String) arrayList2.get(3);
                        obj2.f8346e = (String) arrayList2.get(4);
                        obj2.f8347f = (String) arrayList2.get(5);
                        return obj2;
                    }
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"email\" is null.");
            default:
                return super.f(b6, byteBuffer);
        }
    }

    @Override // g5.C1024r
    public final void k(C1023q c1023q, Object obj) {
        if (obj instanceof h) {
            c1023q.write(129);
            k(c1023q, Integer.valueOf(((h) obj).index));
            return;
        }
        if (obj instanceof f) {
            c1023q.write(130);
            f fVar = (f) obj;
            ArrayList arrayList = new ArrayList(7);
            arrayList.add(fVar.f8334a);
            arrayList.add(fVar.f8335b);
            arrayList.add(fVar.f8336c);
            arrayList.add(fVar.f8337d);
            arrayList.add(fVar.f8338e);
            arrayList.add(fVar.f8339f);
            arrayList.add(fVar.f8340g);
            k(c1023q, arrayList);
            return;
        }
        if (obj instanceof i) {
            c1023q.write(131);
            i iVar = (i) obj;
            ArrayList arrayList2 = new ArrayList(6);
            arrayList2.add(iVar.f8342a);
            arrayList2.add(iVar.f8343b);
            arrayList2.add(iVar.f8344c);
            arrayList2.add(iVar.f8345d);
            arrayList2.add(iVar.f8346e);
            arrayList2.add(iVar.f8347f);
            k(c1023q, arrayList2);
            return;
        }
        super.k(c1023q, obj);
    }
}
