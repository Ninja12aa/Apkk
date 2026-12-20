package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27942d;

    public static abstract class a<T extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27944b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f27945c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27946d = 0;

        public a(int i10) {
            this.f27943a = i10;
        }
    }

    public Q1(a aVar) {
        this.f27939a = aVar.f27944b;
        this.f27940b = aVar.f27945c;
        this.f27941c = aVar.f27943a;
        this.f27942d = aVar.f27946d;
    }

    public byte[] a() {
        byte[] bArr = new byte[32];
        AbstractC0635c.h(this.f27939a, 0, bArr);
        AbstractC0635c.j(bArr, 4, this.f27940b);
        AbstractC0635c.h(this.f27941c, 12, bArr);
        AbstractC0635c.h(this.f27942d, 28, bArr);
        return bArr;
    }
}
