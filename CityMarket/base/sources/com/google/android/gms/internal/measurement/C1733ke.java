package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.collect.AbstractC2395t;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ke, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1733ke extends AbstractC1919ve {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1806p2 f18122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.base.m f18123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2395t f18124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Oe f18125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18126f;

    public /* synthetic */ C1733ke(Uri uri, InterfaceC1806p2 interfaceC1806p2, com.google.common.base.m mVar, AbstractC2395t abstractC2395t, Oe oe2, boolean z10, boolean z11, byte[] bArr) {
        this.f18121a = uri;
        this.f18122b = interfaceC1806p2;
        this.f18123c = mVar;
        this.f18124d = abstractC2395t;
        this.f18125e = oe2;
        this.f18126f = z10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final Uri a() {
        return this.f18121a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final InterfaceC1806p2 b() {
        return this.f18122b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final com.google.common.base.m c() {
        return this.f18123c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final AbstractC2395t d() {
        return this.f18124d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final Oe e() {
        return this.f18125e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1919ve) {
            AbstractC1919ve abstractC1919ve = (AbstractC1919ve) obj;
            if (this.f18121a.equals(abstractC1919ve.a()) && this.f18122b.equals(abstractC1919ve.b()) && this.f18123c.equals(abstractC1919ve.c()) && this.f18124d.equals(abstractC1919ve.d()) && this.f18125e.equals(abstractC1919ve.e()) && this.f18126f == abstractC1919ve.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1919ve
    public final boolean f() {
        return this.f18126f;
    }

    public final int hashCode() {
        return ((((((((((((this.f18121a.hashCode() ^ 1000003) * 1000003) ^ this.f18122b.hashCode()) * 1000003) ^ this.f18123c.hashCode()) * 1000003) ^ this.f18124d.hashCode()) * 1000003) ^ this.f18125e.hashCode()) * 1000003) ^ (true != this.f18126f ? 1237 : 1231)) * 1000003) ^ 1237;
    }

    public final String toString() {
        String string = this.f18121a.toString();
        int length = string.length();
        String string2 = this.f18122b.toString();
        int length2 = string2.length();
        String strValueOf = String.valueOf(this.f18123c);
        String strValueOf2 = String.valueOf(this.f18124d);
        String string3 = this.f18125e.toString();
        int length3 = strValueOf.length();
        int length4 = strValueOf2.length();
        int length5 = string3.length();
        boolean z10 = this.f18126f;
        StringBuilder sb2 = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + length5 + 32 + String.valueOf(z10).length() + 22);
        Dc.a.q(sb2, "ProtoDataStoreConfig{uri=", string, ", schema=", string2);
        Dc.a.q(sb2, ", handler=", strValueOf, ", migrations=", strValueOf2);
        sb2.append(", variantConfig=");
        sb2.append(string3);
        sb2.append(", useGeneratedExtensionRegistry=");
        sb2.append(z10);
        sb2.append(", enableTracing=false}");
        return sb2.toString();
    }
}
