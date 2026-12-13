package p7;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: p7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078b extends Z6.w {

    /* renamed from: e, reason: collision with root package name */
    public static final C1078b f15022e = new C1078b(0);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15023d;

    public /* synthetic */ C1078b(int i9) {
        this.f15023d = i9;
    }

    @Override // Z6.w
    public Object f(byte b9, ByteBuffer byteBuffer) {
        switch (this.f15023d) {
            case 1:
                if (b9 == -127) {
                    Long l = (Long) e(byteBuffer);
                    if (l != null) {
                        int longValue = (int) l.longValue();
                        EnumC1074L.f15011b.getClass();
                        EnumC1074L[] values = EnumC1074L.values();
                        int length = values.length;
                        for (int i9 = 0; i9 < length; i9++) {
                            EnumC1074L enumC1074L = values[i9];
                            if (enumC1074L.f15016a == longValue) {
                                break;
                            }
                        }
                        break;
                    }
                } else if (b9 == -126) {
                    Object e9 = e(byteBuffer);
                    List list = e9 instanceof List ? (List) e9 : null;
                    if (list != null) {
                        String str = (String) list.get(0);
                        Object obj = list.get(1);
                        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        break;
                    }
                } else if (b9 == -125) {
                    Object e10 = e(byteBuffer);
                    List list2 = e10 instanceof List ? (List) e10 : null;
                    if (list2 != null) {
                        String str2 = (String) list2.get(0);
                        Object obj2 = list2.get(1);
                        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return super.f(b9, byteBuffer);
    }

    @Override // Z6.w
    public void k(ByteArrayOutputStream stream, Object obj) {
        switch (this.f15023d) {
            case 1:
                kotlin.jvm.internal.k.f(stream, "stream");
                if (!(obj instanceof EnumC1074L)) {
                    if (!(obj instanceof C1083g)) {
                        if (!(obj instanceof C1076N)) {
                            super.k(stream, obj);
                            break;
                        } else {
                            stream.write(131);
                            C1076N c1076n = (C1076N) obj;
                            k(stream, y7.h.K(c1076n.f15018a, c1076n.f15019b));
                            break;
                        }
                    } else {
                        stream.write(130);
                        k(stream, ((C1083g) obj).a());
                        break;
                    }
                } else {
                    stream.write(129);
                    k(stream, Long.valueOf(((EnumC1074L) obj).f15016a));
                    break;
                }
            default:
                super.k(stream, obj);
                break;
        }
    }
}
