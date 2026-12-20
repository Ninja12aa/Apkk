package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.i;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.s;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p220ne.a;
import p394yd.InterfaceC3364b;
import p394yd.T;
import p394yd.f0;
import p409zd.c;
import p409zd.d;

/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends j.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<f, g<?>> f31795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f31796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3364b f31797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f31798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<c> f31799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T f31800g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, InterfaceC3364b interfaceC3364b, b bVar, List<c> list, T t10) {
        super();
        this.f31796c = jVar;
        this.f31797d = interfaceC3364b;
        this.f31798e = bVar;
        this.f31799f = list;
        this.f31800g = t10;
        this.f31795b = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final void a() {
        HashMap<f, g<?>> arguments = this.f31795b;
        j jVar = this.f31796c;
        jVar.getClass();
        b annotationClassId = this.f31798e;
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        p362wd.b.f36916a.getClass();
        boolean zQ = false;
        if (Intrinsics.a(annotationClassId, p362wd.b.f36918c)) {
            g<?> gVar = arguments.get(f.j("value"));
            s sVar = gVar instanceof s ? (s) gVar : null;
            if (sVar != null) {
                T t10 = sVar.f32642a;
                s.b.C0410b c0410b = t10 instanceof s.b.C0410b ? (s.b.C0410b) t10 : null;
                if (c0410b != null) {
                    zQ = jVar.q(c0410b.f32653a.f32640a);
                }
            }
        }
        if (zQ || jVar.q(annotationClassId)) {
            return;
        }
        this.f31799f.add(new d(this.f31797d.u(), arguments, this.f31800g));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.j.a
    public final void g(ArrayList elements, f fVar) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (fVar == null) {
            return;
        }
        f0 f0VarB = Hd.b.b(fVar, this.f31797d);
        if (f0VarB != null) {
            HashMap<f, g<?>> map = this.f31795b;
            i iVar = i.f32644a;
            List value = a.b(elements);
            P type = f0VarB.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            iVar.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(type, "type");
            map.put(fVar, new y(value, type));
            return;
        }
        if (this.f31796c.q(this.f31798e) && Intrinsics.a(fVar.c(), "value")) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                if (obj instanceof C3031a) {
                    arrayList.add(obj);
                }
            }
            List<c> list = this.f31799f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                list.add((c) ((C3031a) it.next()).f32642a);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.j.a
    public final void h(f fVar, g<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (fVar != null) {
            this.f31795b.put(fVar, value);
        }
    }
}
