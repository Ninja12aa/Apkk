package p259q5;

import androidx.annotation.NonNull;
import p227o5.C3127d;
import p275r5.C3247p;
import p5.a.b;

/* JADX INFO: renamed from: q5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3211p<A extends p5.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AbstractC3209o<A, L> f35152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AbstractC3222v f35153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Runnable f35154c;

    /* JADX INFO: renamed from: q5.p$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<A extends p5.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC3213q f35155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public InterfaceC3213q f35156b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C3201k f35158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C3127d[] f35159e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f35161g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RunnableC3229y0 f35157c = RunnableC3229y0.f35196a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f35160f = true;

        private a() {
        }

        public /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public final C3211p<A, L> a() {
            C3247p.a("Must set register function", this.f35155a != null);
            C3247p.a("Must set unregister function", this.f35156b != null);
            C3247p.a("Must set holder", this.f35158d != null);
            C3201k.a aVar = this.f35158d.f35130b;
            C3247p.i(aVar, "Key must not be null");
            return new C3211p<>(new C3225w0(this, this.f35158d, this.f35159e, this.f35160f, this.f35161g), new C3227x0(this, aVar), this.f35157c, null);
        }
    }

    public /* synthetic */ C3211p(AbstractC3209o abstractC3209o, AbstractC3222v abstractC3222v, Runnable runnable, byte[] bArr) {
        this.f35152a = abstractC3209o;
        this.f35153b = abstractC3222v;
        this.f35154c = runnable;
    }
}
