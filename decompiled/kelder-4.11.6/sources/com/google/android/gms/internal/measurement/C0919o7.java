package com.google.android.gms.internal.measurement;

import android.net.Uri;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.measurement.o7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0919o7 {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f7479a;

    /* renamed from: b, reason: collision with root package name */
    public final C0799c6 f7480b;

    /* renamed from: c, reason: collision with root package name */
    public final m3.g f7481c;

    /* renamed from: d, reason: collision with root package name */
    public final n3.w f7482d;

    public C0919o7(Uri uri, C0799c6 c0799c6, m3.g gVar, n3.w wVar) {
        this.f7479a = uri;
        this.f7480b = c0799c6;
        this.f7481c = gVar;
        this.f7482d = wVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0919o7)) {
            return false;
        }
        C0919o7 c0919o7 = (C0919o7) obj;
        if (!this.f7479a.equals(c0919o7.f7479a) || !this.f7480b.equals(c0919o7.f7480b) || !this.f7481c.equals(c0919o7.f7481c) || !this.f7482d.equals(c0919o7.f7482d)) {
            return false;
        }
        Object obj2 = C0833g0.f7332U;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((((((((((((this.f7479a.hashCode() ^ 1000003) * 1000003) ^ this.f7480b.hashCode()) * 1000003) ^ this.f7481c.hashCode()) * 1000003) ^ this.f7482d.hashCode()) * 1000003) ^ C0833g0.f7332U.hashCode()) * 1000003) ^ 1231) * 1000003) ^ 1237;
    }

    public final String toString() {
        String obj = this.f7479a.toString();
        int length = obj.length();
        String abstractC0863j0 = this.f7480b.toString();
        int length2 = abstractC0863j0.length();
        String valueOf = String.valueOf(this.f7481c);
        String valueOf2 = String.valueOf(this.f7482d);
        String obj2 = C0833g0.f7332U.toString();
        int length3 = valueOf.length();
        int length4 = valueOf2.length();
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + obj2.length() + 32 + String.valueOf(true).length() + 22);
        sb.append("ProtoDataStoreConfig{uri=");
        sb.append(obj);
        sb.append(", schema=");
        sb.append(abstractC0863j0);
        sb.append(", handler=");
        sb.append(valueOf);
        sb.append(", migrations=");
        sb.append(valueOf2);
        return AbstractC1781v.f(sb, ", variantConfig=", obj2, ", useGeneratedExtensionRegistry=true, enableTracing=false}");
    }
}
