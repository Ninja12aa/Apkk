package V3;

import a4.C0673b;
import a4.EnumC0674c;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends C0673b {

    /* renamed from: m0, reason: collision with root package name */
    public static final f f4604m0 = new f();

    /* renamed from: n0, reason: collision with root package name */
    public static final Object f4605n0 = new Object();

    /* renamed from: i0, reason: collision with root package name */
    public Object[] f4606i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f4607j0;

    /* renamed from: k0, reason: collision with root package name */
    public String[] f4608k0;

    /* renamed from: l0, reason: collision with root package name */
    public int[] f4609l0;

    @Override // a4.C0673b
    public final void F() {
        Y(EnumC0674c.END_ARRAY);
        d0();
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // a4.C0673b
    public final boolean H() {
        Y(EnumC0674c.BOOLEAN);
        boolean d6 = ((S3.s) d0()).d();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return d6;
    }

    @Override // a4.C0673b
    public final void J() {
        Y(EnumC0674c.BEGIN_ARRAY);
        e0(((S3.m) c0()).f4067H.iterator());
        this.f4609l0[this.f4607j0 - 1] = 0;
    }

    @Override // a4.C0673b
    public final String M() {
        return b0(false);
    }

    @Override // a4.C0673b
    public final void N() {
        Y(EnumC0674c.NULL);
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // a4.C0673b
    public final EnumC0674c R() {
        if (this.f4607j0 == 0) {
            return EnumC0674c.END_DOCUMENT;
        }
        Object c02 = c0();
        if (c02 instanceof Iterator) {
            boolean z3 = this.f4606i0[this.f4607j0 - 2] instanceof S3.q;
            Iterator it = (Iterator) c02;
            if (it.hasNext()) {
                if (z3) {
                    return EnumC0674c.NAME;
                }
                e0(it.next());
                return R();
            }
            if (z3) {
                return EnumC0674c.END_OBJECT;
            }
            return EnumC0674c.END_ARRAY;
        }
        if (c02 instanceof S3.q) {
            return EnumC0674c.BEGIN_OBJECT;
        }
        if (c02 instanceof S3.m) {
            return EnumC0674c.BEGIN_ARRAY;
        }
        if (c02 instanceof S3.s) {
            Serializable serializable = ((S3.s) c02).f4070H;
            if (serializable instanceof String) {
                return EnumC0674c.STRING;
            }
            if (serializable instanceof Boolean) {
                return EnumC0674c.BOOLEAN;
            }
            if (serializable instanceof Number) {
                return EnumC0674c.NUMBER;
            }
            throw new AssertionError();
        }
        if (c02 instanceof S3.p) {
            return EnumC0674c.NULL;
        }
        if (c02 == f4605n0) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new IOException("Custom JsonElement subclass " + c02.getClass().getName() + " is not supported");
    }

    public final void Y(EnumC0674c enumC0674c) {
        if (R() == enumC0674c) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC0674c + " but was " + R() + a0());
    }

    public final String Z(boolean z3) {
        StringBuilder sb = new StringBuilder("$");
        int i6 = 0;
        while (true) {
            int i7 = this.f4607j0;
            if (i6 < i7) {
                Object[] objArr = this.f4606i0;
                Object obj = objArr[i6];
                if (obj instanceof S3.m) {
                    i6++;
                    if (i6 < i7 && (objArr[i6] instanceof Iterator)) {
                        int i8 = this.f4609l0[i6];
                        if (z3 && i8 > 0 && (i6 == i7 - 1 || i6 == i7 - 2)) {
                            i8--;
                        }
                        sb.append('[');
                        sb.append(i8);
                        sb.append(']');
                    }
                } else if ((obj instanceof S3.q) && (i6 = i6 + 1) < i7 && (objArr[i6] instanceof Iterator)) {
                    sb.append('.');
                    String str = this.f4608k0[i6];
                    if (str != null) {
                        sb.append(str);
                    }
                }
                i6++;
            } else {
                return sb.toString();
            }
        }
    }

    public final String a0() {
        return " at path " + Z(false);
    }

    public final String b0(boolean z3) {
        String str;
        Y(EnumC0674c.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) c0()).next();
        String str2 = (String) entry.getKey();
        String[] strArr = this.f4608k0;
        int i6 = this.f4607j0 - 1;
        if (z3) {
            str = "<skipped>";
        } else {
            str = str2;
        }
        strArr[i6] = str;
        e0(entry.getValue());
        return str2;
    }

    public final Object c0() {
        return this.f4606i0[this.f4607j0 - 1];
    }

    @Override // a4.C0673b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4606i0 = new Object[]{f4605n0};
        this.f4607j0 = 1;
    }

    @Override // a4.C0673b
    public final void d() {
        Y(EnumC0674c.BEGIN_OBJECT);
        e0(((U3.m) ((S3.q) c0()).f4069H.entrySet()).iterator());
    }

    public final Object d0() {
        Object[] objArr = this.f4606i0;
        int i6 = this.f4607j0 - 1;
        this.f4607j0 = i6;
        Object obj = objArr[i6];
        objArr[i6] = null;
        return obj;
    }

    public final void e0(Object obj) {
        int i6 = this.f4607j0;
        Object[] objArr = this.f4606i0;
        if (i6 == objArr.length) {
            int i7 = i6 * 2;
            this.f4606i0 = Arrays.copyOf(objArr, i7);
            this.f4609l0 = Arrays.copyOf(this.f4609l0, i7);
            this.f4608k0 = (String[]) Arrays.copyOf(this.f4608k0, i7);
        }
        Object[] objArr2 = this.f4606i0;
        int i8 = this.f4607j0;
        this.f4607j0 = i8 + 1;
        objArr2[i8] = obj;
    }

    @Override // a4.C0673b
    public final void f() {
        Y(EnumC0674c.END_OBJECT);
        this.f4608k0[this.f4607j0 - 1] = null;
        d0();
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // a4.C0673b
    public final boolean hasNext() {
        EnumC0674c R3 = R();
        if (R3 != EnumC0674c.END_OBJECT && R3 != EnumC0674c.END_ARRAY && R3 != EnumC0674c.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    @Override // a4.C0673b
    public final String j() {
        EnumC0674c R3 = R();
        EnumC0674c enumC0674c = EnumC0674c.STRING;
        if (R3 != enumC0674c && R3 != EnumC0674c.NUMBER) {
            throw new IllegalStateException("Expected " + enumC0674c + " but was " + R3 + a0());
        }
        String f2 = ((S3.s) d0()).f();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return f2;
    }

    @Override // a4.C0673b
    public final void m() {
        int i6 = g.f4603a[R().ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        d0();
                        int i7 = this.f4607j0;
                        if (i7 > 0) {
                            int[] iArr = this.f4609l0;
                            int i8 = i7 - 1;
                            iArr[i8] = iArr[i8] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                f();
                return;
            }
            F();
            return;
        }
        b0(true);
    }

    @Override // a4.C0673b
    public final double nextDouble() {
        double parseDouble;
        EnumC0674c R3 = R();
        EnumC0674c enumC0674c = EnumC0674c.NUMBER;
        if (R3 != enumC0674c && R3 != EnumC0674c.STRING) {
            throw new IllegalStateException("Expected " + enumC0674c + " but was " + R3 + a0());
        }
        S3.s sVar = (S3.s) c0();
        if (sVar.f4070H instanceof Number) {
            parseDouble = sVar.g().doubleValue();
        } else {
            parseDouble = Double.parseDouble(sVar.f());
        }
        if (!this.f5477L && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + parseDouble);
        }
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return parseDouble;
    }

    @Override // a4.C0673b
    public final int nextInt() {
        int parseInt;
        EnumC0674c R3 = R();
        EnumC0674c enumC0674c = EnumC0674c.NUMBER;
        if (R3 != enumC0674c && R3 != EnumC0674c.STRING) {
            throw new IllegalStateException("Expected " + enumC0674c + " but was " + R3 + a0());
        }
        S3.s sVar = (S3.s) c0();
        if (sVar.f4070H instanceof Number) {
            parseInt = sVar.g().intValue();
        } else {
            parseInt = Integer.parseInt(sVar.f());
        }
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return parseInt;
    }

    @Override // a4.C0673b
    public final long nextLong() {
        long parseLong;
        EnumC0674c R3 = R();
        EnumC0674c enumC0674c = EnumC0674c.NUMBER;
        if (R3 != enumC0674c && R3 != EnumC0674c.STRING) {
            throw new IllegalStateException("Expected " + enumC0674c + " but was " + R3 + a0());
        }
        S3.s sVar = (S3.s) c0();
        if (sVar.f4070H instanceof Number) {
            parseLong = sVar.g().longValue();
        } else {
            parseLong = Long.parseLong(sVar.f());
        }
        d0();
        int i6 = this.f4607j0;
        if (i6 > 0) {
            int[] iArr = this.f4609l0;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return parseLong;
    }

    @Override // a4.C0673b
    public final String o() {
        return Z(false);
    }

    @Override // a4.C0673b
    public final String t() {
        return Z(true);
    }

    @Override // a4.C0673b
    public final String toString() {
        return h.class.getSimpleName() + a0();
    }
}
