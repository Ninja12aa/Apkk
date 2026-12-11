package X2;

import android.content.Context;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import j2.C1465a;
import j2.C1467c;
import j2.EnumC1468d;
import j2.InterfaceC1470f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import k2.C1487a;

/* loaded from: classes.dex */
public final class N4 implements K4 {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f3699a;

    /* renamed from: b, reason: collision with root package name */
    public final J4 f3700b;

    public N4(Context context, J4 j42) {
        this.f3700b = j42;
        C1487a c1487a = C1487a.f10481e;
        m2.q.b(context);
        m2.o c6 = m2.q.a().c(c1487a);
        if (C1487a.f10480d.contains(new C1467c("json"))) {
            new Lazy((Provider) new W2.r(c6, 2));
        }
        this.f3699a = new Lazy((Provider) new W2.r(c6, 3));
    }

    @Override // X2.K4
    public final void a(U.g gVar) {
        J4 j42 = this.f3700b;
        j42.getClass();
        InterfaceC1470f interfaceC1470f = (InterfaceC1470f) this.f3699a.get();
        j42.getClass();
        ((C0275k4) gVar.f3122U).f3953h = false;
        C0275k4 c0275k4 = (C0275k4) gVar.f3122U;
        c0275k4.f3951f = Boolean.FALSE;
        C0287m4 c0287m4 = new C0287m4(c0275k4);
        B.B0 b02 = (B.B0) gVar.f3121T;
        b02.f63T = c0287m4;
        try {
            P4.a();
            P4 p42 = P4.f3709U;
            C0286m3 c0286m3 = new C0286m3(b02);
            B.B0 b03 = new B.B0(14);
            p42.configure(b03);
            HashMap hashMap = new HashMap((HashMap) b03.f63T);
            HashMap hashMap2 = new HashMap((HashMap) b03.f64U);
            C0240f c0240f = (C0240f) b03.f65V;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                new C0246g(byteArrayOutputStream, hashMap, hashMap2, c0240f).f(c0286m3);
            } catch (IOException unused) {
            }
            ((m2.p) interfaceC1470f).a(new C1465a(byteArrayOutputStream.toByteArray(), EnumC1468d.f10267T, null), new com.google.firebase.c(14));
        } catch (UnsupportedEncodingException e6) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e6);
        }
    }
}
