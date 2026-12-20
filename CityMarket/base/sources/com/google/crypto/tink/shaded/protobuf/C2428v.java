package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C2428v.b;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2428v<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2428v<?> f21393d = new C2428v<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0<T, Object> f21394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21396c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21398b;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f21398b = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21398b[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21398b[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21398b[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21398b[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21398b[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21398b[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21398b[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21398b[WireFormat$FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21398b[WireFormat$FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21398b[WireFormat$FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21398b[WireFormat$FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21398b[WireFormat$FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21398b[WireFormat$FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21398b[WireFormat$FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21398b[WireFormat$FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21398b[WireFormat$FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21398b[WireFormat$FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat$JavaType.values().length];
            f21397a = iArr2;
            try {
                iArr2[WireFormat$JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21397a[WireFormat$JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21397a[WireFormat$JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21397a[WireFormat$JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21397a[WireFormat$JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21397a[WireFormat$JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f21397a[WireFormat$JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f21397a[WireFormat$JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f21397a[WireFormat$JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        GeneratedMessageLite.a e(Q.a aVar, Q q10);

        boolean g();

        int getNumber();

        WireFormat$FieldType h();

        WireFormat$JavaType i();

        boolean isPacked();
    }

    private C2428v() {
        int i10 = h0.f21286g;
        this.f21394a = new g0();
    }

    private C2428v(h0<T, Object> h0Var) {
        this.f21394a = h0Var;
        m();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private C2428v(boolean z10) {
        this(new g0());
        int i10 = h0.f21286g;
        m();
    }

    public static int c(WireFormat$FieldType wireFormat$FieldType, int i10, Object obj) {
        int iU = AbstractC2419l.u(i10);
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            iU *= 2;
        }
        return d(wireFormat$FieldType, obj) + iU;
    }

    public static int d(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        switch (a.f21398b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC2419l.f21345b;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC2419l.f21345b;
                return 4;
            case 3:
                return AbstractC2419l.y(((Long) obj).longValue());
            case 4:
                return AbstractC2419l.y(((Long) obj).longValue());
            case 5:
                return AbstractC2419l.y(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC2419l.f21345b;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC2419l.f21345b;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC2419l.f21345b;
                return 1;
            case 9:
                return ((Q) obj).d();
            case 10:
                if (obj instanceof B) {
                    return AbstractC2419l.l((B) obj);
                }
                Logger logger6 = AbstractC2419l.f21345b;
                int iD = ((Q) obj).d();
                return AbstractC2419l.w(iD) + iD;
            case 11:
                return obj instanceof AbstractC2416i ? AbstractC2419l.c((AbstractC2416i) obj) : AbstractC2419l.t((String) obj);
            case 12:
                if (obj instanceof AbstractC2416i) {
                    return AbstractC2419l.c((AbstractC2416i) obj);
                }
                Logger logger7 = AbstractC2419l.f21345b;
                int length = ((byte[]) obj).length;
                return AbstractC2419l.w(length) + length;
            case 13:
                return AbstractC2419l.w(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger8 = AbstractC2419l.f21345b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger9 = AbstractC2419l.f21345b;
                return 8;
            case 16:
                return AbstractC2419l.p(((Integer) obj).intValue());
            case 17:
                return AbstractC2419l.r(((Long) obj).longValue());
            case 18:
                return obj instanceof C2432z.a ? AbstractC2419l.y(((C2432z.a) obj).getNumber()) : AbstractC2419l.y(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int e(b<?> bVar, Object obj) {
        WireFormat$FieldType wireFormat$FieldTypeH = bVar.h();
        int number = bVar.getNumber();
        if (!bVar.g()) {
            return c(wireFormat$FieldTypeH, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.isPacked()) {
            int iC = 0;
            while (i10 < size) {
                iC += c(wireFormat$FieldTypeH, number, list.get(i10));
                i10++;
            }
            return iC;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iD = 0;
        while (i10 < size) {
            iD += d(wireFormat$FieldTypeH, list.get(i10));
            i10++;
        }
        return AbstractC2419l.w(iD) + AbstractC2419l.u(number) + iD;
    }

    public static int g(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.i() != WireFormat$JavaType.MESSAGE || bVar.g() || bVar.isPacked()) {
            return e(bVar, value);
        }
        if (value instanceof B) {
            int number = ((b) entry.getKey()).getNumber();
            return AbstractC2419l.l((B) value) + AbstractC2419l.u(3) + AbstractC2419l.v(2, number) + (AbstractC2419l.u(1) * 2);
        }
        int number2 = ((b) entry.getKey()).getNumber();
        int iV = AbstractC2419l.v(2, number2) + (AbstractC2419l.u(1) * 2);
        int iU = AbstractC2419l.u(3);
        int iD = ((Q) value).d();
        return AbstractC2419l.w(iD) + iD + iU + iV;
    }

    public static <T extends b<T>> boolean k(Map.Entry<T, Object> entry) {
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
    public static void p(b bVar, Object obj) {
        WireFormat$FieldType wireFormat$FieldTypeH = bVar.h();
        Charset charset = C2432z.f21406a;
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f21397a[wireFormat$FieldTypeH.getJavaType().ordinal()]) {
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
                if (!(obj instanceof AbstractC2416i) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof C2432z.a)) {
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

    public static void q(AbstractC2419l abstractC2419l, WireFormat$FieldType wireFormat$FieldType, int i10, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            abstractC2419l.P(i10, 3);
            ((Q) obj).j(abstractC2419l);
            abstractC2419l.P(i10, 4);
            return;
        }
        abstractC2419l.P(i10, wireFormat$FieldType.getWireType());
        switch (a.f21398b[wireFormat$FieldType.ordinal()]) {
            case 1:
                abstractC2419l.H(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                abstractC2419l.F(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                abstractC2419l.T(((Long) obj).longValue());
                break;
            case 4:
                abstractC2419l.T(((Long) obj).longValue());
                break;
            case 5:
                abstractC2419l.J(((Integer) obj).intValue());
                break;
            case 6:
                abstractC2419l.H(((Long) obj).longValue());
                break;
            case 7:
                abstractC2419l.F(((Integer) obj).intValue());
                break;
            case 8:
                abstractC2419l.z(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((Q) obj).j(abstractC2419l);
                break;
            case 10:
                abstractC2419l.K((Q) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC2416i)) {
                    abstractC2419l.O((String) obj);
                } else {
                    abstractC2419l.D((AbstractC2416i) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC2416i)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC2419l.B(bArr.length, bArr);
                } else {
                    abstractC2419l.D((AbstractC2416i) obj);
                }
                break;
            case 13:
                abstractC2419l.R(((Integer) obj).intValue());
                break;
            case 14:
                abstractC2419l.F(((Integer) obj).intValue());
                break;
            case 15:
                abstractC2419l.H(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC2419l.R((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC2419l.T((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof C2432z.a)) {
                    abstractC2419l.J(((Integer) obj).intValue());
                } else {
                    abstractC2419l.J(((C2432z.a) obj).getNumber());
                }
                break;
        }
    }

    public final void a(GeneratedMessageLite.d dVar, Object obj) {
        List arrayList;
        if (!dVar.f21201d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        p(dVar, obj);
        Object objF = f(dVar);
        if (objF == null) {
            arrayList = new ArrayList();
            this.f21394a.put(dVar, arrayList);
        } else {
            arrayList = (List) objF;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2428v<T> clone() {
        C2428v<T> c2428v = new C2428v<>();
        h0<T, Object> h0Var = this.f21394a;
        int i10 = h0Var.f21288b;
        for (int i11 = 0; i11 < i10; i11++) {
            h0.c cVarC = h0Var.c(i11);
            c2428v.o((b) cVarC.getKey(), cVarC.getValue());
        }
        for (Map.Entry entry : h0Var.d()) {
            c2428v.o((b) entry.getKey(), entry.getValue());
        }
        c2428v.f21396c = this.f21396c;
        return c2428v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2428v) {
            return this.f21394a.equals(((C2428v) obj).f21394a);
        }
        return false;
    }

    public final Object f(T t10) {
        Object obj = this.f21394a.get(t10);
        if (!(obj instanceof B)) {
            return obj;
        }
        B b10 = (B) obj;
        return b10.a(b10.f21162e);
    }

    public final int h() {
        h0<T, Object> h0Var = this.f21394a;
        int i10 = h0Var.f21288b;
        int iE = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            h0.c cVarC = h0Var.c(i11);
            iE += e((b) cVarC.getKey(), cVarC.getValue());
        }
        for (Map.Entry entry : h0Var.d()) {
            iE += e((b) entry.getKey(), entry.getValue());
        }
        return iE;
    }

    public final int hashCode() {
        return this.f21394a.hashCode();
    }

    public final boolean i() {
        return this.f21394a.isEmpty();
    }

    public final boolean j() {
        h0<T, Object> h0Var = this.f21394a;
        int i10 = h0Var.f21288b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!k(h0Var.c(i11))) {
                return false;
            }
        }
        Iterator it = h0Var.d().iterator();
        while (it.hasNext()) {
            if (!k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<T, Object>> l() {
        h0<T, Object> h0Var = this.f21394a;
        if (h0Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f21396c ? new B.b(((h0.e) h0Var.entrySet()).iterator()) : ((h0.e) h0Var.entrySet()).iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        if (this.f21395b) {
            return;
        }
        h0<T, Object> h0Var = this.f21394a;
        int i10 = h0Var.f21288b;
        for (int i11 = 0; i11 < i10; i11++) {
            V value = h0Var.c(i11).getValue();
            if (value instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) value).y();
            }
        }
        Iterator it = h0Var.d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) value2).y();
            }
        }
        h0Var.g();
        this.f21395b = true;
    }

    public final void n(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof B;
        boolean zG = key.g();
        h0<T, Object> h0Var = this.f21394a;
        if (zG) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objF = f(key);
            List list = (List) value;
            int size = list.size();
            if (objF == null) {
                objF = new ArrayList(size);
            }
            List list2 = (List) objF;
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list2.add(obj);
            }
            h0Var.put(key, objF);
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
            h0Var.put(key, value);
            return;
        }
        Object objF2 = f(key);
        if (objF2 != null) {
            if (z10) {
                B b10 = (B) value;
                value = b10.a(b10.f21162e);
            }
            h0Var.put(key, key.e(((Q) objF2).c(), (Q) value).b());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        h0Var.put(key, value);
        if (z10) {
            this.f21396c = true;
        }
    }

    public final void o(T t10, Object obj) {
        if (!t10.g()) {
            p(t10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                p(t10, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof B) {
            this.f21396c = true;
        }
        this.f21394a.put(t10, obj);
    }
}
