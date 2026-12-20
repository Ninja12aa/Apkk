package db;

import com.google.android.gms.common.api.Api;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final a f26427c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private int f26428a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f26429b = new int[10];

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public final int a(int i10) {
        return this.f26429b[i10];
    }

    public final int b() {
        if ((this.f26428a & 2) != 0) {
            return this.f26429b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f26428a & 128) != 0) {
            return this.f26429b[7];
        }
        return 65535;
    }

    public final int d() {
        return (this.f26428a & 16) != 0 ? this.f26429b[4] : Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final int e(int i10) {
        return (this.f26428a & 32) != 0 ? this.f26429b[5] : i10;
    }

    public final boolean f(int i10) {
        return ((1 << i10) & this.f26428a) != 0;
    }

    public final void g(m mVar) {
        aa.k.f(mVar, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (mVar.f(i10)) {
                h(i10, mVar.a(i10));
            }
        }
    }

    public final m h(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f26429b;
            if (i10 < iArr.length) {
                this.f26428a = (1 << i10) | this.f26428a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f26428a);
    }
}
