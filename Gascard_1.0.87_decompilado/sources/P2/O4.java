package P2;

import O2.D8;
import O2.Y7;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O4 implements L4 {

    /* renamed from: a, reason: collision with root package name */
    public final w3.m f3455a;

    /* renamed from: b, reason: collision with root package name */
    public final K4 f3456b;

    public O4(Context context, K4 k42) {
        this.f3456b = k42;
        Z1.a aVar = Z1.a.f5322e;
        b2.q.b(context);
        b2.o c6 = b2.q.a().c(aVar);
        if (Z1.a.f5321d.contains(new Y1.c("json"))) {
            new w3.m(new D8(c6, 2));
        }
        this.f3455a = new w3.m(new D8(c6, 3));
    }

    @Override // P2.L4
    public final void a(io.sentry.internal.debugmeta.b bVar) {
        C0456f c0456f;
        A3.d dVar;
        K4 k42 = this.f3456b;
        k42.getClass();
        b2.p pVar = (b2.p) this.f3455a.get();
        k42.getClass();
        R4 r42 = R4.f3468M;
        C1567k c1567k = (C1567k) bVar.f9933L;
        ((Y7) bVar.f9934M).f2704h = false;
        Y7 y7 = (Y7) bVar.f9934M;
        y7.f2702f = Boolean.FALSE;
        c1567k.f12438L = new C0509n4(y7);
        try {
            R4.b();
            C0502m3 c0502m3 = new C0502m3(c1567k);
            C1567k c1567k2 = new C1567k();
            r42.a(c1567k2);
            HashMap hashMap = new HashMap((HashMap) c1567k2.f12438L);
            HashMap hashMap2 = new HashMap((HashMap) c1567k2.f12439M);
            C0450e c0450e = (C0450e) c1567k2.f12440Q;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                c0456f = new C0456f(byteArrayOutputStream, hashMap, hashMap2, c0450e);
                dVar = (A3.d) hashMap.get(C0502m3.class);
            } catch (IOException unused) {
            }
            if (dVar != null) {
                dVar.a(c0502m3, c0456f);
                pVar.a(new Y1.a(byteArrayOutputStream.toByteArray(), Y1.d.VERY_LOW, null));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(C0502m3.class)));
        } catch (UnsupportedEncodingException e5) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e5);
        }
    }
}
