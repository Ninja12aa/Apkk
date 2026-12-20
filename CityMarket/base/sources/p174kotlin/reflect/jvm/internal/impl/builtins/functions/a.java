package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import Ad.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.text.StringsKt;
import p378xd.h;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: BuiltInFictitiousFunctionClassFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f31473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f31474b;

    public a(@NotNull n storageManager, @NotNull InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f31473a = storageManager;
        this.f31474b = module;
    }

    @Override // Ad.b
    @NotNull
    public final Collection<InterfaceC3364b> a(@NotNull c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return EmptySet.f31178a;
    }

    @Override // Ad.b
    public final boolean b(@NotNull c packageFqName, @NotNull f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        String strC = name.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        if (!p174kotlin.text.n.q(strC, "Function", false) && !p174kotlin.text.n.q(strC, "KFunction", false) && !p174kotlin.text.n.q(strC, "SuspendFunction", false) && !p174kotlin.text.n.q(strC, "KSuspendFunction", false)) {
            return false;
        }
        f.f31492c.getClass();
        return f.f31493d.a(strC, packageFqName) != null;
    }

    @Override // Ad.b
    @Nullable
    public final InterfaceC3364b c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.f32387c || classId.g()) {
            return null;
        }
        String str = classId.f32386b.f32390a.f32394a;
        if (!StringsKt.B(str, "Function", false)) {
            return null;
        }
        f.f31492c.getClass();
        f fVar = f.f31493d;
        c cVar = classId.f32385a;
        f.b bVarA = fVar.a(str, cVar);
        if (bVarA == null) {
            return null;
        }
        List<C> listI = this.f31474b.N(cVar).I();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof p378xd.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        C c10 = (h) CollectionsKt.firstOrNull(arrayList2);
        if (c10 == null) {
            c10 = (p378xd.c) CollectionsKt.I(arrayList);
        }
        return new b(this.f31473a, c10, bVarA.f31496a, bVarA.f31497b);
    }
}
