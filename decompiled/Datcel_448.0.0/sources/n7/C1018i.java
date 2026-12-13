package n7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: n7.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1018i extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final C1018i f14434d = new C1018i();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        switch (b9) {
            case -127:
                Object e9 = e(byteBuffer);
                if (e9 == null) {
                    return null;
                }
                return EnumC1015f.values()[((Long) e9).intValue()];
            case -126:
                Object e10 = e(byteBuffer);
                if (e10 == null) {
                    return null;
                }
                return EnumC1013d.values()[((Long) e10).intValue()];
            case -125:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                C1016g c1016g = new C1016g();
                String str = (String) arrayList.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"reason\" is null.");
                }
                c1016g.f14422a = str;
                String str2 = (String) arrayList.get(1);
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"biometricHint\" is null.");
                }
                c1016g.f14423b = str2;
                String str3 = (String) arrayList.get(2);
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"biometricNotRecognized\" is null.");
                }
                c1016g.f14424c = str3;
                String str4 = (String) arrayList.get(3);
                if (str4 == null) {
                    throw new IllegalStateException("Nonnull field \"biometricRequiredTitle\" is null.");
                }
                c1016g.f14425d = str4;
                String str5 = (String) arrayList.get(4);
                if (str5 == null) {
                    throw new IllegalStateException("Nonnull field \"cancelButton\" is null.");
                }
                c1016g.f14426e = str5;
                String str6 = (String) arrayList.get(5);
                if (str6 == null) {
                    throw new IllegalStateException("Nonnull field \"deviceCredentialsRequiredTitle\" is null.");
                }
                c1016g.f14427f = str6;
                String str7 = (String) arrayList.get(6);
                if (str7 == null) {
                    throw new IllegalStateException("Nonnull field \"deviceCredentialsSetupDescription\" is null.");
                }
                c1016g.f14428g = str7;
                String str8 = (String) arrayList.get(7);
                if (str8 == null) {
                    throw new IllegalStateException("Nonnull field \"goToSettingsButton\" is null.");
                }
                c1016g.f14429h = str8;
                String str9 = (String) arrayList.get(8);
                if (str9 == null) {
                    throw new IllegalStateException("Nonnull field \"goToSettingsDescription\" is null.");
                }
                c1016g.f14430i = str9;
                String str10 = (String) arrayList.get(9);
                if (str10 == null) {
                    throw new IllegalStateException("Nonnull field \"signInTitle\" is null.");
                }
                c1016g.f14431j = str10;
                return c1016g;
            case -124:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                C1014e c1014e = new C1014e();
                Boolean bool = (Boolean) arrayList2.get(0);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"biometricOnly\" is null.");
                }
                c1014e.f14407a = bool;
                Boolean bool2 = (Boolean) arrayList2.get(1);
                if (bool2 == null) {
                    throw new IllegalStateException("Nonnull field \"sensitiveTransaction\" is null.");
                }
                c1014e.f14408b = bool2;
                Boolean bool3 = (Boolean) arrayList2.get(2);
                if (bool3 == null) {
                    throw new IllegalStateException("Nonnull field \"sticky\" is null.");
                }
                c1014e.f14409c = bool3;
                Boolean bool4 = (Boolean) arrayList2.get(3);
                if (bool4 == null) {
                    throw new IllegalStateException("Nonnull field \"useErrorDialgs\" is null.");
                }
                c1014e.f14410d = bool4;
                return c1014e;
            default:
                return super.f(b9, byteBuffer);
        }
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof EnumC1015f) {
            byteArrayOutputStream.write(129);
            k(byteArrayOutputStream, obj != null ? Integer.valueOf(((EnumC1015f) obj).f14421a) : null);
            return;
        }
        if (obj instanceof EnumC1013d) {
            byteArrayOutputStream.write(130);
            k(byteArrayOutputStream, obj != null ? Integer.valueOf(((EnumC1013d) obj).f14406a) : null);
            return;
        }
        if (!(obj instanceof C1016g)) {
            if (!(obj instanceof C1014e)) {
                super.k(byteArrayOutputStream, obj);
                return;
            }
            byteArrayOutputStream.write(132);
            C1014e c1014e = (C1014e) obj;
            c1014e.getClass();
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(c1014e.f14407a);
            arrayList.add(c1014e.f14408b);
            arrayList.add(c1014e.f14409c);
            arrayList.add(c1014e.f14410d);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        byteArrayOutputStream.write(131);
        C1016g c1016g = (C1016g) obj;
        c1016g.getClass();
        ArrayList arrayList2 = new ArrayList(10);
        arrayList2.add(c1016g.f14422a);
        arrayList2.add(c1016g.f14423b);
        arrayList2.add(c1016g.f14424c);
        arrayList2.add(c1016g.f14425d);
        arrayList2.add(c1016g.f14426e);
        arrayList2.add(c1016g.f14427f);
        arrayList2.add(c1016g.f14428g);
        arrayList2.add(c1016g.f14429h);
        arrayList2.add(c1016g.f14430i);
        arrayList2.add(c1016g.f14431j);
        k(byteArrayOutputStream, arrayList2);
    }
}
