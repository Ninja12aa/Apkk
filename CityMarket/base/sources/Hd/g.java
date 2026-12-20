package Hd;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import p174kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f2888a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f2889b = I.h(new Pair("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), new Pair("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(KotlinTarget.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(KotlinTarget.TYPE)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f2890c = I.h(new Pair("RUNTIME", KotlinRetention.RUNTIME), new Pair("CLASS", KotlinRetention.BINARY), new Pair("SOURCE", KotlinRetention.SOURCE));

    private g() {
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public static C3032b a(@NotNull List arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof Md.m) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strC = ((Md.m) it.next()).d().c();
            f2888a.getClass();
            Iterable iterable = (EnumSet) f2889b.get(strC);
            if (iterable == null) {
                iterable = EmptySet.f31178a;
            }
            u.q(iterable, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(q.m(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = xd.p.a.f37514v;
            aVar.getClass();
            p174kotlin.reflect.jvm.internal.impl.name.b bVarB = kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar);
            p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(kotlinTarget.name());
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            arrayList3.add(new p174kotlin.reflect.jvm.internal.impl.resolve.constants.k(bVarB, fVarJ));
        }
        return new C3032b(arrayList3, f.f2887a);
    }
}
