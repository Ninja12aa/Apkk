package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.d;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final Iterable f6763a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6764b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends d.a {

        /* renamed from: a, reason: collision with root package name */
        private Iterable f6765a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f6766b;

        @Override // com.google.android.datatransport.runtime.backends.d.a
        public d a() {
            String str = "";
            if (this.f6765a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f6765a, this.f6766b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.backends.d.a
        public d.a b(Iterable iterable) {
            if (iterable != null) {
                this.f6765a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        @Override // com.google.android.datatransport.runtime.backends.d.a
        public d.a c(byte[] bArr) {
            this.f6766b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.d
    public Iterable b() {
        return this.f6763a;
    }

    @Override // com.google.android.datatransport.runtime.backends.d
    public byte[] c() {
        return this.f6764b;
    }

    public boolean equals(Object obj) {
        byte[] c7;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f6763a.equals(dVar.b())) {
                byte[] bArr = this.f6764b;
                if (dVar instanceof a) {
                    c7 = ((a) dVar).f6764b;
                } else {
                    c7 = dVar.c();
                }
                if (Arrays.equals(bArr, c7)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6763a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6764b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f6763a + ", extras=" + Arrays.toString(this.f6764b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f6763a = iterable;
        this.f6764b = bArr;
    }
}
