package p078ee;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p409zd.c;
import p409zd.g;

/* JADX INFO: renamed from: ee.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C2689a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f27041b = {J.f31221a.f(new B(C2689a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f27042a;

    public C2689a(@NotNull n storageManager, @NotNull Function0<? extends List<? extends c>> compute) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f27042a = storageManager.e(compute);
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return g.b.b(this, cVar);
    }

    @Override // p409zd.g
    @Nullable
    public final c a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return g.b.a(this, cVar);
    }

    @Override // p409zd.g
    public boolean isEmpty() {
        return ((List) m.a(this.f27042a, f27041b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<c> iterator() {
        return ((List) m.a(this.f27042a, f27041b[0])).iterator();
    }
}
