package p069e5;

import Z4.b;
import Z4.c;
import Z4.d;
import android.content.Context;

/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Context> f26704a;

    private g(d<Context> dVar) {
        this.f26704a = dVar;
    }

    public static g a(c cVar) {
        return new g(cVar);
    }

    @Override // Yc.a
    public final Object get() {
        String packageName = this.f26704a.get().getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
