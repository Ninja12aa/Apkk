package wa;

import aa.k;
import aa.x;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.j3;
import ea.g;
import ha.d;
import ha.f;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kb.b0;
import kb.d0;
import kb.h;
import kb.i;
import kb.t;
import o9.f0;
import o9.o;
import o9.p;
import o9.w;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import va.c0;
import va.e;
import va.e0;
import va.r;
import va.u;
import va.v;
import va.z;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f35460a;

    /* renamed from: b, reason: collision with root package name */
    public static final u f35461b = u.f35118b.g(new String[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f35462c;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f35463d;

    /* renamed from: e, reason: collision with root package name */
    private static final t f35464e;

    /* renamed from: f, reason: collision with root package name */
    public static final TimeZone f35465f;

    /* renamed from: g, reason: collision with root package name */
    private static final f f35466g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f35467h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f35468i;

    static final class a implements r.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f35469a;

        a(r rVar) {
            this.f35469a = rVar;
        }

        @Override // va.r.c
        public final r a(e eVar) {
            k.f(eVar, "it");
            return this.f35469a;
        }
    }

    static final class b implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35470a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f35471b;

        b(String str, boolean z10) {
            this.f35470a = str;
            this.f35471b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f35470a);
            thread.setDaemon(this.f35471b);
            return thread;
        }
    }

    static {
        String h02;
        String i02;
        byte[] bArr = new byte[0];
        f35460a = bArr;
        f35462c = e0.a.c(e0.f34951a, bArr, null, 1, null);
        f35463d = c0.a.c(c0.f34895a, bArr, null, 0, 0, 7, null);
        t.a aVar = t.f30266d;
        i.a aVar2 = i.f30244e;
        f35464e = aVar.d(aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe"), aVar2.b("0000ffff"), aVar2.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        k.c(timeZone);
        f35465f = timeZone;
        f35466g = new f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f35467h = false;
        String name = z.class.getName();
        k.e(name, "OkHttpClient::class.java.name");
        h02 = ha.r.h0(name, "okhttp3.");
        i02 = ha.r.i0(h02, "Client");
        f35468i = i02;
    }

    public static final int A(String str, int i10) {
        k.f(str, "$this$indexOfNonWhitespace");
        int length = str.length();
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final String[] B(String[] strArr, String[] strArr2, Comparator comparator) {
        k.f(strArr, "$this$intersect");
        k.f(strArr2, "other");
        k.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i10]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i10++;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final boolean C(eb.a aVar, File file) {
        k.f(aVar, "$this$isCivilized");
        k.f(file, "file");
        b0 b10 = aVar.b(file);
        try {
            try {
                aVar.f(file);
                x9.c.a(b10, null);
                return true;
            } catch (IOException unused) {
                n9.u uVar = n9.u.f31761a;
                x9.c.a(b10, null);
                aVar.f(file);
                return false;
            }
        } finally {
        }
    }

    public static final boolean D(Socket socket, h hVar) {
        k.f(socket, "$this$isHealthy");
        k.f(hVar, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z10 = !hVar.K();
                socket.setSoTimeout(soTimeout);
                return z10;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final int E(char c10) {
        if ('0' <= c10 && '9' >= c10) {
            return c10 - PolyshapeWriter.KEY_POINT;
        }
        if ('a' <= c10 && 'f' >= c10) {
            return c10 - 'W';
        }
        if ('A' <= c10 && 'F' >= c10) {
            return c10 - '7';
        }
        return -1;
    }

    public static final Charset F(h hVar, Charset charset) {
        Charset charset2;
        String str;
        k.f(hVar, "$this$readBomAsCharset");
        k.f(charset, "default");
        int o10 = hVar.o(f35464e);
        if (o10 == -1) {
            return charset;
        }
        if (o10 == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (o10 == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else {
            if (o10 != 2) {
                if (o10 == 3) {
                    return d.f28722a.a();
                }
                if (o10 == 4) {
                    return d.f28722a.b();
                }
                throw new AssertionError();
            }
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        }
        k.e(charset2, str);
        return charset2;
    }

    public static final int G(h hVar) {
        k.f(hVar, "$this$readMedium");
        return b(hVar.readByte(), j3.f23711c) | (b(hVar.readByte(), j3.f23711c) << 16) | (b(hVar.readByte(), j3.f23711c) << 8);
    }

    public static final int H(kb.f fVar, byte b10) {
        k.f(fVar, "$this$skipAll");
        int i10 = 0;
        while (!fVar.K() && fVar.h(0L) == b10) {
            i10++;
            fVar.readByte();
        }
        return i10;
    }

    public static final boolean I(d0 d0Var, int i10, TimeUnit timeUnit) {
        k.f(d0Var, "$this$skipAll");
        k.f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long c10 = d0Var.m().e() ? d0Var.m().c() - nanoTime : Long.MAX_VALUE;
        d0Var.m().d(Math.min(c10, timeUnit.toNanos(i10)) + nanoTime);
        try {
            kb.f fVar = new kb.f();
            while (d0Var.G0(fVar, 8192L) != -1) {
                fVar.a();
            }
            kb.e0 m10 = d0Var.m();
            if (c10 == Long.MAX_VALUE) {
                m10.a();
            } else {
                m10.d(nanoTime + c10);
            }
            return true;
        } catch (InterruptedIOException unused) {
            kb.e0 m11 = d0Var.m();
            if (c10 == Long.MAX_VALUE) {
                m11.a();
            } else {
                m11.d(nanoTime + c10);
            }
            return false;
        } catch (Throwable th) {
            kb.e0 m12 = d0Var.m();
            if (c10 == Long.MAX_VALUE) {
                m12.a();
            } else {
                m12.d(nanoTime + c10);
            }
            throw th;
        }
    }

    public static final ThreadFactory J(String str, boolean z10) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return new b(str, z10);
    }

    public static final List K(u uVar) {
        ea.d i10;
        k.f(uVar, "$this$toHeaderList");
        i10 = g.i(0, uVar.size());
        ArrayList arrayList = new ArrayList(p.p(i10, 10));
        Iterator it = i10.iterator();
        while (it.hasNext()) {
            int a10 = ((o9.b0) it).a();
            arrayList.add(new db.c(uVar.m(a10), uVar.q(a10)));
        }
        return arrayList;
    }

    public static final u L(List list) {
        k.f(list, "$this$toHeaders");
        u.a aVar = new u.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            db.c cVar = (db.c) it.next();
            aVar.c(cVar.a().z(), cVar.b().z());
        }
        return aVar.d();
    }

    public static final String M(int i10) {
        String hexString = Integer.toHexString(i10);
        k.e(hexString, "Integer.toHexString(this)");
        return hexString;
    }

    public static final String N(long j10) {
        String hexString = Long.toHexString(j10);
        k.e(hexString, "java.lang.Long.toHexString(this)");
        return hexString;
    }

    public static final String O(v vVar, boolean z10) {
        boolean G;
        String h10;
        k.f(vVar, "$this$toHostHeader");
        G = ha.r.G(vVar.h(), ":", false, 2, null);
        if (G) {
            h10 = '[' + vVar.h() + ']';
        } else {
            h10 = vVar.h();
        }
        if (!z10 && vVar.m() == v.f35122l.c(vVar.q())) {
            return h10;
        }
        return h10 + ':' + vVar.m();
    }

    public static /* synthetic */ String P(v vVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return O(vVar, z10);
    }

    public static final List Q(List list) {
        k.f(list, "$this$toImmutableList");
        List unmodifiableList = Collections.unmodifiableList(w.W(list));
        k.e(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final Map R(Map map) {
        Map d10;
        k.f(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            d10 = f0.d();
            return d10;
        }
        Map unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        k.e(unmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return unmodifiableMap;
    }

    public static final long S(String str, long j10) {
        k.f(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int T(String str, int i10) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > Api.BaseClientBuilder.API_PRIORITY_OTHER) {
                    return Api.BaseClientBuilder.API_PRIORITY_OTHER;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final String U(String str, int i10, int i11) {
        k.f(str, "$this$trimSubstring");
        int w10 = w(str, i10, i11);
        String substring = str.substring(w10, y(str, w10, i11));
        k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String V(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return U(str, i10, i11);
    }

    public static final Throwable W(Exception exc, List list) {
        k.f(exc, "$this$withSuppressed");
        k.f(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n9.b.a(exc, (Exception) it.next());
        }
        return exc;
    }

    public static final void X(kb.g gVar, int i10) {
        k.f(gVar, "$this$writeMedium");
        gVar.writeByte((i10 >>> 16) & j3.f23711c);
        gVar.writeByte((i10 >>> 8) & j3.f23711c);
        gVar.writeByte(i10 & j3.f23711c);
    }

    public static final void a(List list, Object obj) {
        k.f(list, "$this$addIfAbsent");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static final int b(byte b10, int i10) {
        return b10 & i10;
    }

    public static final int c(short s10, int i10) {
        return s10 & i10;
    }

    public static final long d(int i10, long j10) {
        return i10 & j10;
    }

    public static final r.c e(r rVar) {
        k.f(rVar, "$this$asFactory");
        return new a(rVar);
    }

    public static final boolean f(String str) {
        k.f(str, "$this$canParseAsIpAddress");
        return f35466g.a(str);
    }

    public static final boolean g(v vVar, v vVar2) {
        k.f(vVar, "$this$canReuseConnectionFor");
        k.f(vVar2, "other");
        return k.a(vVar.h(), vVar2.h()) && vVar.m() == vVar2.m() && k.a(vVar.q(), vVar2.q());
    }

    public static final int h(String str, long j10, TimeUnit timeUnit) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        if (!(j10 >= 0)) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        if (!(timeUnit != null)) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j10);
        if (!(millis <= ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER))) {
            throw new IllegalArgumentException((str + " too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((str + " too small.").toString());
    }

    public static final void i(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void j(Closeable closeable) {
        k.f(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void k(Socket socket) {
        k.f(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final String[] l(String[] strArr, String str) {
        int q10;
        k.f(strArr, "$this$concat");
        k.f(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        k.e(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        q10 = o9.k.q(strArr2);
        strArr2[q10] = str;
        return strArr2;
    }

    public static final int m(String str, char c10, int i10, int i11) {
        k.f(str, "$this$delimiterOffset");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int n(String str, String str2, int i10, int i11) {
        boolean F;
        k.f(str, "$this$delimiterOffset");
        k.f(str2, "delimiters");
        while (i10 < i11) {
            F = ha.r.F(str2, str.charAt(i10), false, 2, null);
            if (F) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int o(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return m(str, c10, i10, i11);
    }

    public static final boolean p(d0 d0Var, int i10, TimeUnit timeUnit) {
        k.f(d0Var, "$this$discard");
        k.f(timeUnit, "timeUnit");
        try {
            return I(d0Var, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String q(String str, Object... objArr) {
        k.f(str, "format");
        k.f(objArr, "args");
        x xVar = x.f550a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        k.e(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    public static final boolean r(String[] strArr, String[] strArr2, Comparator comparator) {
        k.f(strArr, "$this$hasIntersection");
        k.f(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long s(va.d0 d0Var) {
        k.f(d0Var, "$this$headersContentLength");
        String l10 = d0Var.k().l(HttpHeaders.CONTENT_LENGTH);
        if (l10 != null) {
            return S(l10, -1L);
        }
        return -1L;
    }

    public static final List t(Object... objArr) {
        List j10;
        k.f(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        j10 = o.j(Arrays.copyOf(objArr2, objArr2.length));
        List unmodifiableList = Collections.unmodifiableList(j10);
        k.e(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int u(String[] strArr, String str, Comparator comparator) {
        k.f(strArr, "$this$indexOf");
        k.f(str, "value");
        k.f(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], str) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int v(String str) {
        k.f(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (k.h(charAt, 31) <= 0 || k.h(charAt, j3.f23712d) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int w(String str, int i10, int i11) {
        k.f(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int x(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return w(str, i10, i11);
    }

    public static final int y(String str, int i10, int i11) {
        k.f(str, "$this$indexOfLastNonAsciiWhitespace");
        int i12 = i11 - 1;
        if (i12 >= i10) {
            while (true) {
                char charAt = str.charAt(i12);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i12 + 1;
                }
                if (i12 == i10) {
                    break;
                }
                i12--;
            }
        }
        return i10;
    }

    public static /* synthetic */ int z(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return y(str, i10, i11);
    }
}
