package p024b8;

import p008a8.b;
import p008a8.e;

/* JADX INFO: compiled from: SessionsSettings_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements b<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<s> f16345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<s> f16346b;

    private m(e<s> eVar, e<s> eVar2) {
        this.f16345a = eVar;
        this.f16346b = eVar2;
    }

    public static m a(e<s> eVar, e<s> eVar2) {
        return new m(eVar, eVar2);
    }

    @Override // Yc.a
    public final Object get() {
        return new k(this.f16345a.get(), this.f16346b.get());
    }
}
