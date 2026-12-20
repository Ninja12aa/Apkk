package p393yc;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.d;
import p174kotlin.jvm.internal.Intrinsics;
import zc.c;
import zc.e;
import zc.f;
import zc.g;
import zc.i;
import zc.j;
import zc.k;
import zc.l;
import zc.m;

/* JADX INFO: compiled from: DaggerAppComponent.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p393yc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f37988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f37989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f37990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f37991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f37992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f37993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f37994g;

    /* JADX INFO: compiled from: DaggerAppComponent.java */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i10) {
            this();
        }
    }

    private b(c cVar) {
        this.f37988a = cVar;
        this.f37989b = dagger.internal.b.b(i.a.f38340a);
        this.f37990c = new g(cVar, new e(cVar, new f(cVar)));
        d dVarA = dagger.internal.b.a(new zc.d(cVar));
        this.f37991d = dVarA;
        this.f37992e = dagger.internal.b.a(new k(this.f37989b, dagger.internal.b.a(new l(this.f37990c, dVarA))));
        d dVarB = dagger.internal.b.b(j.a.f38341a);
        this.f37993f = dVarB;
        this.f37994g = dagger.internal.b.a(new p298sc.b(dagger.internal.b.a(new zc.b(dagger.internal.b.a(new m(this.f37992e, dVarB, this.f37990c)))), this.f37993f));
    }

    public /* synthetic */ b(c cVar, int i10) {
        this(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p393yc.a
    public final p298sc.a a() {
        return (p298sc.a) this.f37994g.get();
    }

    @Override // p393yc.a
    public final p330uc.a b() {
        Context context = this.f37988a.f38332a;
        dagger.internal.c.b(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("constructor_pref_file", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        dagger.internal.c.b(sharedPreferences);
        SharedPreferences preferences = sharedPreferences;
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new p330uc.a(preferences);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p393yc.a
    public final p346vc.a c() {
        return (p346vc.a) this.f37991d.get();
    }
}
