package Bd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: SubpackagesScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class T extends Zd.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f711c;

    public T(@NotNull InterfaceC3385x moduleDescriptor, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f710b = moduleDescriptor;
        this.f711c = fqName;
    }

    @Override // Zd.m, Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull Zd.d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Zd.d.f10381c.getClass();
        if (!kindFilter.a(Zd.d.f10385g)) {
            return EmptyList.f31207a;
        }
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = this.f711c;
        if (cVar.f32390a.c()) {
            if (kindFilter.f10397a.contains(Zd.c.b.f10380a)) {
                return EmptyList.f31207a;
            }
        }
        InterfaceC3385x interfaceC3385x = this.f710b;
        Collection<p174kotlin.reflect.jvm.internal.impl.name.c> collectionR = interfaceC3385x.r(cVar, nameFilter);
        ArrayList arrayList = new ArrayList(collectionR.size());
        Iterator<p174kotlin.reflect.jvm.internal.impl.name.c> it = collectionR.iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.name.f name = it.next().f32390a.f();
            if (nameFilter.invoke(name).booleanValue()) {
                Intrinsics.checkNotNullParameter(name, "name");
                p394yd.J j10 = null;
                if (!name.f32400b) {
                    p394yd.J jN = interfaceC3385x.N(cVar.a(name));
                    if (!jN.isEmpty()) {
                        j10 = jN;
                    }
                }
                p220ne.a.a(arrayList, j10);
            }
        }
        return arrayList;
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return EmptySet.f31178a;
    }

    @NotNull
    public final String toString() {
        return "subpackages of " + this.f711c + " from " + this.f710b;
    }
}
