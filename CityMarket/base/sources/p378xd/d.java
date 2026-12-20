package p378xd;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: CompanionObjectMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f37418a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f37419b;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(q.m(set, 10));
        for (PrimitiveType primitiveType : set) {
            Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
            arrayList.add(p.f37456l.a(primitiveType.getTypeName()));
        }
        ArrayList<c> arrayListW = CollectionsKt.W(p.a.f37503k.g(), CollectionsKt.W(p.a.f37501i.g(), CollectionsKt.W(p.a.f37499g.g(), arrayList)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f32384d;
        for (c cVar : arrayListW) {
            aVar.getClass();
            linkedHashSet.add(b.a.b(cVar));
        }
        f37419b = linkedHashSet;
    }

    private d() {
    }
}
