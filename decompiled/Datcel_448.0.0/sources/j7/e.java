package j7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class e extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final e f13436d = new e();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        Long valueOf;
        switch (b9) {
            case Byte.MIN_VALUE:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                g gVar = new g();
                gVar.f13438a = (Map) arrayList.get(0);
                return gVar;
            case -127:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                h hVar = new h();
                Object obj = arrayList2.get(0);
                if (obj == null) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
                }
                if (valueOf == null) {
                    throw new IllegalStateException("Nonnull field \"maxResults\" is null.");
                }
                hVar.f13439a = valueOf;
                hVar.f13440b = (String) arrayList2.get(1);
                return hVar;
            case -126:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                i iVar = new i();
                List list = (List) arrayList3.get(0);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"items\" is null.");
                }
                iVar.f13441a = list;
                iVar.f13442b = (String) arrayList3.get(1);
                List list2 = (List) arrayList3.get(2);
                if (list2 == null) {
                    throw new IllegalStateException("Nonnull field \"prefixs\" is null.");
                }
                iVar.f13443c = list2;
                return iVar;
            case -125:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                j jVar = new j();
                jVar.f13444a = (String) arrayList4.get(0);
                jVar.f13445b = (String) arrayList4.get(1);
                jVar.f13446c = (String) arrayList4.get(2);
                jVar.f13447d = (String) arrayList4.get(3);
                jVar.f13448e = (String) arrayList4.get(4);
                jVar.f13449f = (Map) arrayList4.get(5);
                return jVar;
            case -124:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                k kVar = new k();
                String str = (String) arrayList5.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"appName\" is null.");
                }
                kVar.f13450a = str;
                kVar.f13451b = (String) arrayList5.get(1);
                String str2 = (String) arrayList5.get(2);
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"bucket\" is null.");
                }
                kVar.f13452c = str2;
                return kVar;
            case -123:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                l lVar = new l();
                String str3 = (String) arrayList6.get(0);
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"bucket\" is null.");
                }
                lVar.f13453a = str3;
                String str4 = (String) arrayList6.get(1);
                if (str4 == null) {
                    throw new IllegalStateException("Nonnull field \"fullPath\" is null.");
                }
                lVar.f13454b = str4;
                String str5 = (String) arrayList6.get(2);
                if (str5 == null) {
                    throw new IllegalStateException("Nonnull field \"name\" is null.");
                }
                lVar.f13455c = str5;
                return lVar;
            default:
                return super.f(b9, byteBuffer);
        }
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof g) {
            byteArrayOutputStream.write(128);
            g gVar = (g) obj;
            gVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(gVar.f13438a);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        if (obj instanceof h) {
            byteArrayOutputStream.write(129);
            h hVar = (h) obj;
            hVar.getClass();
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(hVar.f13439a);
            arrayList2.add(hVar.f13440b);
            k(byteArrayOutputStream, arrayList2);
            return;
        }
        if (obj instanceof i) {
            byteArrayOutputStream.write(130);
            i iVar = (i) obj;
            iVar.getClass();
            ArrayList arrayList3 = new ArrayList(3);
            arrayList3.add(iVar.f13441a);
            arrayList3.add(iVar.f13442b);
            arrayList3.add(iVar.f13443c);
            k(byteArrayOutputStream, arrayList3);
            return;
        }
        if (obj instanceof j) {
            byteArrayOutputStream.write(131);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList4 = new ArrayList(6);
            arrayList4.add(jVar.f13444a);
            arrayList4.add(jVar.f13445b);
            arrayList4.add(jVar.f13446c);
            arrayList4.add(jVar.f13447d);
            arrayList4.add(jVar.f13448e);
            arrayList4.add(jVar.f13449f);
            k(byteArrayOutputStream, arrayList4);
            return;
        }
        if (obj instanceof k) {
            byteArrayOutputStream.write(132);
            k kVar = (k) obj;
            kVar.getClass();
            ArrayList arrayList5 = new ArrayList(3);
            arrayList5.add(kVar.f13450a);
            arrayList5.add(kVar.f13451b);
            arrayList5.add(kVar.f13452c);
            k(byteArrayOutputStream, arrayList5);
            return;
        }
        if (!(obj instanceof l)) {
            super.k(byteArrayOutputStream, obj);
            return;
        }
        byteArrayOutputStream.write(133);
        l lVar = (l) obj;
        lVar.getClass();
        ArrayList arrayList6 = new ArrayList(3);
        arrayList6.add(lVar.f13453a);
        arrayList6.add(lVar.f13454b);
        arrayList6.add(lVar.f13455c);
        k(byteArrayOutputStream, arrayList6);
    }
}
