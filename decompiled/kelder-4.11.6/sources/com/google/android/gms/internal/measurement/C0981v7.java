package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.measurement.v7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0981v7 {

    /* renamed from: a, reason: collision with root package name */
    public String f7615a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7616b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7617c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7618d;

    /* renamed from: e, reason: collision with root package name */
    public Object f7619e;

    /* renamed from: f, reason: collision with root package name */
    public Object f7620f;

    /* renamed from: g, reason: collision with root package name */
    public Serializable f7621g;

    /* renamed from: h, reason: collision with root package name */
    public Object f7622h;

    /* renamed from: i, reason: collision with root package name */
    public Object f7623i;
    public Object j;

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f7620f;
        if (hashMap == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap.put(str, str2);
    }

    public m2.i b() {
        String str = this.f7615a == null ? " transportName" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((m2.l) this.f7617c) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f7618d) == null) {
            str = AbstractC0020i.i(str, " eventMillis");
        }
        if (((Long) this.f7619e) == null) {
            str = AbstractC0020i.i(str, " uptimeMillis");
        }
        if (((HashMap) this.f7620f) == null) {
            str = AbstractC0020i.i(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new m2.i(this.f7615a, (Integer) this.f7616b, (m2.l) this.f7617c, ((Long) this.f7618d).longValue(), ((Long) this.f7619e).longValue(), (HashMap) this.f7620f, (Integer) this.f7621g, (String) this.f7622h, (byte[]) this.f7623i, (byte[]) this.j);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public ListenableFuture c(B6 b6, Executor executor) {
        ListenableFuture listenableFuture;
        synchronized (this.f7623i) {
            ListenableFuture listenableFuture2 = (ListenableFuture) this.f7617c;
            if (listenableFuture2 != null && listenableFuture2.isDone()) {
                try {
                    r3.K.b((ListenableFuture) this.f7617c);
                } catch (ExecutionException unused) {
                    this.f7617c = null;
                }
            }
            if (((ListenableFuture) this.f7617c) == null) {
                this.f7617c = r3.K.e(((n2.g) this.j).u(X7.a(new C0963t7(this, 0)), (r3.X) this.f7619e));
            }
            listenableFuture = (ListenableFuture) this.f7617c;
        }
        return ((n2.g) this.j).u(X7.a(new G3(this, listenableFuture, b6, executor, 2)), r3.C.f11609S);
    }

    public M d(Uri uri) {
        C1008y7 c1008y7 = (C1008y7) this.f7618d;
        String str = this.f7615a;
        Y6 y6 = (Y6) this.f7620f;
        try {
            try {
                C0833g0 c0833g0 = (C0833g0) this.f7622h;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5);
                sb.append("Read ");
                sb.append(str);
                String sb2 = sb.toString();
                c0833g0.getClass();
                P7 d4 = C0833g0.d(sb2);
                try {
                    InputStream d6 = AbstractC0823f0.d(y6.b(uri));
                    try {
                        AbstractC0863j0 a3 = ((C0853i0) ((I0) c1008y7.f7682a.s(7))).a(d6, c1008y7.f7683b);
                        if (d6 != null) {
                            d6.close();
                        }
                        d4.close();
                        return a3;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        d4.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e6) {
                throw AbstractC0868j5.a(y6, uri, e6, str);
            }
        } catch (FileNotFoundException e7) {
            W6 b2 = y6.b(uri);
            if (b2.f7176a.b(b2.f7179d)) {
                throw e7;
            }
            return c1008y7.f7682a;
        }
    }

    public void e(Uri uri, Object obj) {
        String str = this.f7615a;
        Y6 y6 = (Y6) this.f7620f;
        Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".tmp")).build();
        try {
            C0833g0 c0833g0 = (C0833g0) this.f7622h;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
            sb.append("Write ");
            sb.append(str);
            String sb2 = sb.toString();
            c0833g0.getClass();
            P7 d4 = C0833g0.d(sb2);
            try {
                G2 g2 = new G2(6);
                try {
                    W6 b2 = y6.b(build);
                    ArrayList a3 = b2.a(b2.f7176a.c(b2.f7179d));
                    new G2[]{g2}[0].d(a3);
                    OutputStream outputStream = (OutputStream) a3.get(0);
                    try {
                        ((M) obj).b(outputStream);
                        if (((C0850h7) g2.f6845U) == null) {
                            throw new P4.c("Cannot sync underlying stream");
                        }
                        ((OutputStream) g2.f6844T).flush();
                        ((C0850h7) g2.f6845U).f7362S.getFD().sync();
                        outputStream.close();
                        d4.close();
                        W6 b4 = y6.b(build);
                        W6 b6 = y6.b(uri);
                        InterfaceC0910n7 interfaceC0910n7 = b6.f7176a;
                        InterfaceC0910n7 interfaceC0910n72 = b4.f7176a;
                        if (interfaceC0910n72 != interfaceC0910n7) {
                            throw new P4.c("Cannot rename file across backends");
                        }
                        interfaceC0910n72.e(b4.f7179d, b6.f7179d);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e6) {
                    throw AbstractC0868j5.a(y6, uri, e6, str);
                }
            } finally {
            }
        } catch (IOException e7) {
            W6 b7 = y6.b(build);
            if (b7.f7176a.b(b7.f7179d)) {
                try {
                    W6 b8 = y6.b(build);
                    b8.f7176a.d(b8.f7179d);
                } catch (IOException e8) {
                    e7.addSuppressed(e8);
                }
            }
            throw e7;
        }
    }
}
