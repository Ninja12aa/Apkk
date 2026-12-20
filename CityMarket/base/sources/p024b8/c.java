package p024b8;

import android.content.Context;
import p008a8.b;
import p008a8.e;

/* JADX INFO: compiled from: LocalOverrideSettings_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<Context> f16300a;

    private c(e<Context> eVar) {
        this.f16300a = eVar;
    }

    public static c a(p008a8.c cVar) {
        return new c(cVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new b(this.f16300a.get());
    }
}
