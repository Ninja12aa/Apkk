package com.google.android.datatransport.runtime;

import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final c1.b f6804a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6805b;

    public e(c1.b bVar, byte[] bArr) {
        if (bVar != null) {
            if (bArr != null) {
                this.f6804a = bVar;
                this.f6805b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public byte[] a() {
        return this.f6805b;
    }

    public c1.b b() {
        return this.f6804a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f6804a.equals(eVar.f6804a)) {
            return false;
        }
        return Arrays.equals(this.f6805b, eVar.f6805b);
    }

    public int hashCode() {
        return ((this.f6804a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6805b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f6804a + ", bytes=[...]}";
    }
}
