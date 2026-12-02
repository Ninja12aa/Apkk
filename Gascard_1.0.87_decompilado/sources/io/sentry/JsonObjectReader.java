package io.sentry;

import H.C0111y0;
import j$.util.DesugarTimeZone;
import java.io.Reader;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class JsonObjectReader implements ObjectReader {

    /* renamed from: H, reason: collision with root package name */
    public final io.sentry.vendor.gson.stream.a f8572H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayDeque f8573L = new ArrayDeque();

    /* renamed from: M, reason: collision with root package name */
    public int f8574M = 0;

    public JsonObjectReader(Reader reader) {
        this.f8572H = new io.sentry.vendor.gson.stream.a(reader);
    }

    @Override // io.sentry.ObjectReader
    public final HashMap D(ILogger iLogger, I i6) {
        boolean z3;
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        d();
        HashMap hashMap = new HashMap();
        if (aVar.hasNext()) {
            while (true) {
                String M6 = aVar.M();
                S s6 = new S(this.f8574M, aVar.peek());
                this.f8573L.addLast(s6);
                try {
                    try {
                        hashMap.put(M6, i6.deserialize(this, iLogger));
                    } catch (Exception e5) {
                        iLogger.E(SentryLevel.WARNING, "Failed to deserialize object in map.", e5);
                        try {
                            q(s6);
                            z3 = true;
                        } catch (Exception e6) {
                            iLogger.E(SentryLevel.ERROR, "Stream unrecoverable, aborting map deserialization.", e6);
                            z3 = false;
                        }
                        if (!z3) {
                            a(s6);
                            break;
                        }
                    }
                    a(s6);
                    if (aVar.peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && aVar.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                } catch (Throwable th) {
                    a(s6);
                    throw th;
                }
            }
        }
        f();
        return hashMap;
    }

    @Override // io.sentry.ObjectReader
    public final void F() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 4) {
            int i7 = aVar.f10441f0;
            aVar.f10441f0 = i7 - 1;
            int[] iArr = aVar.h0;
            int i8 = i7 - 2;
            iArr[i8] = iArr[i8] + 1;
            aVar.f10436a0 = 0;
            this.f8574M--;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + aVar.peek() + aVar.q());
    }

    @Override // io.sentry.ObjectReader
    public final ArrayList I(ILogger iLogger, I i6) {
        boolean z3;
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        J();
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!aVar.hasNext()) {
                break;
            }
            S s6 = new S(this.f8574M, aVar.peek());
            this.f8573L.addLast(s6);
            try {
                try {
                    arrayList.add(i6.deserialize(this, iLogger));
                } catch (Exception e5) {
                    iLogger.E(SentryLevel.WARNING, "Failed to deserialize object in list.", e5);
                    try {
                        q(s6);
                        z3 = true;
                    } catch (Exception e6) {
                        iLogger.E(SentryLevel.ERROR, "Stream unrecoverable, aborting list deserialization.", e6);
                        z3 = false;
                    }
                    if (!z3) {
                        a(s6);
                        break;
                    }
                }
                a(s6);
            } catch (Throwable th) {
                a(s6);
                throw th;
            }
        }
        F();
        return arrayList;
    }

    @Override // io.sentry.ObjectReader
    public final void J() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 3) {
            aVar.H(1);
            aVar.h0[aVar.f10441f0 - 1] = 0;
            aVar.f10436a0 = 0;
            b();
            this.f8574M++;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + aVar.peek() + aVar.q());
    }

    @Override // io.sentry.ObjectReader
    public final Double K() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // io.sentry.ObjectReader
    public final String M() {
        return this.f8572H.M();
    }

    @Override // io.sentry.ObjectReader
    public final Date O(ILogger iLogger) {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return ObjectReader.G(j(), iLogger);
    }

    public final void a(S s6) {
        if (s6 == null) {
            return;
        }
        ArrayDeque arrayDeque = this.f8573L;
        if (!arrayDeque.isEmpty() && arrayDeque.peekLast() == s6) {
            arrayDeque.removeLast();
        } else {
            arrayDeque.remove(s6);
        }
    }

    public final void b() {
        S s6 = (S) this.f8573L.peekLast();
        if (s6 != null) {
            s6.f8658c = true;
        }
    }

    public final boolean c() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        boolean z3 = false;
        if (i6 == 5) {
            aVar.f10436a0 = 0;
            int[] iArr = aVar.h0;
            int i7 = aVar.f10441f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            z3 = true;
        } else if (i6 == 6) {
            aVar.f10436a0 = 0;
            int[] iArr2 = aVar.h0;
            int i8 = aVar.f10441f0 - 1;
            iArr2[i8] = iArr2[i8] + 1;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + aVar.peek() + aVar.q());
        }
        b();
        return z3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8572H.close();
    }

    @Override // io.sentry.ObjectReader
    public final void d() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 1) {
            aVar.H(3);
            aVar.f10436a0 = 0;
            b();
            this.f8574M++;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + aVar.peek() + aVar.q());
    }

    @Override // io.sentry.ObjectReader
    public final void e(boolean z3) {
        this.f8572H.f10430L = z3;
    }

    @Override // io.sentry.ObjectReader
    public final void f() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 2) {
            int i7 = aVar.f10441f0;
            int i8 = i7 - 1;
            aVar.f10441f0 = i8;
            aVar.f10442g0[i8] = null;
            int[] iArr = aVar.h0;
            int i9 = i7 - 2;
            iArr[i9] = iArr[i9] + 1;
            aVar.f10436a0 = 0;
            this.f8574M--;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + aVar.peek() + aVar.q());
    }

    @Override // io.sentry.ObjectReader
    public final Boolean h() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return Boolean.valueOf(c());
    }

    @Override // io.sentry.ObjectReader
    public final boolean hasNext() {
        return this.f8572H.hasNext();
    }

    @Override // io.sentry.ObjectReader
    public final String j() {
        String str;
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 10) {
            str = aVar.E();
        } else if (i6 == 8) {
            str = aVar.C('\'');
        } else if (i6 == 9) {
            str = aVar.C('\"');
        } else if (i6 == 11) {
            str = aVar.f10439d0;
            aVar.f10439d0 = null;
        } else if (i6 == 15) {
            str = Long.toString(aVar.f10437b0);
        } else if (i6 == 16) {
            str = new String(aVar.f10431M, aVar.f10432Q, aVar.f10438c0);
            aVar.f10432Q += aVar.f10438c0;
        } else {
            throw new IllegalStateException("Expected a string but was " + aVar.peek() + aVar.q());
        }
        aVar.f10436a0 = 0;
        int[] iArr = aVar.h0;
        int i7 = aVar.f10441f0 - 1;
        iArr[i7] = iArr[i7] + 1;
        b();
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x009d. Please report as an issue. */
    @Override // io.sentry.ObjectReader
    public final void m() {
        io.sentry.vendor.gson.stream.a aVar;
        int i6 = 0;
        do {
            aVar = this.f8572H;
            int i7 = aVar.f10436a0;
            if (i7 == 0) {
                i7 = aVar.b();
            }
            if (i7 == 3) {
                aVar.H(1);
            } else if (i7 == 1) {
                aVar.H(3);
            } else {
                if (i7 == 4) {
                    aVar.f10441f0--;
                } else if (i7 == 2) {
                    aVar.f10441f0--;
                } else {
                    if (i7 != 14 && i7 != 10) {
                        if (i7 != 8 && i7 != 12) {
                            if (i7 != 9 && i7 != 13) {
                                if (i7 == 16) {
                                    aVar.f10432Q += aVar.f10438c0;
                                }
                            } else {
                                aVar.N('\"');
                            }
                        } else {
                            aVar.N('\'');
                        }
                    } else {
                        do {
                            int i8 = 0;
                            while (true) {
                                int i9 = aVar.f10432Q + i8;
                                if (i9 < aVar.f10433X) {
                                    char c6 = aVar.f10431M[i9];
                                    if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                                        if (c6 != '#') {
                                            if (c6 != ',') {
                                                if (c6 != '/' && c6 != '=') {
                                                    if (c6 != '{' && c6 != '}' && c6 != ':') {
                                                        if (c6 != ';') {
                                                            switch (c6) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    break;
                                                                default:
                                                                    i8++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    aVar.f10432Q = i9;
                                }
                            }
                            aVar.a();
                            aVar.f10432Q += i8;
                        } while (aVar.c(1));
                    }
                    aVar.f10436a0 = 0;
                }
                i6--;
                aVar.f10436a0 = 0;
            }
            i6++;
            aVar.f10436a0 = 0;
        } while (i6 != 0);
        int[] iArr = aVar.h0;
        int i10 = aVar.f10441f0 - 1;
        iArr[i10] = iArr[i10] + 1;
        aVar.f10442g0[i10] = "null";
        b();
    }

    @Override // io.sentry.ObjectReader
    public final Integer n() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // io.sentry.ObjectReader
    public final double nextDouble() {
        double nextDouble = this.f8572H.nextDouble();
        b();
        return nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public final float nextFloat() {
        double nextDouble = this.f8572H.nextDouble();
        b();
        return (float) nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public final int nextInt() {
        char c6;
        int parseInt;
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 15) {
            long j = aVar.f10437b0;
            parseInt = (int) j;
            if (j == parseInt) {
                aVar.f10436a0 = 0;
                int[] iArr = aVar.h0;
                int i7 = aVar.f10441f0 - 1;
                iArr[i7] = iArr[i7] + 1;
            } else {
                throw new NumberFormatException("Expected an int but was " + aVar.f10437b0 + aVar.q());
            }
        } else {
            if (i6 == 16) {
                aVar.f10439d0 = new String(aVar.f10431M, aVar.f10432Q, aVar.f10438c0);
                aVar.f10432Q += aVar.f10438c0;
            } else {
                if (i6 != 8 && i6 != 9 && i6 != 10) {
                    throw new IllegalStateException("Expected an int but was " + aVar.peek() + aVar.q());
                }
                if (i6 == 10) {
                    aVar.f10439d0 = aVar.E();
                } else {
                    if (i6 == 8) {
                        c6 = '\'';
                    } else {
                        c6 = '\"';
                    }
                    aVar.f10439d0 = aVar.C(c6);
                }
                try {
                    parseInt = Integer.parseInt(aVar.f10439d0);
                    aVar.f10436a0 = 0;
                    int[] iArr2 = aVar.h0;
                    int i8 = aVar.f10441f0 - 1;
                    iArr2[i8] = iArr2[i8] + 1;
                } catch (NumberFormatException unused) {
                }
            }
            aVar.f10436a0 = 11;
            double parseDouble = Double.parseDouble(aVar.f10439d0);
            parseInt = (int) parseDouble;
            if (parseInt == parseDouble) {
                aVar.f10439d0 = null;
                aVar.f10436a0 = 0;
                int[] iArr3 = aVar.h0;
                int i9 = aVar.f10441f0 - 1;
                iArr3[i9] = iArr3[i9] + 1;
            } else {
                throw new NumberFormatException("Expected an int but was " + aVar.f10439d0 + aVar.q());
            }
        }
        b();
        return parseInt;
    }

    @Override // io.sentry.ObjectReader
    public final long nextLong() {
        char c6;
        long j;
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 15) {
            aVar.f10436a0 = 0;
            int[] iArr = aVar.h0;
            int i7 = aVar.f10441f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            j = aVar.f10437b0;
        } else {
            if (i6 == 16) {
                aVar.f10439d0 = new String(aVar.f10431M, aVar.f10432Q, aVar.f10438c0);
                aVar.f10432Q += aVar.f10438c0;
            } else {
                if (i6 != 8 && i6 != 9 && i6 != 10) {
                    throw new IllegalStateException("Expected a long but was " + aVar.peek() + aVar.q());
                }
                if (i6 == 10) {
                    aVar.f10439d0 = aVar.E();
                } else {
                    if (i6 == 8) {
                        c6 = '\'';
                    } else {
                        c6 = '\"';
                    }
                    aVar.f10439d0 = aVar.C(c6);
                }
                try {
                    long parseLong = Long.parseLong(aVar.f10439d0);
                    aVar.f10436a0 = 0;
                    int[] iArr2 = aVar.h0;
                    int i8 = aVar.f10441f0 - 1;
                    iArr2[i8] = iArr2[i8] + 1;
                    j = parseLong;
                } catch (NumberFormatException unused) {
                }
            }
            aVar.f10436a0 = 11;
            double parseDouble = Double.parseDouble(aVar.f10439d0);
            long j6 = (long) parseDouble;
            if (j6 == parseDouble) {
                aVar.f10439d0 = null;
                aVar.f10436a0 = 0;
                int[] iArr3 = aVar.h0;
                int i9 = aVar.f10441f0 - 1;
                iArr3[i9] = iArr3[i9] + 1;
                j = j6;
            } else {
                throw new NumberFormatException("Expected a long but was " + aVar.f10439d0 + aVar.q());
            }
        }
        b();
        return j;
    }

    public final void o() {
        io.sentry.vendor.gson.stream.a aVar = this.f8572H;
        int i6 = aVar.f10436a0;
        if (i6 == 0) {
            i6 = aVar.b();
        }
        if (i6 == 7) {
            aVar.f10436a0 = 0;
            int[] iArr = aVar.h0;
            int i7 = aVar.f10441f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            b();
            return;
        }
        throw new IllegalStateException("Expected null but was " + aVar.peek() + aVar.q());
    }

    @Override // io.sentry.ObjectReader
    public final io.sentry.vendor.gson.stream.b peek() {
        return this.f8572H.peek();
    }

    public final void q(S s6) {
        io.sentry.vendor.gson.stream.a aVar;
        while (true) {
            int i6 = this.f8574M;
            int i7 = s6.f8656a;
            aVar = this.f8572H;
            if (i6 <= i7) {
                break;
            }
            io.sentry.vendor.gson.stream.b peek = aVar.peek();
            if (peek == io.sentry.vendor.gson.stream.b.END_OBJECT) {
                f();
            } else if (peek == io.sentry.vendor.gson.stream.b.END_ARRAY) {
                F();
            } else {
                m();
            }
        }
        if (!s6.f8658c && aVar.peek() == s6.f8657b) {
            m();
        }
    }

    @Override // io.sentry.ObjectReader
    public final Float r() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return Float.valueOf(nextFloat());
    }

    @Override // io.sentry.ObjectReader
    public final void s(ILogger iLogger, AbstractMap abstractMap, String str) {
        S s6;
        S s7 = null;
        try {
            try {
                s6 = new S(this.f8574M, this.f8572H.peek());
                this.f8573L.addLast(s6);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e5) {
            e = e5;
        }
        try {
            abstractMap.put(str, y());
            a(s6);
        } catch (Exception e6) {
            e = e6;
            s7 = s6;
            iLogger.C(SentryLevel.ERROR, e, "Error deserializing unknown key: %s", str);
            if (s7 != null) {
                try {
                    q(s7);
                } catch (Exception e7) {
                    iLogger.E(SentryLevel.ERROR, "Stream unrecoverable after unknown key deserialization failure.", e7);
                }
            }
            a(s7);
        } catch (Throwable th2) {
            th = th2;
            s7 = s6;
            a(s7);
            throw th;
        }
    }

    @Override // io.sentry.ObjectReader
    public final Long u() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // io.sentry.ObjectReader
    public final Object v(ILogger iLogger, I i6) {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return i6.deserialize(this, iLogger);
    }

    @Override // io.sentry.ObjectReader
    public final TimeZone x(ILogger iLogger) {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        try {
            return DesugarTimeZone.getTimeZone(j());
        } catch (Exception e5) {
            iLogger.E(SentryLevel.ERROR, "Error when deserializing TimeZone", e5);
            return null;
        }
    }

    @Override // io.sentry.ObjectReader
    public final Object y() {
        C0111y0 c0111y0 = new C0111y0();
        boolean z3 = false;
        while (!z3) {
            int[] iArr = K.f8575a;
            io.sentry.vendor.gson.stream.a aVar = this.f8572H;
            int i6 = iArr[aVar.peek().ordinal()];
            ArrayList arrayList = c0111y0.f1381a;
            switch (i6) {
                case 1:
                    J();
                    arrayList.add(new N());
                    break;
                case 2:
                    F();
                    z3 = c0111y0.e();
                    break;
                case 3:
                    d();
                    arrayList.add(new O());
                    break;
                case 4:
                    f();
                    z3 = c0111y0.e();
                    break;
                case 5:
                    arrayList.add(new P(aVar.M()));
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    final int i7 = 0;
                    z3 = c0111y0.f(new L(this) { // from class: io.sentry.J

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ JsonObjectReader f8569L;

                        {
                            this.f8569L = this;
                        }

                        @Override // io.sentry.L
                        public final Object g() {
                            switch (i7) {
                                case 0:
                                    return this.f8569L.j();
                                default:
                                    return Boolean.valueOf(this.f8569L.c());
                            }
                        }
                    });
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    z3 = c0111y0.f(new A.h(c0111y0, 18, this));
                    break;
                case 8:
                    final int i8 = 1;
                    z3 = c0111y0.f(new L(this) { // from class: io.sentry.J

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ JsonObjectReader f8569L;

                        {
                            this.f8569L = this;
                        }

                        @Override // io.sentry.L
                        public final Object g() {
                            switch (i8) {
                                case 0:
                                    return this.f8569L.j();
                                default:
                                    return Boolean.valueOf(this.f8569L.c());
                            }
                        }
                    });
                    break;
                case 9:
                    o();
                    z3 = c0111y0.f(new f3.p(12));
                    break;
                case 10:
                    z3 = true;
                    break;
            }
        }
        M d6 = c0111y0.d();
        if (d6 != null) {
            return d6.getValue();
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String z() {
        if (this.f8572H.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            o();
            return null;
        }
        return j();
    }
}
