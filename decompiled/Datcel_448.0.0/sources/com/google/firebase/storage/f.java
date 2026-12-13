package com.google.firebase.storage;

import Y4.InterfaceC0323a;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.D;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Q4.i f11009a;

    /* renamed from: b, reason: collision with root package name */
    public final B5.b f11010b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.b f11011c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11012d;

    /* renamed from: e, reason: collision with root package name */
    public long f11013e = 600000;

    /* renamed from: f, reason: collision with root package name */
    public long f11014f = 600000;

    /* renamed from: g, reason: collision with root package name */
    public long f11015g = 120000;

    /* renamed from: h, reason: collision with root package name */
    public L0.w f11016h;

    public f(String str, Q4.i iVar, B5.b bVar, B5.b bVar2) {
        this.f11012d = str;
        this.f11009a = iVar;
        this.f11010b = bVar;
        this.f11011c = bVar2;
        if (bVar2 == null || bVar2.get() == null) {
            return;
        }
        ((U4.c) ((W4.b) bVar2.get())).a(new Y7.b(7));
    }

    public static f c(Q4.i iVar, Uri uri) {
        f fVar;
        String host = uri != null ? uri.getHost() : null;
        if (uri != null && !TextUtils.isEmpty(uri.getPath())) {
            throw new IllegalArgumentException("The storage Uri cannot contain a path element.");
        }
        g gVar = (g) iVar.d(g.class);
        D.h(gVar, "Firebase Storage component is not present.");
        synchronized (gVar) {
            fVar = (f) gVar.f11017a.get(host);
            if (fVar == null) {
                fVar = new f(host, gVar.f11018b, gVar.f11019c, gVar.f11020d);
                gVar.f11017a.put(host, fVar);
            }
        }
        return fVar;
    }

    public final W4.b a() {
        B5.b bVar = this.f11011c;
        if (bVar != null) {
            return (W4.b) bVar.get();
        }
        return null;
    }

    public final InterfaceC0323a b() {
        B5.b bVar = this.f11010b;
        if (bVar != null) {
            return (InterfaceC0323a) bVar.get();
        }
        return null;
    }

    public final n d(String str) {
        String replace;
        D.a("location must not be null or empty", !TextUtils.isEmpty(str));
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("gs://") || lowerCase.startsWith("https://") || lowerCase.startsWith("http://")) {
            throw new IllegalArgumentException("location should not be a full URL.");
        }
        String str2 = this.f11012d;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalStateException("FirebaseApp was not initialized with a bucket name.");
        }
        Uri build = new Uri.Builder().scheme("gs").authority(str2).path("/").build();
        D.h(build, "uri must not be null");
        D.a("The supplied bucketname does not match the storage bucket of the current instance.", TextUtils.isEmpty(str2) || build.getAuthority().equalsIgnoreCase(str2));
        D.a("childName cannot be null or empty", !TextUtils.isEmpty(str));
        String H8 = AbstractC1032b.H(str);
        Uri.Builder buildUpon = build.buildUpon();
        if (TextUtils.isEmpty(H8)) {
            replace = StringUtils.EMPTY;
        } else {
            String encode = Uri.encode(H8);
            D.g(encode);
            replace = encode.replace("%2F", "/");
        }
        return new n(buildUpon.appendEncodedPath(replace).build(), this);
    }
}
