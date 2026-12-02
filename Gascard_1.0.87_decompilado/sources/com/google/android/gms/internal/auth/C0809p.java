package com.google.android.gms.internal.auth;

import O2.AbstractC0301o6;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0809p {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f6654g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static volatile C0800i f6655h;

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicInteger f6656i;

    /* renamed from: a, reason: collision with root package name */
    public final R4.s f6657a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6658b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6659c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f6660d = -1;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f6661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6662f;

    static {
        new AtomicReference();
        f6656i = new AtomicInteger();
    }

    public /* synthetic */ C0809p(R4.s sVar, String str, Object obj, int i6) {
        this.f6662f = i6;
        if (((Uri) sVar.f3990b) != null) {
            this.f6657a = sVar;
            this.f6658b = str;
            this.f6659c = obj;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void c(Context context) {
        Context context2;
        if (f6655h == null && context != null) {
            Object obj = f6654g;
            synchronized (obj) {
                try {
                    if (f6655h == null) {
                        synchronized (obj) {
                            try {
                                C0800i c0800i = f6655h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (c0800i != null) {
                                    if (c0800i.f6622a != context) {
                                    }
                                }
                                C0802j.b();
                                r.a();
                                synchronized (C0805l.class) {
                                    C0805l c0805l = C0805l.f6639c;
                                    if (c0805l != null && (context2 = (Context) c0805l.f6640a) != null && ((C0794f) c0805l.f6641b) != null) {
                                        context2.getContentResolver().unregisterContentObserver((C0794f) C0805l.f6639c.f6641b);
                                    }
                                    C0805l.f6639c = null;
                                }
                                f6655h = new C0800i(context, AbstractC0301o6.a(new X(2, context)));
                                f6656i.incrementAndGet();
                            } catch (Throwable th) {
                                throw th;
                            } finally {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final Object a(String str) {
        switch (this.f6662f) {
            case 0:
                try {
                    return Long.valueOf(Long.parseLong(str));
                } catch (NumberFormatException unused) {
                    Log.e("PhenotypeFlag", "Invalid long value for " + this.f6658b + ": " + str);
                    return null;
                }
            case 1:
                if (AbstractC0796g.f6607b.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (AbstractC0796g.f6608c.matcher(str).matches()) {
                    return Boolean.FALSE;
                }
                Log.e("PhenotypeFlag", "Invalid boolean value for " + this.f6658b + ": " + str);
                return null;
            case 2:
                try {
                    return Double.valueOf(Double.parseDouble(str));
                } catch (NumberFormatException unused2) {
                    Log.e("PhenotypeFlag", "Invalid double value for " + this.f6658b + ": " + str);
                    return null;
                }
            default:
                try {
                    return z0.j(Base64.decode(str, 3));
                } catch (IOException | IllegalArgumentException unused3) {
                    Log.e("PhenotypeFlag", "Invalid byte[] value for " + this.f6658b + ": " + str);
                    return null;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:76:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:76:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b() {
        String str;
        C0802j c0802j;
        Object obj;
        C0805l c0805l;
        String str2;
        C0805l c0805l2;
        Object a6;
        Y.k kVar;
        int i6 = f6656i.get();
        if (this.f6660d < i6) {
            synchronized (this) {
                try {
                    if (this.f6660d < i6) {
                        C0800i c0800i = f6655h;
                        AbstractC0812t abstractC0812t = C0811s.f6667H;
                        Object obj2 = null;
                        if (c0800i != null) {
                            abstractC0812t = (AbstractC0812t) c0800i.f6623b.a();
                            if (abstractC0812t.b()) {
                                C0804k c0804k = (C0804k) abstractC0812t.a();
                                Uri uri = (Uri) this.f6657a.f3990b;
                                String str3 = this.f6658b;
                                c0804k.getClass();
                                if (uri != null) {
                                    kVar = (Y.k) c0804k.f6638a.get(uri.toString());
                                } else {
                                    kVar = null;
                                }
                                if (kVar != null) {
                                    str = (String) kVar.get("".concat(str3));
                                    if (c0800i == null) {
                                        Uri uri2 = (Uri) this.f6657a.f3990b;
                                        if (uri2 != null) {
                                            if (AbstractC0807n.a(c0800i.f6622a, uri2)) {
                                                ContentResolver contentResolver = c0800i.f6622a.getContentResolver();
                                                Uri uri3 = (Uri) this.f6657a.f3990b;
                                                Y.f fVar = C0802j.f6627g;
                                                synchronized (C0802j.class) {
                                                    Y.f fVar2 = C0802j.f6627g;
                                                    c0802j = (C0802j) fVar2.get(uri3);
                                                    if (c0802j == null) {
                                                        try {
                                                            C0802j c0802j2 = new C0802j(contentResolver, uri3);
                                                            try {
                                                                fVar2.put(uri3, c0802j2);
                                                            } catch (SecurityException unused) {
                                                            }
                                                            c0802j = c0802j2;
                                                        } catch (SecurityException unused2) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                c0802j = null;
                                            }
                                            if (c0802j != null && (a6 = c0802j.a(this.f6658b)) != null) {
                                                obj = a((String) a6);
                                            } else {
                                                obj = null;
                                            }
                                            if (obj == null) {
                                                if (!this.f6657a.f3989a) {
                                                    Context context = c0800i.f6622a;
                                                    synchronized (C0805l.class) {
                                                        if (C0805l.f6639c == null) {
                                                            if (d0.c.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                                                                c0805l2 = new C0805l(context);
                                                            } else {
                                                                c0805l2 = new C0805l();
                                                            }
                                                            C0805l.f6639c = c0805l2;
                                                        }
                                                        c0805l = C0805l.f6639c;
                                                    }
                                                    if (this.f6657a.f3989a) {
                                                        str2 = null;
                                                    } else {
                                                        str2 = this.f6658b;
                                                    }
                                                    String b6 = c0805l.b(str2);
                                                    if (b6 != null) {
                                                        obj2 = a(b6);
                                                    }
                                                }
                                                if (obj2 == null) {
                                                    obj = this.f6659c;
                                                } else {
                                                    obj = obj2;
                                                }
                                            }
                                            if (abstractC0812t.b()) {
                                                if (str == null) {
                                                    obj = this.f6659c;
                                                } else {
                                                    obj = a(str);
                                                }
                                            }
                                            this.f6661e = obj;
                                            this.f6660d = i6;
                                        } else {
                                            Y.f fVar3 = r.f6665a;
                                            throw null;
                                        }
                                    } else {
                                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                                    }
                                }
                            }
                        }
                        str = null;
                        if (c0800i == null) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
        return this.f6661e;
    }
}
