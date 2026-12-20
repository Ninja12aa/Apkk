package p259q5;

import W5.C1246k;
import androidx.annotation.NonNull;
import p227o5.C3127d;
import p275r5.C3247p;
import p5.a.b;

/* JADX INFO: renamed from: q5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3218t<A extends p5.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3127d[] f35172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35174c;

    /* JADX INFO: renamed from: q5.t$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<A extends p5.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC3213q f35175a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C3127d[] f35177c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f35176b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35178d = 0;

        private a() {
        }

        public /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public final C0 a() {
            C3247p.a("execute parameter required", this.f35175a != null);
            return new C0(this, this.f35177c, this.f35176b, this.f35178d);
        }
    }

    @Deprecated
    public AbstractC3218t() {
        this.f35172a = null;
        this.f35173b = false;
        this.f35174c = 0;
    }

    public AbstractC3218t(C3127d[] c3127dArr, boolean z10, int i10) {
        this.f35172a = c3127dArr;
        boolean z11 = false;
        if (c3127dArr != null && z10) {
            z11 = true;
        }
        this.f35173b = z11;
        this.f35174c = i10;
    }

    @NonNull
    public static <A extends p5.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    public abstract void b(@NonNull A a10, @NonNull C1246k<ResultT> c1246k);
}
