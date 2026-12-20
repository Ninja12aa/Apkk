package p174kotlin.reflect.jvm.internal;

import Rd.a;
import Rd.e;
import Rd.h;
import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.A;
import p174kotlin.jvm.internal.AbstractC2982f;
import p174kotlin.jvm.internal.C;
import p174kotlin.jvm.internal.InterfaceC2983h;
import p174kotlin.jvm.internal.InterfaceC2985n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.jvm.internal.o;
import p174kotlin.jvm.internal.u;
import p174kotlin.jvm.internal.y;
import p174kotlin.reflect.c;
import p174kotlin.reflect.f;
import p174kotlin.reflect.g;
import p174kotlin.reflect.i;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.b;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.k;
import p174kotlin.reflect.l;
import p174kotlin.reflect.m;
import p174kotlin.reflect.n;
import p394yd.f0;

/* JADX INFO: compiled from: ReflectionFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class Z0 extends K {
    public static KDeclarationContainerImpl k(AbstractC2982f abstractC2982f) {
        f owner = abstractC2982f.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : C3070k.f32861d;
    }

    @Override // p174kotlin.jvm.internal.K
    public final g a(o oVar) {
        return new C3002h0(k(oVar), oVar.getF31306h(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    @Override // p174kotlin.jvm.internal.K
    public final c b(Class cls) {
        return C3001h.a(cls);
    }

    @Override // p174kotlin.jvm.internal.K
    public final f c(Class jClass) {
        C3003i c3003i = C3001h.f31459a;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return (f) C3001h.f31460b.a(jClass);
    }

    @Override // p174kotlin.jvm.internal.K
    public final i d(u uVar) {
        return new C3073l0(k(uVar), uVar.getF31306h(), uVar.getSignature(), uVar.getBoundReceiver());
    }

    @Override // p174kotlin.jvm.internal.K
    public final k e(y yVar) {
        return new C3100z0(k(yVar), yVar.getF31306h(), yVar.getSignature(), yVar.getBoundReceiver());
    }

    @Override // p174kotlin.jvm.internal.K
    public final l f(A a10) {
        return new C0(k(a10), a10.getF31306h(), a10.getSignature(), a10.getBoundReceiver());
    }

    @Override // p174kotlin.jvm.internal.K
    public final m g(C c10) {
        return new F0(k(c10), c10.getF31306h(), c10.getSignature());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.internal.K
    public final String h(InterfaceC2985n interfaceC2985n) throws j {
        C3002h0 c3002h0B;
        Intrinsics.checkNotNullParameter(interfaceC2985n, "<this>");
        Metadata metadata = (Metadata) interfaceC2985n.getClass().getAnnotation(Metadata.class);
        C3002h0 c3002h0 = null;
        if (metadata != null) {
            String[] data = metadata.d1();
            if (data.length == 0) {
                data = null;
            }
            if (data != null) {
                String[] strings = metadata.d2();
                h hVar = h.f6633a;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
                h.f6633a.getClass();
                Rd.f fVarG = h.g(byteArrayInputStream, strings);
                p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar = h.f6634b;
                d.a aVar = d.f32122v;
                aVar.getClass();
                p174kotlin.reflect.jvm.internal.impl.protobuf.d dVarC = p174kotlin.reflect.jvm.internal.impl.protobuf.d.c(byteArrayInputStream);
                p pVar = (p) aVar.a(dVarC, fVar);
                try {
                    dVarC.a(0);
                    b.b(pVar);
                    Pair pair = new Pair(fVarG, (d) pVar);
                    Rd.f fVar2 = (Rd.f) pair.f31174a;
                    d dVar = (d) pair.f31175b;
                    e eVar = new e(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = interfaceC2985n.getClass();
                    p174kotlin.reflect.jvm.internal.impl.metadata.j jVar = dVar.f32137p;
                    Intrinsics.checkNotNullExpressionValue(jVar, "getTypeTable(...)");
                    c3002h0 = new C3002h0(C3070k.f32861d, (p174kotlin.reflect.jvm.internal.impl.descriptors.g) f1.f(cls, dVar, fVar2, new Qd.g(jVar), eVar, p331ud.d.f36574a));
                } catch (j e10) {
                    e10.f32485a = pVar;
                    throw e10;
                }
            }
        }
        if (c3002h0 == null || (c3002h0B = f1.b(c3002h0)) == null) {
            return super.h(interfaceC2985n);
        }
        c1 c1Var = c1.f31399a;
        p174kotlin.reflect.jvm.internal.impl.descriptors.e invoke = c3002h0B.w();
        c1Var.getClass();
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        StringBuilder sb2 = new StringBuilder();
        c1.a(sb2, invoke);
        List<f0> listH = invoke.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.x(listH, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : b1.f31396a);
        sb2.append(" -> ");
        P returnType = invoke.getReturnType();
        Intrinsics.c(returnType);
        sb2.append(c1.d(returnType));
        return sb2.toString();
    }

    @Override // p174kotlin.jvm.internal.K
    public final String i(Lambda lambda) {
        return h(lambda);
    }

    @Override // p174kotlin.jvm.internal.K
    public final n j(c cVar, List arguments) {
        if (!(cVar instanceof InterfaceC2983h)) {
            return p315td.c.a(cVar, arguments, true, Collections.emptyList());
        }
        Class<?> jClass = ((InterfaceC2983h) cVar).k();
        C3003i c3003i = C3001h.f31459a;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (arguments.isEmpty()) {
            return (n) C3001h.f31461c.a(jClass);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C3001h.f31462d.a(jClass);
        Pair pair = new Pair(arguments, Boolean.TRUE);
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            S0 s0A = p315td.c.a(C3001h.a(jClass), arguments, true, EmptyList.f31207a);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, s0A);
            obj = objPutIfAbsent == null ? s0A : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return (n) obj;
    }
}
