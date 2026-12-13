package m7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class r extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final r f14319d = new r();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        switch (b9) {
            case -127:
                Object e9 = e(byteBuffer);
                if (e9 == null) {
                    return null;
                }
                return s.values()[((Long) e9).intValue()];
            case -126:
                Object e10 = e(byteBuffer);
                if (e10 == null) {
                    return null;
                }
                return u.values()[((Long) e10).intValue()];
            case -125:
                Object e11 = e(byteBuffer);
                if (e11 == null) {
                    return null;
                }
                return l.values()[((Long) e11).intValue()];
            case -124:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                n nVar = new n();
                Boolean bool = (Boolean) arrayList.get(0);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"allowMultiple\" is null.");
                }
                nVar.f14310a = bool;
                Boolean bool2 = (Boolean) arrayList.get(1);
                if (bool2 == null) {
                    throw new IllegalStateException("Nonnull field \"usePhotoPicker\" is null.");
                }
                nVar.f14311b = bool2;
                nVar.f14312c = (Long) arrayList.get(2);
                return nVar;
            case -123:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                p pVar = new p();
                pVar.f14315a = (Double) arrayList2.get(0);
                pVar.f14316b = (Double) arrayList2.get(1);
                Long l = (Long) arrayList2.get(2);
                if (l == null) {
                    throw new IllegalStateException("Nonnull field \"quality\" is null.");
                }
                pVar.f14317c = l;
                return pVar;
            case -122:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                q qVar = new q();
                p pVar2 = (p) arrayList3.get(0);
                if (pVar2 == null) {
                    throw new IllegalStateException("Nonnull field \"imageSelectionOptions\" is null.");
                }
                qVar.f14318a = pVar2;
                return qVar;
            case -121:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                v vVar = new v();
                vVar.f14326a = (Long) arrayList4.get(0);
                return vVar;
            case -120:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                t tVar = new t();
                u uVar = (u) arrayList5.get(0);
                if (uVar == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                tVar.f14322a = uVar;
                tVar.f14323b = (s) arrayList5.get(1);
                return tVar;
            case -119:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                j jVar = new j();
                String str = (String) arrayList6.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"code\" is null.");
                }
                jVar.f14300a = str;
                jVar.f14301b = (String) arrayList6.get(1);
                return jVar;
            case -118:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                k kVar = new k();
                l lVar = (l) arrayList7.get(0);
                if (lVar == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                kVar.f14302a = lVar;
                kVar.f14303b = (j) arrayList7.get(1);
                List list = (List) arrayList7.get(2);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"paths\" is null.");
                }
                kVar.f14304c = list;
                return kVar;
            default:
                return super.f(b9, byteBuffer);
        }
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof s) {
            byteArrayOutputStream.write(129);
            k(byteArrayOutputStream, obj != null ? Integer.valueOf(((s) obj).f14321a) : null);
            return;
        }
        if (obj instanceof u) {
            byteArrayOutputStream.write(130);
            k(byteArrayOutputStream, obj != null ? Integer.valueOf(((u) obj).f14325a) : null);
            return;
        }
        if (obj instanceof l) {
            byteArrayOutputStream.write(131);
            k(byteArrayOutputStream, obj != null ? Integer.valueOf(((l) obj).f14308a) : null);
            return;
        }
        if (obj instanceof n) {
            byteArrayOutputStream.write(132);
            n nVar = (n) obj;
            nVar.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(nVar.f14310a);
            arrayList.add(nVar.f14311b);
            arrayList.add(nVar.f14312c);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        if (obj instanceof p) {
            byteArrayOutputStream.write(133);
            p pVar = (p) obj;
            pVar.getClass();
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(pVar.f14315a);
            arrayList2.add(pVar.f14316b);
            arrayList2.add(pVar.f14317c);
            k(byteArrayOutputStream, arrayList2);
            return;
        }
        if (obj instanceof q) {
            byteArrayOutputStream.write(134);
            q qVar = (q) obj;
            qVar.getClass();
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(qVar.f14318a);
            k(byteArrayOutputStream, arrayList3);
            return;
        }
        if (obj instanceof v) {
            byteArrayOutputStream.write(135);
            v vVar = (v) obj;
            vVar.getClass();
            ArrayList arrayList4 = new ArrayList(1);
            arrayList4.add(vVar.f14326a);
            k(byteArrayOutputStream, arrayList4);
            return;
        }
        if (obj instanceof t) {
            byteArrayOutputStream.write(136);
            t tVar = (t) obj;
            tVar.getClass();
            ArrayList arrayList5 = new ArrayList(2);
            arrayList5.add(tVar.f14322a);
            arrayList5.add(tVar.f14323b);
            k(byteArrayOutputStream, arrayList5);
            return;
        }
        if (obj instanceof j) {
            byteArrayOutputStream.write(137);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList6 = new ArrayList(2);
            arrayList6.add(jVar.f14300a);
            arrayList6.add(jVar.f14301b);
            k(byteArrayOutputStream, arrayList6);
            return;
        }
        if (!(obj instanceof k)) {
            super.k(byteArrayOutputStream, obj);
            return;
        }
        byteArrayOutputStream.write(138);
        k kVar = (k) obj;
        kVar.getClass();
        ArrayList arrayList7 = new ArrayList(3);
        arrayList7.add(kVar.f14302a);
        arrayList7.add(kVar.f14303b);
        arrayList7.add(kVar.f14304c);
        k(byteArrayOutputStream, arrayList7);
    }
}
