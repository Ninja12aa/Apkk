package p078ee;

import Ad.b;
import Qd.a;
import Qd.g;
import Qd.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1514m;
import p046ce.C1516o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.u;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.i;
import p174kotlin.reflect.jvm.internal.impl.metadata.j;
import p174kotlin.reflect.jvm.internal.impl.metadata.l;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.C;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: DeserializedPackageMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class E extends y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C f27015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f27016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final c f27017i;

    public E(@NotNull C packageDescriptor, @NotNull e proto, @NotNull Qd.c nameResolver, @NotNull a metadataVersion, @Nullable u uVar, @NotNull C1514m components, @NotNull String debugName, @NotNull Function0<? extends Collection<f>> classNames) {
        Intrinsics.checkNotNullParameter(packageDescriptor, "packageDescriptor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        j jVar = proto.f32164g;
        Intrinsics.checkNotNullExpressionValue(jVar, "getTypeTable(...)");
        g gVar = new g(jVar);
        h.a aVar = h.f6409b;
        l lVar = proto.f32165h;
        Intrinsics.checkNotNullExpressionValue(lVar, "getVersionRequirementTable(...)");
        aVar.getClass();
        C1516o c1516oA = components.a(packageDescriptor, nameResolver, gVar, h.a.a(lVar), metadataVersion, uVar);
        List<d> list = proto.f32161d;
        Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
        List<p174kotlin.reflect.jvm.internal.impl.metadata.g> list2 = proto.f32162e;
        Intrinsics.checkNotNullExpressionValue(list2, "getPropertyList(...)");
        List<i> list3 = proto.f32163f;
        Intrinsics.checkNotNullExpressionValue(list3, "getTypeAliasList(...)");
        super(c1516oA, list, list2, list3, classNames);
        this.f27015g = packageDescriptor;
        this.f27016h = debugName;
        this.f27017i = packageDescriptor.d();
    }

    @Override // Zd.m, Zd.o
    public final Collection d(Zd.d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Collection collectionI = i(kindFilter, nameFilter, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<b> iterable = this.f27099b.f16823a.f16812k;
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = iterable.iterator();
        while (it.hasNext()) {
            u.q(it.next().a(this.f27017i), arrayList);
        }
        return CollectionsKt.V(arrayList, collectionI);
    }

    @Override // p078ee.y, Zd.m, Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Fd.a.b(this.f27099b.f16823a.f16810i, location, this.f27015g, name);
        return super.f(name, location);
    }

    @Override // p078ee.y
    public final void h(@NotNull ArrayList result, @NotNull Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
    }

    @Override // p078ee.y
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.b l(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new p174kotlin.reflect.jvm.internal.impl.name.b(this.f27017i, name);
    }

    @Override // p078ee.y
    @Nullable
    public final Set<f> n() {
        return EmptySet.f31178a;
    }

    @Override // p078ee.y
    @NotNull
    public final Set<f> o() {
        return EmptySet.f31178a;
    }

    @Override // p078ee.y
    @NotNull
    public final Set<f> p() {
        return EmptySet.f31178a;
    }

    @Override // p078ee.y
    public final boolean q(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!super.q(name)) {
            Iterable<b> iterable = this.f27099b.f16823a.f16812k;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator<b> it = iterable.iterator();
                while (it.hasNext()) {
                    if (it.next().b(this.f27017i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String toString() {
        return this.f27016h;
    }
}
