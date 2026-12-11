package n2;

import android.content.Context;
import g3.C1419z;
import g3.D;
import h.C1422a;
import o2.InterfaceC1662b;
import t2.j;

/* loaded from: classes.dex */
public final class e implements InterfaceC1662b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11318S;

    /* renamed from: T, reason: collision with root package name */
    public final C1422a f11319T;

    public /* synthetic */ e(C1422a c1422a, int i5) {
        this.f11318S = i5;
        this.f11319T = c1422a;
    }

    @Override // E4.a
    public final Object get() {
        switch (this.f11318S) {
            case 0:
                return new d((Context) this.f11319T.f9862S, new C1419z(14), new D(13));
            case 1:
                String packageName = ((Context) this.f11319T.f9862S).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new j(Integer.valueOf(j.f11834V).intValue(), (Context) this.f11319T.f9862S, "com.google.android.datatransport.events");
        }
    }
}
