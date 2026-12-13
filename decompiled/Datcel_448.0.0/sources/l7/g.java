package l7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final g f14222d = new g();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        switch (b9) {
            case -127:
                Object e9 = e(byteBuffer);
                if (e9 == null) {
                    return null;
                }
                return h.values()[((Long) e9).intValue()];
            case -126:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                f fVar = new f();
                List list = (List) arrayList.get(0);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"scopes\" is null.");
                }
                fVar.f14215a = list;
                h hVar = (h) arrayList.get(1);
                if (hVar == null) {
                    throw new IllegalStateException("Nonnull field \"signInType\" is null.");
                }
                fVar.f14216b = hVar;
                fVar.f14217c = (String) arrayList.get(2);
                fVar.f14218d = (String) arrayList.get(3);
                fVar.f14219e = (String) arrayList.get(4);
                Boolean bool = (Boolean) arrayList.get(5);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"forceCodeForRefreshToken\" is null.");
                }
                fVar.f14220f = bool;
                fVar.f14221g = (String) arrayList.get(6);
                return fVar;
            case -125:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                i iVar = new i();
                iVar.f14225a = (String) arrayList2.get(0);
                String str = (String) arrayList2.get(1);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"email\" is null.");
                }
                iVar.f14226b = str;
                String str2 = (String) arrayList2.get(2);
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                iVar.f14227c = str2;
                iVar.f14228d = (String) arrayList2.get(3);
                iVar.f14229e = (String) arrayList2.get(4);
                iVar.f14230f = (String) arrayList2.get(5);
                return iVar;
            default:
                return super.f(b9, byteBuffer);
        }
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof h) {
            byteArrayOutputStream.write(129);
            k(byteArrayOutputStream, obj == null ? null : Integer.valueOf(((h) obj).f14224a));
            return;
        }
        if (obj instanceof f) {
            byteArrayOutputStream.write(130);
            f fVar = (f) obj;
            fVar.getClass();
            ArrayList arrayList = new ArrayList(7);
            arrayList.add(fVar.f14215a);
            arrayList.add(fVar.f14216b);
            arrayList.add(fVar.f14217c);
            arrayList.add(fVar.f14218d);
            arrayList.add(fVar.f14219e);
            arrayList.add(fVar.f14220f);
            arrayList.add(fVar.f14221g);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        if (!(obj instanceof i)) {
            super.k(byteArrayOutputStream, obj);
            return;
        }
        byteArrayOutputStream.write(131);
        i iVar = (i) obj;
        iVar.getClass();
        ArrayList arrayList2 = new ArrayList(6);
        arrayList2.add(iVar.f14225a);
        arrayList2.add(iVar.f14226b);
        arrayList2.add(iVar.f14227c);
        arrayList2.add(iVar.f14228d);
        arrayList2.add(iVar.f14229e);
        arrayList2.add(iVar.f14230f);
        k(byteArrayOutputStream, arrayList2);
    }
}
