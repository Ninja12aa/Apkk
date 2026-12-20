package p069e5;

import Z4.b;
import Z4.c;
import Z4.d;
import android.content.Context;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements b<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Context> f26734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<String> f26735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<Integer> f26736c;

    private t(d<Context> dVar, d<String> dVar2, d<Integer> dVar3) {
        this.f26734a = dVar;
        this.f26735b = dVar2;
        this.f26736c = dVar3;
    }

    public static t a(c cVar, f fVar, h hVar) {
        return new t(cVar, fVar, hVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new s(this.f26734a.get(), this.f26735b.get(), this.f26736c.get().intValue());
    }
}
