package o5;

import g5.C1023q;
import g5.C1024r;
import java.nio.ByteBuffer;
import java.util.List;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1513b extends C1024r {

    /* renamed from: e, reason: collision with root package name */
    public static final C1513b f12243e = new C1513b(0);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12244d;

    public /* synthetic */ C1513b(int i6) {
        this.f12244d = i6;
    }

    @Override // g5.C1024r
    public Object f(byte b6, ByteBuffer byteBuffer) {
        List list;
        List list2;
        switch (this.f12244d) {
            case 1:
                G5.i.f("buffer", byteBuffer);
                if (b6 == -127) {
                    Long l4 = (Long) e(byteBuffer);
                    if (l4 == null) {
                        return null;
                    }
                    int longValue = (int) l4.longValue();
                    EnumC1509F.Companion.getClass();
                    for (EnumC1509F enumC1509F : EnumC1509F.values()) {
                        if (enumC1509F.a() == longValue) {
                            return enumC1509F;
                        }
                    }
                    return null;
                }
                if (b6 == -126) {
                    Object e5 = e(byteBuffer);
                    if (e5 instanceof List) {
                        list2 = (List) e5;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        return null;
                    }
                    String str = (String) list2.get(0);
                    Object obj = list2.get(1);
                    G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj);
                    return new C1518g(str, ((Boolean) obj).booleanValue());
                }
                if (b6 == -125) {
                    Object e6 = e(byteBuffer);
                    if (e6 instanceof List) {
                        list = (List) e6;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        return null;
                    }
                    String str2 = (String) list.get(0);
                    Object obj2 = list.get(1);
                    G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType", obj2);
                    return new C1511H(str2, (EnumC1509F) obj2);
                }
                return super.f(b6, byteBuffer);
            default:
                return super.f(b6, byteBuffer);
        }
    }

    @Override // g5.C1024r
    public void k(C1023q c1023q, Object obj) {
        switch (this.f12244d) {
            case 1:
                if (obj instanceof EnumC1509F) {
                    c1023q.write(129);
                    k(c1023q, Long.valueOf(((EnumC1509F) obj).a()));
                    return;
                } else if (obj instanceof C1518g) {
                    c1023q.write(130);
                    k(c1023q, ((C1518g) obj).a());
                    return;
                } else {
                    if (obj instanceof C1511H) {
                        c1023q.write(131);
                        C1511H c1511h = (C1511H) obj;
                        k(c1023q, AbstractC1730i.d(c1511h.f12239a, c1511h.f12240b));
                        return;
                    }
                    super.k(c1023q, obj);
                    return;
                }
            default:
                super.k(c1023q, obj);
                return;
        }
    }
}
