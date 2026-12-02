package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.k;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends k {

    /* renamed from: a, reason: collision with root package name */
    private final String f6785a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6786b;

    /* renamed from: c, reason: collision with root package name */
    private final c1.d f6787c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6788a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f6789b;

        /* renamed from: c, reason: collision with root package name */
        private c1.d f6790c;

        @Override // com.google.android.datatransport.runtime.k.a
        public k a() {
            String str = "";
            if (this.f6788a == null) {
                str = " backendName";
            }
            if (this.f6790c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new c(this.f6788a, this.f6789b, this.f6790c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a b(String str) {
            if (str != null) {
                this.f6788a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a c(byte[] bArr) {
            this.f6789b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a d(c1.d dVar) {
            if (dVar != null) {
                this.f6790c = dVar;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    @Override // com.google.android.datatransport.runtime.k
    public String b() {
        return this.f6785a;
    }

    @Override // com.google.android.datatransport.runtime.k
    public byte[] c() {
        return this.f6786b;
    }

    @Override // com.google.android.datatransport.runtime.k
    public c1.d d() {
        return this.f6787c;
    }

    public boolean equals(Object obj) {
        byte[] c7;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f6785a.equals(kVar.b())) {
                byte[] bArr = this.f6786b;
                if (kVar instanceof c) {
                    c7 = ((c) kVar).f6786b;
                } else {
                    c7 = kVar.c();
                }
                if (Arrays.equals(bArr, c7) && this.f6787c.equals(kVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6785a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6786b)) * 1000003) ^ this.f6787c.hashCode();
    }

    private c(String str, byte[] bArr, c1.d dVar) {
        this.f6785a = str;
        this.f6786b = bArr;
        this.f6787c = dVar;
    }
}
