package Id;

import Je.z;
import Md.InterfaceC0894a;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.sequences.Sequence;
import p252pe.t;
import p252pe.v;

/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p409zd.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f3228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Md.d f3229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.h<InterfaceC0894a, p409zd.c> f3231d;

    public g(@NotNull k c10, @NotNull Md.d annotationOwner, boolean z10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.f3228a = c10;
        this.f3229b = annotationOwner;
        this.f3230c = z10;
        this.f3231d = c10.f3236a.f3202a.i(new f(this));
    }

    public /* synthetic */ g(k kVar, Md.d dVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, dVar, (i10 & 4) != 0 ? false : z10);
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return zd.g.b.b(this, cVar);
    }

    @Override // p409zd.g
    @Nullable
    public final p409zd.c a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        p409zd.c cVarInvoke;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Md.d dVar = this.f3229b;
        InterfaceC0894a interfaceC0894aA = dVar.a(fqName);
        if (interfaceC0894aA != null && (cVarInvoke = this.f3231d.invoke(interfaceC0894aA)) != null) {
            return cVarInvoke;
        }
        Hd.e.f2882a.getClass();
        return Hd.e.a(fqName, dVar, this.f3228a);
    }

    @Override // p409zd.g
    public final boolean isEmpty() {
        return this.f3229b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<p409zd.c> iterator() {
        Md.d dVar = this.f3229b;
        v vVarK = t.k(CollectionsKt.A(dVar.getAnnotations()), this.f3231d);
        Hd.e eVar = Hd.e.f2882a;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = xd.p.a.f37506n;
        eVar.getClass();
        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f fVarA = Hd.e.a(cVar, dVar, this.f3228a);
        Intrinsics.checkNotNullParameter(vVarK, "<this>");
        Sequence[] elements = {vVarK, new p252pe.n(fVarA)};
        Intrinsics.checkNotNullParameter(elements, "elements");
        p252pe.f fVarC = p252pe.p.c(C2978n.l(elements));
        Intrinsics.checkNotNullParameter(fVarC, "<this>");
        return new pe.e.a(t.i(fVarC, new z(5)));
    }
}
