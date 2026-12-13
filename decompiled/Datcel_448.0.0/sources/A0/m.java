package A0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class m implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f52a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f53b;

    /* renamed from: c, reason: collision with root package name */
    public final h f54c;

    /* renamed from: d, reason: collision with root package name */
    public s f55d;

    /* renamed from: e, reason: collision with root package name */
    public C0003b f56e;

    /* renamed from: f, reason: collision with root package name */
    public e f57f;

    /* renamed from: t, reason: collision with root package name */
    public h f58t;

    /* renamed from: u, reason: collision with root package name */
    public D f59u;

    /* renamed from: v, reason: collision with root package name */
    public f f60v;

    /* renamed from: w, reason: collision with root package name */
    public z f61w;

    /* renamed from: x, reason: collision with root package name */
    public h f62x;

    public m(Context context, h hVar) {
        this.f52a = context.getApplicationContext();
        hVar.getClass();
        this.f54c = hVar;
        this.f53b = new ArrayList();
    }

    public static void c(h hVar, B b9) {
        if (hVar != null) {
            hVar.i(b9);
        }
    }

    public final void b(h hVar) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f53b;
            if (i9 >= arrayList.size()) {
                return;
            }
            hVar.i((B) arrayList.get(i9));
            i9++;
        }
    }

    @Override // A0.h
    public final void close() {
        h hVar = this.f62x;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.f62x = null;
            }
        }
    }

    @Override // A0.h
    public final void i(B b9) {
        b9.getClass();
        this.f54c.i(b9);
        this.f53b.add(b9);
        c(this.f55d, b9);
        c(this.f56e, b9);
        c(this.f57f, b9);
        c(this.f58t, b9);
        c(this.f59u, b9);
        c(this.f60v, b9);
        c(this.f61w, b9);
    }

    @Override // A0.h
    public final Map l() {
        h hVar = this.f62x;
        return hVar == null ? Collections.EMPTY_MAP : hVar.l();
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        h hVar = this.f62x;
        hVar.getClass();
        return hVar.read(bArr, i9, i10);
    }

    @Override // A0.h
    public final Uri s() {
        h hVar = this.f62x;
        if (hVar == null) {
            return null;
        }
        return hVar.s();
    }

    @Override // A0.h
    public final long z(k kVar) {
        AbstractC1506a.i(this.f62x == null);
        String scheme = kVar.f40a.getScheme();
        String str = AbstractC1527v.f17731a;
        Uri uri = kVar.f40a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f52a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f55d == null) {
                    s sVar = new s(false);
                    this.f55d = sVar;
                    b(sVar);
                }
                this.f62x = this.f55d;
            } else {
                if (this.f56e == null) {
                    C0003b c0003b = new C0003b(context);
                    this.f56e = c0003b;
                    b(c0003b);
                }
                this.f62x = this.f56e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f56e == null) {
                C0003b c0003b2 = new C0003b(context);
                this.f56e = c0003b2;
                b(c0003b2);
            }
            this.f62x = this.f56e;
        } else if ("content".equals(scheme)) {
            if (this.f57f == null) {
                e eVar = new e(context);
                this.f57f = eVar;
                b(eVar);
            }
            this.f62x = this.f57f;
        } else {
            boolean equals = "rtmp".equals(scheme);
            h hVar = this.f54c;
            if (equals) {
                if (this.f58t == null) {
                    try {
                        h hVar2 = (h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                        this.f58t = hVar2;
                        b(hVar2);
                    } catch (ClassNotFoundException unused) {
                        AbstractC1506a.A("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e9) {
                        throw new RuntimeException("Error instantiating RTMP extension", e9);
                    }
                    if (this.f58t == null) {
                        this.f58t = hVar;
                    }
                }
                this.f62x = this.f58t;
            } else if ("udp".equals(scheme)) {
                if (this.f59u == null) {
                    D d4 = new D(8000);
                    this.f59u = d4;
                    b(d4);
                }
                this.f62x = this.f59u;
            } else if ("data".equals(scheme)) {
                if (this.f60v == null) {
                    f fVar = new f(false);
                    this.f60v = fVar;
                    b(fVar);
                }
                this.f62x = this.f60v;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f61w == null) {
                    z zVar = new z(context);
                    this.f61w = zVar;
                    b(zVar);
                }
                this.f62x = this.f61w;
            } else {
                this.f62x = hVar;
            }
        }
        return this.f62x.z(kVar);
    }
}
