package O0;

import android.net.Uri;
import android.util.SparseArray;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import org.apache.tika.utils.StringUtils;
import x4.AbstractC1484t;
import x4.n0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n implements Closeable {

    /* renamed from: A, reason: collision with root package name */
    public t3.o f4892A;

    /* renamed from: B, reason: collision with root package name */
    public int f4893B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4894C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f4895D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f4896E;

    /* renamed from: F, reason: collision with root package name */
    public long f4897F;

    /* renamed from: a, reason: collision with root package name */
    public final F0.i f4898a;

    /* renamed from: b, reason: collision with root package name */
    public final F0.i f4899b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4900c;

    /* renamed from: d, reason: collision with root package name */
    public final SocketFactory f4901d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f4902e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    public final SparseArray f4903f = new SparseArray();

    /* renamed from: t, reason: collision with root package name */
    public final D0.k f4904t;

    /* renamed from: u, reason: collision with root package name */
    public Uri f4905u;

    /* renamed from: v, reason: collision with root package name */
    public z f4906v;

    /* renamed from: w, reason: collision with root package name */
    public G0.u f4907w;

    /* renamed from: x, reason: collision with root package name */
    public String f4908x;

    /* renamed from: y, reason: collision with root package name */
    public long f4909y;

    /* renamed from: z, reason: collision with root package name */
    public m f4910z;

    public n(F0.i iVar, F0.i iVar2, String str, Uri uri, SocketFactory socketFactory) {
        Uri build;
        this.f4898a = iVar;
        this.f4899b = iVar2;
        this.f4900c = str;
        this.f4901d = socketFactory;
        D0.k kVar = new D0.k();
        kVar.f1286c = this;
        this.f4904t = kVar;
        Pattern pattern = A.f4767a;
        if (uri.getUserInfo() == null) {
            build = uri;
        } else {
            String encodedAuthority = uri.getEncodedAuthority();
            encodedAuthority.getClass();
            AbstractC1506a.c(encodedAuthority.contains("@"));
            String str2 = AbstractC1527v.f17731a;
            build = uri.buildUpon().encodedAuthority(encodedAuthority.split("@", -1)[1]).build();
        }
        this.f4905u = build;
        this.f4906v = new z(new A0.l(this));
        this.f4909y = 60000L;
        this.f4907w = A.d(uri);
        this.f4897F = -9223372036854775807L;
        this.f4893B = -1;
    }

    public static void a(n nVar, F0.b bVar) {
        nVar.getClass();
        if (nVar.f4894C) {
            nVar.f4899b.c(bVar);
            return;
        }
        String message = bVar.getMessage();
        if (message == null) {
            message = StringUtils.EMPTY;
        }
        nVar.f4898a.f(message, bVar);
    }

    public final void b() {
        long Y3;
        q qVar = (q) this.f4902e.pollFirst();
        if (qVar == null) {
            s sVar = (s) this.f4899b.f2143b;
            long j9 = sVar.f4924A;
            if (j9 != -9223372036854775807L) {
                Y3 = AbstractC1527v.Y(j9);
            } else {
                long j10 = sVar.f4925B;
                Y3 = j10 != -9223372036854775807L ? AbstractC1527v.Y(j10) : 0L;
            }
            sVar.f4936d.e(Y3);
            return;
        }
        Uri uri = qVar.f4915b.f4842b.f4957b;
        AbstractC1506a.j(qVar.f4916c);
        String str = qVar.f4916c;
        String str2 = this.f4908x;
        D0.k kVar = this.f4904t;
        ((n) kVar.f1286c).f4893B = 0;
        AbstractC1484t.c("Transport", str);
        kVar.q(kVar.k(10, str2, n0.e(1, new Object[]{"Transport", str}, null), uri));
    }

    public final Socket c(Uri uri) {
        AbstractC1506a.c(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.f4901d.createSocket(host, port);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m mVar = this.f4910z;
        if (mVar != null) {
            mVar.close();
            this.f4910z = null;
            Uri uri = this.f4905u;
            String str = this.f4908x;
            str.getClass();
            D0.k kVar = this.f4904t;
            n nVar = (n) kVar.f1286c;
            int i9 = nVar.f4893B;
            if (i9 != -1 && i9 != 0) {
                nVar.f4893B = 0;
                kVar.q(kVar.k(12, str, n0.f17576t, uri));
            }
        }
        this.f4906v.close();
    }

    public final void d(long j9) {
        if (this.f4893B == 2 && !this.f4896E) {
            Uri uri = this.f4905u;
            String str = this.f4908x;
            str.getClass();
            D0.k kVar = this.f4904t;
            n nVar = (n) kVar.f1286c;
            AbstractC1506a.i(nVar.f4893B == 2);
            kVar.q(kVar.k(5, str, n0.f17576t, uri));
            nVar.f4896E = true;
        }
        this.f4897F = j9;
    }

    public final void e(long j9) {
        Uri uri = this.f4905u;
        String str = this.f4908x;
        str.getClass();
        D0.k kVar = this.f4904t;
        int i9 = ((n) kVar.f1286c).f4893B;
        AbstractC1506a.i(i9 == 1 || i9 == 2);
        C c3 = C.f4779c;
        Object[] objArr = {Double.valueOf(j9 / 1000.0d)};
        String str2 = AbstractC1527v.f17731a;
        kVar.q(kVar.k(6, str, n0.e(1, new Object[]{"Range", String.format(Locale.US, "npt=%.3f-", objArr)}, null), uri));
    }
}
