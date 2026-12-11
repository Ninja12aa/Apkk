package x1;

import Y2.Q4;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: x1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1859f extends StandardMessageCodec {

    /* renamed from: a, reason: collision with root package name */
    public static final C1859f f12521a = new C1859f();

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final Object readValueOfType(byte b2, ByteBuffer buffer) {
        long longValue;
        EnumC1855b enumC1855b;
        long longValue2;
        long longValue3;
        kotlin.jvm.internal.l.f(buffer, "buffer");
        int i5 = 0;
        EnumC1861h enumC1861h = null;
        if (b2 != Byte.MIN_VALUE) {
            if (b2 == -127) {
                Object readValue = readValue(buffer);
                List list = readValue instanceof List ? (List) readValue : null;
                if (list != null) {
                    return Q4.a(list);
                }
                return null;
            }
            if (b2 != -126) {
                return super.readValueOfType(b2, buffer);
            }
            Object readValue2 = readValue(buffer);
            List list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 == null) {
                return null;
            }
            Object obj = list2.get(0);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) obj;
            Object obj2 = list2.get(1);
            if (obj2 instanceof Integer) {
                longValue = ((Number) obj2).intValue();
            } else {
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                longValue = ((Long) obj2).longValue();
            }
            long j = longValue;
            Object obj3 = list2.get(2);
            Long valueOf = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list2.get(3);
            Long valueOf2 = obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4;
            Object obj5 = list2.get(4);
            return new Y(bArr, j, valueOf, valueOf2, obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5);
        }
        Object readValue3 = readValue(buffer);
        List list3 = readValue3 instanceof List ? (List) readValue3 : null;
        if (list3 == null) {
            return null;
        }
        C1870q c1870q = EnumC1855b.f12504T;
        Object obj6 = list3.get(0);
        kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj6).intValue();
        c1870q.getClass();
        EnumC1855b[] values = EnumC1855b.values();
        int length = values.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                enumC1855b = null;
                break;
            }
            EnumC1855b enumC1855b2 = values[i6];
            if (enumC1855b2.f12508S == intValue) {
                enumC1855b = enumC1855b2;
                break;
            }
            i6++;
        }
        kotlin.jvm.internal.l.c(enumC1855b);
        byte[] bArr2 = (byte[]) list3.get(1);
        Object obj7 = list3.get(2);
        if (obj7 instanceof Integer) {
            longValue2 = ((Number) obj7).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.Long");
            longValue2 = ((Long) obj7).longValue();
        }
        long j6 = longValue2;
        Object obj8 = list3.get(3);
        if (obj8 instanceof Integer) {
            longValue3 = ((Number) obj8).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Long");
            longValue3 = ((Long) obj8).longValue();
        }
        long j7 = longValue3;
        List list4 = (List) list3.get(4);
        List list5 = (List) list3.get(5);
        H a3 = list5 != null ? Q4.a(list5) : null;
        Integer num = (Integer) list3.get(6);
        if (num != null) {
            int intValue2 = num.intValue();
            EnumC1861h.f12529T.getClass();
            EnumC1861h[] values2 = EnumC1861h.values();
            int length2 = values2.length;
            while (true) {
                if (i5 >= length2) {
                    break;
                }
                EnumC1861h enumC1861h2 = values2[i5];
                if (enumC1861h2.f12531S == intValue2) {
                    enumC1861h = enumC1861h2;
                    break;
                }
                i5++;
            }
        }
        return new C1860g(enumC1855b, bArr2, j6, j7, list4, a3, enumC1861h);
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final void writeValue(ByteArrayOutputStream stream, Object obj) {
        kotlin.jvm.internal.l.f(stream, "stream");
        if (obj instanceof C1860g) {
            stream.write(128);
            C1860g c1860g = (C1860g) obj;
            Integer valueOf = Integer.valueOf(c1860g.f12522a.f12508S);
            Long valueOf2 = Long.valueOf(c1860g.f12524c);
            Long valueOf3 = Long.valueOf(c1860g.f12525d);
            H h6 = c1860g.f12527f;
            List f6 = h6 != null ? G4.l.f(Long.valueOf(h6.f12437a), Long.valueOf(h6.f12438b), Long.valueOf(h6.f12439c), Long.valueOf(h6.f12440d)) : null;
            EnumC1861h enumC1861h = c1860g.f12528g;
            writeValue(stream, G4.l.f(valueOf, c1860g.f12523b, valueOf2, valueOf3, c1860g.f12526e, f6, enumC1861h != null ? Integer.valueOf(enumC1861h.f12531S) : null));
            return;
        }
        if (obj instanceof H) {
            stream.write(129);
            H h7 = (H) obj;
            writeValue(stream, G4.l.f(Long.valueOf(h7.f12437a), Long.valueOf(h7.f12438b), Long.valueOf(h7.f12439c), Long.valueOf(h7.f12440d)));
        } else {
            if (!(obj instanceof Y)) {
                super.writeValue(stream, obj);
                return;
            }
            stream.write(130);
            Y y6 = (Y) obj;
            writeValue(stream, G4.l.f(y6.f12490a, Long.valueOf(y6.f12491b), y6.f12492c, y6.f12493d, y6.f12494e));
        }
    }
}
