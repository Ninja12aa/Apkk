package l1;

import java.util.Arrays;
import java.util.Objects;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1339B;

/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0968a implements InterfaceC1339B {

    /* renamed from: g, reason: collision with root package name */
    public static final C1372o f14018g;

    /* renamed from: h, reason: collision with root package name */
    public static final C1372o f14019h;

    /* renamed from: a, reason: collision with root package name */
    public final String f14020a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14021b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14022c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14023d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f14024e;

    /* renamed from: f, reason: collision with root package name */
    public int f14025f;

    static {
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("application/id3");
        f14018g = new C1372o(c1371n);
        C1371n c1371n2 = new C1371n();
        c1371n2.m = AbstractC1341D.n("application/x-scte35");
        f14019h = new C1372o(c1371n2);
    }

    public C0968a(String str, String str2, long j9, long j10, byte[] bArr) {
        this.f14020a = str;
        this.f14021b = str2;
        this.f14022c = j9;
        this.f14023d = j10;
        this.f14024e = bArr;
    }

    @Override // v0.InterfaceC1339B
    public final C1372o a() {
        String str = this.f14020a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f14019h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f14018g;
            default:
                return null;
        }
    }

    @Override // v0.InterfaceC1339B
    public final byte[] b() {
        if (a() != null) {
            return this.f14024e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0968a.class == obj.getClass()) {
            C0968a c0968a = (C0968a) obj;
            if (this.f14022c == c0968a.f14022c && this.f14023d == c0968a.f14023d && Objects.equals(this.f14020a, c0968a.f14020a) && Objects.equals(this.f14021b, c0968a.f14021b) && Arrays.equals(this.f14024e, c0968a.f14024e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f14025f == 0) {
            String str = this.f14020a;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f14021b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j9 = this.f14022c;
            int i9 = (hashCode2 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f14023d;
            this.f14025f = Arrays.hashCode(this.f14024e) + ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31);
        }
        return this.f14025f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f14020a + ", id=" + this.f14023d + ", durationMs=" + this.f14022c + ", value=" + this.f14021b;
    }
}
