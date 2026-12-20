package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1459v.b;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1459v<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1459v<?> f14826d = new C1459v<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0<T, Object> f14827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14829c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14831b;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f14831b = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14831b[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14831b[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14831b[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14831b[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14831b[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14831b[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14831b[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14831b[WireFormat$FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14831b[WireFormat$FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14831b[WireFormat$FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14831b[WireFormat$FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14831b[WireFormat$FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14831b[WireFormat$FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14831b[WireFormat$FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14831b[WireFormat$FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14831b[WireFormat$FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14831b[WireFormat$FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat$JavaType.values().length];
            f14830a = iArr2;
            try {
                iArr2[WireFormat$JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14830a[WireFormat$JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14830a[WireFormat$JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14830a[WireFormat$JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14830a[WireFormat$JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14830a[WireFormat$JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14830a[WireFormat$JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14830a[WireFormat$JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14830a[WireFormat$JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        boolean g();

        int getNumber();

        WireFormat$FieldType h();

        WireFormat$JavaType i();

        boolean isPacked();

        GeneratedMessageLite.a s(Q.a aVar, Q q10);
    }

    private C1459v() {
        int i10 = i0.f14725g;
        this.f14827a = new h0();
    }

    private C1459v(i0<T, Object> i0Var) {
        this.f14827a = i0Var;
        l();
    }

    public /* synthetic */ C1459v(i0 i0Var, a aVar) {
        this(i0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private C1459v(boolean z10) {
        this(new h0());
        int i10 = i0.f14725g;
        l();
    }

    public static int b(WireFormat$FieldType wireFormat$FieldType, int i10, Object obj) {
        int iV = AbstractC1450l.v(i10);
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            iV *= 2;
        }
        return c(wireFormat$FieldType, obj) + iV;
    }

    public static int c(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        switch (a.f14831b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC1450l.f14774b;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC1450l.f14774b;
                return 4;
            case 3:
                return AbstractC1450l.z(((Long) obj).longValue());
            case 4:
                return AbstractC1450l.z(((Long) obj).longValue());
            case 5:
                return AbstractC1450l.z(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC1450l.f14774b;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC1450l.f14774b;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC1450l.f14774b;
                return 1;
            case 9:
                Logger logger6 = AbstractC1450l.f14774b;
                return ((Q) obj).d();
            case 10:
                if (obj instanceof B) {
                    return AbstractC1450l.m((B) obj);
                }
                Logger logger7 = AbstractC1450l.f14774b;
                int iD = ((Q) obj).d();
                return AbstractC1450l.x(iD) + iD;
            case 11:
                return obj instanceof AbstractC1447i ? AbstractC1450l.d((AbstractC1447i) obj) : AbstractC1450l.u((String) obj);
            case 12:
                if (obj instanceof AbstractC1447i) {
                    return AbstractC1450l.d((AbstractC1447i) obj);
                }
                Logger logger8 = AbstractC1450l.f14774b;
                int length = ((byte[]) obj).length;
                return AbstractC1450l.x(length) + length;
            case 13:
                return AbstractC1450l.x(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC1450l.f14774b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC1450l.f14774b;
                return 8;
            case 16:
                return AbstractC1450l.q(((Integer) obj).intValue());
            case 17:
                return AbstractC1450l.s(((Long) obj).longValue());
            case 18:
                return obj instanceof C1463z.a ? AbstractC1450l.z(((C1463z.a) obj).getNumber()) : AbstractC1450l.z(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b<?> bVar, Object obj) {
        WireFormat$FieldType wireFormat$FieldTypeH = bVar.h();
        int number = bVar.getNumber();
        if (!bVar.g()) {
            return b(wireFormat$FieldTypeH, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.isPacked()) {
            int iB = 0;
            while (i10 < size) {
                iB += b(wireFormat$FieldTypeH, number, list.get(i10));
                i10++;
            }
            return iB;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iC = 0;
        while (i10 < size) {
            iC += c(wireFormat$FieldTypeH, list.get(i10));
            i10++;
        }
        return AbstractC1450l.x(iC) + AbstractC1450l.v(number) + iC;
    }

    public static int f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.i() != WireFormat$JavaType.MESSAGE || bVar.g() || bVar.isPacked()) {
            return d(bVar, value);
        }
        if (value instanceof B) {
            int number = ((b) entry.getKey()).getNumber();
            return AbstractC1450l.m((B) value) + AbstractC1450l.v(3) + AbstractC1450l.w(2, number) + (AbstractC1450l.v(1) * 2);
        }
        int number2 = ((b) entry.getKey()).getNumber();
        int iW = AbstractC1450l.w(2, number2) + (AbstractC1450l.v(1) * 2);
        int iV = AbstractC1450l.v(3);
        int iD = ((Q) value).d();
        return AbstractC1450l.x(iD) + iD + iV + iW;
    }

    public static <T extends b<T>> boolean j(Map.Entry<T, Object> entry) {
        boolean zA;
        T key = entry.getKey();
        if (key.i() == WireFormat$JavaType.MESSAGE) {
            if (!key.g()) {
                Object value = entry.getValue();
                if (value instanceof S) {
                    return ((S) value).a();
                }
                if (value instanceof B) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                if (obj instanceof S) {
                    zA = ((S) obj).a();
                } else {
                    if (!(obj instanceof B)) {
                        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                    }
                    zA = true;
                }
                if (!zA) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    public static void o(b bVar, Object obj) {
        WireFormat$FieldType wireFormat$FieldTypeH = bVar.h();
        Charset charset = C1463z.f14837a;
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f14830a[wireFormat$FieldTypeH.getJavaType().ordinal()]) {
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
                if (!(obj instanceof AbstractC1447i) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof C1463z.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                if (!(obj instanceof Q) && !(obj instanceof B)) {
                    z10 = false;
                }
                z11 = z10;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.h().getJavaType(), obj.getClass().getName()));
        }
    }

    public static void p(AbstractC1450l abstractC1450l, WireFormat$FieldType wireFormat$FieldType, int i10, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            abstractC1450l.S(i10, 3);
            ((Q) obj).j(abstractC1450l);
            abstractC1450l.S(i10, 4);
            return;
        }
        abstractC1450l.S(i10, wireFormat$FieldType.getWireType());
        switch (a.f14831b[wireFormat$FieldType.ordinal()]) {
            case 1:
                abstractC1450l.J(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                abstractC1450l.H(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                abstractC1450l.W(((Long) obj).longValue());
                break;
            case 4:
                abstractC1450l.W(((Long) obj).longValue());
                break;
            case 5:
                abstractC1450l.L(((Integer) obj).intValue());
                break;
            case 6:
                abstractC1450l.J(((Long) obj).longValue());
                break;
            case 7:
                abstractC1450l.H(((Integer) obj).intValue());
                break;
            case 8:
                abstractC1450l.B(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((Q) obj).j(abstractC1450l);
                break;
            case 10:
                abstractC1450l.N((Q) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC1447i)) {
                    abstractC1450l.R((String) obj);
                } else {
                    abstractC1450l.F((AbstractC1447i) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC1447i)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC1450l.D(bArr.length, bArr);
                } else {
                    abstractC1450l.F((AbstractC1447i) obj);
                }
                break;
            case 13:
                abstractC1450l.U(((Integer) obj).intValue());
                break;
            case 14:
                abstractC1450l.H(((Integer) obj).intValue());
                break;
            case 15:
                abstractC1450l.J(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC1450l.U((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC1450l.W((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof C1463z.a)) {
                    abstractC1450l.L(((Integer) obj).intValue());
                } else {
                    abstractC1450l.L(((C1463z.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C1459v<T> clone() {
        C1459v<T> c1459v = new C1459v<>();
        i0<T, Object> i0Var = this.f14827a;
        int size = i0Var.f14726a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<K, Object> entryC = i0Var.c(i10);
            c1459v.n((b) entryC.getKey(), entryC.getValue());
        }
        for (Map.Entry entry : i0Var.d()) {
            c1459v.n((b) entry.getKey(), entry.getValue());
        }
        c1459v.f14829c = this.f14829c;
        return c1459v;
    }

    public final Object e(T t10) {
        Object obj = this.f14827a.get(t10);
        if (!(obj instanceof B)) {
            return obj;
        }
        B b10 = (B) obj;
        return b10.a(b10.f14605e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1459v) {
            return this.f14827a.equals(((C1459v) obj).f14827a);
        }
        return false;
    }

    public final int g() {
        i0<T, Object> i0Var = this.f14827a;
        int size = i0Var.f14726a.size();
        int iD = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<K, Object> entryC = i0Var.c(i10);
            iD += d((b) entryC.getKey(), entryC.getValue());
        }
        for (Map.Entry entry : i0Var.d()) {
            iD += d((b) entry.getKey(), entry.getValue());
        }
        return iD;
    }

    public final boolean h() {
        return this.f14827a.isEmpty();
    }

    public final int hashCode() {
        return this.f14827a.hashCode();
    }

    public final boolean i() {
        i0<T, Object> i0Var = this.f14827a;
        int size = i0Var.f14726a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!j(i0Var.c(i10))) {
                return false;
            }
        }
        Iterator it = i0Var.d().iterator();
        while (it.hasNext()) {
            if (!j((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<T, Object>> k() {
        i0<T, Object> i0Var = this.f14827a;
        if (i0Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f14829c ? new B.c(i0Var.entrySet().iterator()) : i0Var.entrySet().iterator();
    }

    public final void l() {
        if (this.f14828b) {
            return;
        }
        i0<T, Object> i0Var = this.f14827a;
        int size = i0Var.f14726a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<K, Object> entryC = i0Var.c(i10);
            if (entryC.getValue() instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) entryC.getValue();
                generatedMessageLite.getClass();
                c0 c0Var = c0.f14696c;
                c0Var.getClass();
                c0Var.a(generatedMessageLite.getClass()).c(generatedMessageLite);
                generatedMessageLite.s();
            }
        }
        i0Var.g();
        this.f14828b = true;
    }

    public final void m(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof B;
        boolean zG = key.g();
        i0<T, Object> i0Var = this.f14827a;
        if (zG) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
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
            i0Var.put(key, objE);
            return;
        }
        if (key.i() != WireFormat$JavaType.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            i0Var.put(key, value);
            return;
        }
        Object objE2 = e(key);
        if (objE2 != null) {
            if (z10) {
                B b10 = (B) value;
                value = b10.a(b10.f14605e);
            }
            i0Var.put(key, key.s(((Q) objE2).c(), (Q) value).m());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        i0Var.put(key, value);
        if (z10) {
            this.f14829c = true;
        }
    }

    public final void n(T t10, Object obj) {
        if (!t10.g()) {
            o(t10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o(t10, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof B) {
            this.f14829c = true;
        }
        this.f14827a.put(t10, obj);
    }
}
