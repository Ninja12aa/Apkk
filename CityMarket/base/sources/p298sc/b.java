package p298sc;

import Yc.a;
import com.squareup.moshi.Moshi;
import dagger.internal.d;

/* JADX INFO: compiled from: DataManager_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<p377xc.a> f35956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<Moshi> f35957b;

    public b(a<p377xc.a> aVar, a<Moshi> aVar2) {
        this.f35956a = aVar;
        this.f35957b = aVar2;
    }

    @Override // Yc.a
    public final Object get() {
        return new a(this.f35956a.get(), this.f35957b.get());
    }
}
