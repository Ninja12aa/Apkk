package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.g.b;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f32460d = new g(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32463c = false;

    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32465b;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f32465b = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32465b[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32465b[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32465b[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32465b[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32465b[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32465b[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f32465b[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32465b[WireFormat$FieldType.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f32465b[WireFormat$FieldType.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f32465b[WireFormat$FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f32465b[WireFormat$FieldType.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f32465b[WireFormat$FieldType.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f32465b[WireFormat$FieldType.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f32465b[WireFormat$FieldType.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f32465b[WireFormat$FieldType.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f32465b[WireFormat$FieldType.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f32465b[WireFormat$FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat$JavaType.values().length];
            f32464a = iArr2;
            try {
                iArr2[WireFormat$JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f32464a[WireFormat$JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f32464a[WireFormat$JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f32464a[WireFormat$JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f32464a[WireFormat$JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f32464a[WireFormat$JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f32464a[WireFormat$JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f32464a[WireFormat$JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f32464a[WireFormat$JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        h.b b(p.a aVar, p pVar);

        boolean g();

        int getNumber();

        WireFormat$FieldType h();

        WireFormat$JavaType i();

        boolean isPacked();
    }

    private g() {
        int i10 = u.f32509f;
        this.f32461a = new t(16);
    }

    private g(boolean z10) {
        int i10 = u.f32509f;
        t tVar = new t(0);
        this.f32461a = tVar;
        if (this.f32462b) {
            return;
        }
        tVar.e();
        this.f32462b = true;
    }

    public static int c(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        switch (a.f32465b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return e.g(((Long) obj).longValue());
            case 4:
                return e.g(((Long) obj).longValue());
            case 5:
                return e.c(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return e.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported.", e10);
                }
            case 10:
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    return cVar.size() + e.f(cVar.size());
                }
                byte[] bArr = (byte[]) obj;
                return e.f(bArr.length) + bArr.length;
            case 11:
                return e.f(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return e.f((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return e.g((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((p) obj).d();
            case 17:
                if (!(obj instanceof k)) {
                    return e.e((p) obj);
                }
                k kVar = (k) obj;
                kVar.getClass();
                int iD = kVar.f32488a.d();
                return e.f(iD) + iD;
            case 18:
                return obj instanceof i.a ? e.c(((i.a) obj).getNumber()) : e.c(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b<?> bVar, Object obj) {
        WireFormat$FieldType wireFormat$FieldTypeH = bVar.h();
        int number = bVar.getNumber();
        if (!bVar.g()) {
            int iH = e.h(number);
            if (wireFormat$FieldTypeH == WireFormat$FieldType.GROUP) {
                iH *= 2;
            }
            return c(wireFormat$FieldTypeH, obj) + iH;
        }
        int iC = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC += c(wireFormat$FieldTypeH, it.next());
            }
            return e.f(iC) + e.h(number) + iC;
        }
        for (Object obj2 : (List) obj) {
            int iH2 = e.h(number);
            if (wireFormat$FieldTypeH == WireFormat$FieldType.GROUP) {
                iH2 *= 2;
            }
            iC += c(wireFormat$FieldTypeH, obj2) + iH2;
        }
        return iC;
    }

    public static boolean f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.i() == WireFormat$JavaType.MESSAGE) {
            if (bVar.g()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((p) it.next()).a()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof p)) {
                    if (value instanceof k) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((p) value).a()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static <T extends b<T>> g<T> h() {
        return new g<>();
    }

    public static Object i(d dVar, WireFormat$FieldType wireFormat$FieldType) {
        switch (a.f32465b[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(dVar.k()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(dVar.j()));
            case 3:
                return Long.valueOf(dVar.m());
            case 4:
                return Long.valueOf(dVar.m());
            case 5:
                return Integer.valueOf(dVar.l());
            case 6:
                return Long.valueOf(dVar.k());
            case 7:
                return Integer.valueOf(dVar.j());
            case 8:
                return Boolean.valueOf(dVar.m() != 0);
            case 9:
                int iL = dVar.l();
                int i10 = dVar.f32444b;
                int i11 = dVar.f32446d;
                if (iL > i10 - i11 || iL <= 0) {
                    return iL == 0 ? "" : new String(dVar.i(iL), "UTF-8");
                }
                String str = new String(dVar.f32443a, i11, iL, "UTF-8");
                dVar.f32446d += iL;
                return str;
            case 10:
                return dVar.f();
            case 11:
                return Integer.valueOf(dVar.l());
            case 12:
                return Integer.valueOf(dVar.j());
            case 13:
                return Long.valueOf(dVar.k());
            case 14:
                int iL2 = dVar.l();
                return Integer.valueOf((-(iL2 & 1)) ^ (iL2 >>> 1));
            case 15:
                long jM = dVar.m();
                return Long.valueOf((-(jM & 1)) ^ (jM >>> 1));
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public static void k(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f32464a[wireFormat$FieldType.getJavaType().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof c) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof i.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                if (!(obj instanceof p) && !(obj instanceof k)) {
                    z10 = false;
                }
                z11 = z10;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void l(e eVar, WireFormat$FieldType wireFormat$FieldType, int i10, Object obj) throws IOException {
        if (wireFormat$FieldType != WireFormat$FieldType.GROUP) {
            eVar.x(i10, wireFormat$FieldType.getWireType());
            m(eVar, wireFormat$FieldType, obj);
        } else {
            eVar.x(i10, 3);
            ((p) obj).h(eVar);
            eVar.x(i10, 4);
        }
    }

    public static void m(e eVar, WireFormat$FieldType wireFormat$FieldType, Object obj) throws IOException {
        switch (a.f32465b[wireFormat$FieldType.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                eVar.getClass();
                eVar.u(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                eVar.getClass();
                eVar.t(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                eVar.w(((Long) obj).longValue());
                break;
            case 4:
                eVar.w(((Long) obj).longValue());
                break;
            case 5:
                eVar.n(((Integer) obj).intValue());
                break;
            case 6:
                eVar.u(((Long) obj).longValue());
                break;
            case 7:
                eVar.t(((Integer) obj).intValue());
                break;
            case 8:
                eVar.q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                eVar.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                eVar.v(bytes.length);
                eVar.s(bytes);
                break;
            case 10:
                if (!(obj instanceof c)) {
                    byte[] bArr = (byte[]) obj;
                    eVar.getClass();
                    eVar.v(bArr.length);
                    eVar.s(bArr);
                } else {
                    c cVar = (c) obj;
                    eVar.getClass();
                    eVar.v(cVar.size());
                    eVar.r(cVar);
                }
                break;
            case 11:
                eVar.v(((Integer) obj).intValue());
                break;
            case 12:
                eVar.t(((Integer) obj).intValue());
                break;
            case 13:
                eVar.u(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                eVar.v((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                eVar.w((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                eVar.getClass();
                ((p) obj).h(eVar);
                break;
            case 17:
                eVar.p((p) obj);
                break;
            case 18:
                if (!(obj instanceof i.a)) {
                    eVar.n(((Integer) obj).intValue());
                } else {
                    eVar.n(((i.a) obj).getNumber());
                }
                break;
        }
    }

    public final void a(h.e eVar, Object obj) {
        List arrayList;
        if (!eVar.f32477d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        k(eVar.f32476c, obj);
        Object objE = e(eVar);
        if (objE == null) {
            arrayList = new ArrayList();
            this.f32461a.put(eVar, arrayList);
        } else {
            arrayList = (List) objE;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g<FieldDescriptorType> clone() {
        t tVar;
        g<FieldDescriptorType> gVar = new g<>();
        int i10 = 0;
        while (true) {
            tVar = this.f32461a;
            if (i10 >= tVar.f32511b.size()) {
                break;
            }
            u<K, V>.b bVar = tVar.f32511b.get(i10);
            gVar.j((b) bVar.getKey(), bVar.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : tVar.c()) {
            gVar.j((b) entry.getKey(), entry.getValue());
        }
        gVar.f32463c = this.f32463c;
        return gVar;
    }

    public final Object e(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f32461a.get(fielddescriptortype);
        return obj instanceof k ? ((k) obj).a() : obj;
    }

    public final void g(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof k) {
            value = ((k) value).a();
        }
        boolean zG = key.g();
        t tVar = this.f32461a;
        if (zG) {
            Object objE = e(key);
            if (objE == null) {
                objE = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objE;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            tVar.put(key, objE);
            return;
        }
        if (key.i() != WireFormat$JavaType.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            tVar.put(key, value);
            return;
        }
        Object objE2 = e(key);
        if (objE2 != null) {
            tVar.put(key, key.b(((p) objE2).c(), (p) value).b());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        tVar.put(key, value);
    }

    public final void j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.g()) {
            k(fielddescriptortype.h(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k(fielddescriptortype.h(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof k) {
            this.f32463c = true;
        }
        this.f32461a.put(fielddescriptortype, obj);
    }
}
