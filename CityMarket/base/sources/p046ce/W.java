package p046ce;

import Qd.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.C2689a;
import p078ee.J;
import p141ie.d;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.functions.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.storage.h;
import p174kotlin.reflect.jvm.internal.impl.types.C3040c0;
import p174kotlin.reflect.jvm.internal.impl.types.C3043d0;
import p174kotlin.reflect.jvm.internal.impl.types.C3047f0;
import p174kotlin.reflect.jvm.internal.impl.types.C3064w;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.n0;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.x0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p252pe.p;
import p252pe.t;
import p252pe.v;
import p378xd.i;
import p378xd.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.X;
import p409zd.g;

/* JADX INFO: compiled from: TypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1516o f16767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final W f16768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f16769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f16770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f16771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final h f16772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Object f16773g;

    public W(@NotNull C1516o c10, @Nullable W w10, @NotNull List<ProtoBuf$TypeParameter> typeParameterProtos, @NotNull String debugName, @NotNull String containerPresentableName) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(containerPresentableName, "containerPresentableName");
        this.f16767a = c10;
        this.f16768b = w10;
        this.f16769c = debugName;
        this.f16770d = containerPresentableName;
        this.f16771e = c10.f16823a.f16802a.i(new Q(this));
        this.f16772f = c10.f16823a.f16802a.i(new S(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = I.f();
        } else {
            linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            for (ProtoBuf$TypeParameter protoBuf$TypeParameter : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(protoBuf$TypeParameter.f32056d), new J(this.f16767a, protoBuf$TypeParameter, i10));
                i10++;
            }
        }
        this.f16773g = linkedHashMap;
    }

    public static Y a(Y y10, P p10) {
        j jVarE = d.e(y10);
        g annotations = y10.getAnnotations();
        P pF = i.f(y10);
        List<P> listD = i.d(y10);
        List listE = CollectionsKt.E(i.g(y10));
        ArrayList arrayList = new ArrayList(q.m(listE, 10));
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(((w0) it.next()).getType());
        }
        return i.b(jVarE, annotations, pF, listD, arrayList, p10, true).Q0(y10.N0());
    }

    public static final ArrayList e(W w10, ProtoBuf$Type protoBuf$Type) {
        List<ProtoBuf$Type.Argument> list = protoBuf$Type.f32008d;
        Intrinsics.checkNotNullExpressionValue(list, "getArgumentList(...)");
        List<ProtoBuf$Type.Argument> list2 = list;
        ProtoBuf$Type protoBuf$TypeA = f.a(protoBuf$Type, w10.f16767a.f16826d);
        Iterable iterableE = protoBuf$TypeA != null ? e(w10, protoBuf$TypeA) : null;
        if (iterableE == null) {
            iterableE = EmptyList.f31207a;
        }
        return CollectionsKt.V(iterableE, list2);
    }

    public static o0 f(List list, g gVar, p0 p0Var, InterfaceC3369g interfaceC3369g) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((n0) it.next()).a(gVar));
        }
        ArrayList arrayListN = q.n(arrayList);
        o0.f32825b.getClass();
        return o0.a.a(arrayListN);
    }

    public static final InterfaceC3364b h(W w10, ProtoBuf$Type protoBuf$Type, int i10) {
        b bVarA = K.a(w10.f16767a.f16824b, i10);
        v vVarK = t.k(p.d(protoBuf$Type, new U(w10)), V.f16766a);
        Intrinsics.checkNotNullParameter(vVarK, "<this>");
        ArrayList destination = new ArrayList();
        Intrinsics.checkNotNullParameter(vVarK, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        v.a aVar = new v.a(vVarK);
        while (aVar.f34555a.hasNext()) {
            destination.add(aVar.next());
        }
        int iF = t.f(p.d(bVarA, new B() { // from class: ce.W.a
            @Override // p174kotlin.jvm.internal.B, p174kotlin.reflect.l
            public final Object get(Object obj) {
                return ((b) obj).e();
            }
        }));
        while (destination.size() < iF) {
            destination.add(0);
        }
        return w10.f16767a.f16823a.f16813l.a(bVarA, destination);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final List<p394yd.Y> b() {
        return CollectionsKt.i0(this.f16773g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final p394yd.Y c(int i10) {
        p394yd.Y y10 = (p394yd.Y) this.f16773g.get(Integer.valueOf(i10));
        if (y10 != null) {
            return y10;
        }
        W w10 = this.f16768b;
        if (w10 != null) {
            return w10.c(i10);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02be  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:108:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:115:0x0302  */
    /* JADX WARN: Code duplicated, block: B:122:0x031f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0324  */
    /* JADX WARN: Code duplicated, block: B:126:0x0330  */
    /* JADX WARN: Code duplicated, block: B:133:0x0358  */
    /* JADX WARN: Code duplicated, block: B:134:0x035c  */
    /* JADX WARN: Code duplicated, block: B:136:0x035f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0364  */
    /* JADX WARN: Code duplicated, block: B:140:0x036d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0372  */
    /* JADX WARN: Code duplicated, block: B:143:0x0378  */
    /* JADX WARN: Code duplicated, block: B:144:0x0388  */
    /* JADX WARN: Code duplicated, block: B:145:0x038b  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:155:0x03db  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:165:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x013f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0177  */
    /* JADX WARN: Code duplicated, block: B:51:0x017f  */
    /* JADX WARN: Code duplicated, block: B:53:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x019c  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0205  */
    /* JADX WARN: Code duplicated, block: B:74:0x0208  */
    /* JADX WARN: Code duplicated, block: B:76:0x020d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0214  */
    /* JADX WARN: Code duplicated, block: B:79:0x0217  */
    /* JADX WARN: Code duplicated, block: B:80:0x022b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0292  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a0  */
    /* JADX WARN: Instruction removed from duplicated block: B:150:0x03ad, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01dd, please report this as an issue */
    @NotNull
    public final Y d(@NotNull ProtoBuf$Type proto, boolean z10) {
        p0 typeConstructor;
        InterfaceC3366d interfaceC3366dH;
        Object next;
        C1514m c1514m;
        InterfaceC3369g interfaceC3369g;
        o0 o0VarF;
        ArrayList arrayList;
        Iterator it;
        int i10;
        boolean zHasNext;
        Qd.g typeTable;
        o0 o0Var;
        List listI0;
        ProtoBuf$Type protoBuf$Type;
        Y yE;
        C3064w c3064wA;
        boolean z11;
        int size;
        Y yE2;
        InterfaceC3366d interfaceC3366dQ;
        e eVarE;
        w0 w0Var;
        P type;
        InterfaceC3366d interfaceC3366dQ2;
        c cVarG;
        P type2;
        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar;
        c cVarC;
        int size2;
        int i11;
        ProtoBuf$Type protoBuf$TypeA;
        Y yC;
        Object next2;
        int i12;
        ProtoBuf$Type.Argument argument;
        p394yd.Y y10;
        ProtoBuf$Type.Argument.Projection projection;
        int i13;
        o0 o0Var2;
        Variance variance;
        int i14;
        ProtoBuf$Type protoBuf$TypeA2;
        x0 y0Var;
        Intrinsics.checkNotNullParameter(proto, "proto");
        boolean zR = proto.r();
        C1516o c1516o = this.f16767a;
        if (zR) {
            if (K.a(c1516o.f16824b, proto.f32013i).f32387c) {
                c1516o.f16823a.f16808g.getClass();
            }
        } else if ((proto.f32007c & 128) == 128) {
            if (K.a(c1516o.f16824b, proto.f32016l).f32387c) {
                c1516o.f16823a.f16808g.getClass();
            }
        }
        if (proto.r()) {
            interfaceC3366dH = (InterfaceC3366d) this.f16771e.invoke(Integer.valueOf(proto.f32013i));
            if (interfaceC3366dH == null) {
                interfaceC3366dH = h(this, proto, proto.f32013i);
            }
        } else {
            int i15 = proto.f32007c;
            if ((i15 & 32) == 32) {
                interfaceC3366dH = c(proto.f32014j);
                if (interfaceC3366dH == null) {
                    p093fe.i iVar = p093fe.i.f27419a;
                    ErrorTypeKind errorTypeKind = ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER;
                    String[] strArr = {String.valueOf(proto.f32014j), this.f16770d};
                    iVar.getClass();
                    typeConstructor = p093fe.i.d(errorTypeKind, strArr);
                }
            } else if ((i15 & 64) == 64) {
                String string = c1516o.f16824b.getString(proto.f32015k);
                Iterator<T> it2 = b().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.a(((p394yd.Y) next).getName().c(), string));
                p394yd.Y y11 = (p394yd.Y) next;
                if (y11 == null) {
                    p093fe.i iVar2 = p093fe.i.f27419a;
                    ErrorTypeKind errorTypeKind2 = ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME;
                    String[] strArr2 = {string, c1516o.f16825c.toString()};
                    iVar2.getClass();
                    typeConstructor = p093fe.i.d(errorTypeKind2, strArr2);
                } else {
                    interfaceC3366dH = y11;
                }
            } else if ((i15 & 128) == 128) {
                interfaceC3366dH = (InterfaceC3366d) this.f16772f.invoke(Integer.valueOf(proto.f32016l));
                if (interfaceC3366dH == null) {
                    interfaceC3366dH = h(this, proto, proto.f32016l);
                }
            } else {
                p093fe.i.f27419a.getClass();
                typeConstructor = p093fe.i.d(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            if (p093fe.i.f(typeConstructor.q())) {
                p093fe.i iVar3 = p093fe.i.f27419a;
                ErrorTypeKind kind = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] formatParams = {typeConstructor.toString()};
                iVar3.getClass();
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
                Intrinsics.checkNotNullParameter(formatParams, "formatParams");
                return p093fe.i.e(kind, EmptyList.f31207a, typeConstructor, (String[]) Arrays.copyOf(formatParams, 1));
            }
            C2689a c2689a = new C2689a(c1516o.f16823a.f16802a, new T(this, proto));
            c1514m = c1516o.f16823a;
            List<n0> list = c1514m.f16819r;
            interfaceC3369g = c1516o.f16825c;
            o0VarF = f(list, c2689a, typeConstructor, interfaceC3369g);
            ArrayList arrayListE = e(this, proto);
            arrayList = new ArrayList(q.m(arrayListE, 10));
            it = arrayListE.iterator();
            i10 = 0;
            while (true) {
                zHasNext = it.hasNext();
                typeTable = c1516o.f16826d;
                if (zHasNext) {
                    o0Var = o0VarF;
                    listI0 = CollectionsKt.i0(arrayList);
                    InterfaceC3366d interfaceC3366dQ3 = typeConstructor.q();
                    if (z10 || !(interfaceC3366dQ3 instanceof X)) {
                        if (Qd.b.f6376a.c(proto.f32021q).booleanValue()) {
                            z11 = proto.f32009e;
                            size = typeConstructor.getParameters().size() - listI0.size();
                            if (size == 0) {
                                yE2 = T.e(o0Var, typeConstructor, listI0, z11, null);
                                Intrinsics.checkNotNullParameter(yE2, "<this>");
                                Intrinsics.checkNotNullParameter(yE2, "<this>");
                                interfaceC3366dQ = yE2.M0().q();
                                if (interfaceC3366dQ != null) {
                                    eVarE = i.e(interfaceC3366dQ);
                                } else {
                                    eVarE = null;
                                }
                                if (Intrinsics.a(eVarE, e.a.f31488c) || (w0Var = (w0) CollectionsKt.Q(i.g(yE2))) == null || (type = w0Var.getType()) == null) {
                                    yE2 = null;
                                } else {
                                    interfaceC3366dQ2 = type.M0().q();
                                    if (interfaceC3366dQ2 != null) {
                                        cVarG = Wd.e.g(interfaceC3366dQ2);
                                    } else {
                                        cVarG = null;
                                    }
                                    if (type.K0().size() == 1 && (Intrinsics.a(cVarG, p378xd.p.f37451g) || Intrinsics.a(cVarG, X.f16775a))) {
                                        type2 = ((w0) CollectionsKt.Z(type.K0())).getType();
                                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                        if (interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                            aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g;
                                        } else {
                                            aVar = null;
                                        }
                                        if (aVar != null) {
                                            cVarC = Wd.e.c(aVar);
                                        } else {
                                            cVarC = null;
                                        }
                                        if (Intrinsics.a(cVarC, P.f16760a)) {
                                            yE2 = a(yE2, type2);
                                        } else {
                                            yE2 = a(yE2, type2);
                                        }
                                    }
                                }
                            } else if (size != 1) {
                                yE2 = null;
                            } else {
                                size2 = listI0.size() - 1;
                                if (size2 >= 0) {
                                    p0 p0VarK = typeConstructor.p().w(size2).k();
                                    Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
                                    yE2 = T.e(o0Var, p0VarK, listI0, z11, null);
                                } else {
                                    yE2 = null;
                                }
                            }
                            if (yE2 == null) {
                                p093fe.i.f27419a.getClass();
                                yE = p093fe.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, listI0, typeConstructor, new String[0]);
                            } else {
                                yE = yE2;
                            }
                        } else {
                            protoBuf$Type = null;
                            yE = T.e(o0Var, typeConstructor, listI0, proto.f32009e, null);
                            if (Qd.b.f6377b.c(proto.f32021q).booleanValue()) {
                                c3064wA = C3064w.a.a(C3064w.f32849d, yE, true);
                                if (c3064wA == null) {
                                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + yE + '\'').toString());
                                }
                                yE = c3064wA;
                            }
                        }
                        Intrinsics.checkNotNullParameter(proto, "<this>");
                        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                        i11 = proto.f32007c;
                        if ((i11 & 1024) == 1024) {
                            protoBuf$TypeA = proto.f32019o;
                        } else if ((i11 & 2048) == 2048) {
                            protoBuf$TypeA = typeTable.a(proto.f32020p);
                        } else {
                            protoBuf$TypeA = protoBuf$Type;
                        }
                        return (protoBuf$TypeA != null || (yC = C3040c0.c(yE, d(protoBuf$TypeA, false))) == null) ? yE : yC;
                    }
                    Y yA = T.a((X) interfaceC3366dQ3, listI0);
                    List<n0> list2 = c1514m.f16819r;
                    g.a aVar2 = g.f38359k3;
                    ArrayList arrayListT = CollectionsKt.T(c2689a, yA.getAnnotations());
                    aVar2.getClass();
                    o0 o0VarF2 = f(list2, g.a.a(arrayListT), typeConstructor, interfaceC3369g);
                    Intrinsics.checkNotNullParameter(yA, "<this>");
                    yE = yA.Q0(D0.g(yA) || proto.f32009e).S0(o0VarF2);
                    protoBuf$Type = null;
                    Intrinsics.checkNotNullParameter(proto, "<this>");
                    Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                    i11 = proto.f32007c;
                    if ((i11 & 1024) == 1024) {
                        protoBuf$TypeA = proto.f32019o;
                    } else if ((i11 & 2048) == 2048) {
                        protoBuf$TypeA = typeTable.a(proto.f32020p);
                    } else {
                        protoBuf$TypeA = protoBuf$Type;
                    }
                    if (protoBuf$TypeA != null) {
                        return yE;
                    }
                }
                next2 = it.next();
                i12 = i10 + 1;
                if (i10 >= 0) {
                    p174kotlin.collections.p.l();
                    throw null;
                }
                argument = (ProtoBuf$Type.Argument) next2;
                C1516o c1516o2 = c1516o;
                List<p394yd.Y> parameters = typeConstructor.getParameters();
                Iterator it3 = it;
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                y10 = (p394yd.Y) CollectionsKt.K(i10, parameters);
                projection = argument.f32028c;
                if (projection == ProtoBuf$Type.Argument.Projection.STAR) {
                    if (y10 == null) {
                        y0Var = new C3043d0(c1514m.f16803b.p());
                    } else {
                        y0Var = new C3047f0(y10);
                    }
                    o0Var2 = o0VarF;
                } else {
                    N n10 = N.f16753a;
                    Intrinsics.checkNotNullExpressionValue(projection, "getProjection(...)");
                    n10.getClass();
                    Intrinsics.checkNotNullParameter(projection, "projection");
                    i13 = N.a.f16757d[projection.ordinal()];
                    o0Var2 = o0VarF;
                    if (i13 != 1) {
                        variance = Variance.IN_VARIANCE;
                    } else if (i13 != 2) {
                        variance = Variance.OUT_VARIANCE;
                    } else {
                        if (i13 != 3) {
                            if (i13 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                        }
                        variance = Variance.INVARIANT;
                    }
                    Intrinsics.checkNotNullParameter(argument, "<this>");
                    Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                    i14 = argument.f32027b;
                    if ((i14 & 2) == 2) {
                        protoBuf$TypeA2 = argument.f32029d;
                    } else if ((i14 & 4) == 4) {
                        protoBuf$TypeA2 = typeTable.a(argument.f32030e);
                    } else {
                        protoBuf$TypeA2 = null;
                    }
                    if (protoBuf$TypeA2 == null) {
                        y0Var = new y0(p093fe.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                    } else {
                        y0Var = new y0(variance, g(protoBuf$TypeA2));
                    }
                }
                arrayList.add(y0Var);
                i10 = i12;
                c1516o = c1516o2;
                it = it3;
                o0VarF = o0Var2;
            }
        }
        typeConstructor = interfaceC3366dH.k();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        if (p093fe.i.f(typeConstructor.q())) {
            p093fe.i iVar4 = p093fe.i.f27419a;
            ErrorTypeKind kind2 = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] formatParams2 = {typeConstructor.toString()};
            iVar4.getClass();
            Intrinsics.checkNotNullParameter(kind2, "kind");
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            Intrinsics.checkNotNullParameter(formatParams2, "formatParams");
            return p093fe.i.e(kind2, EmptyList.f31207a, typeConstructor, (String[]) Arrays.copyOf(formatParams2, 1));
        }
        C2689a c2689a2 = new C2689a(c1516o.f16823a.f16802a, new T(this, proto));
        c1514m = c1516o.f16823a;
        List<n0> list3 = c1514m.f16819r;
        interfaceC3369g = c1516o.f16825c;
        o0VarF = f(list3, c2689a2, typeConstructor, interfaceC3369g);
        ArrayList arrayListE2 = e(this, proto);
        arrayList = new ArrayList(q.m(arrayListE2, 10));
        it = arrayListE2.iterator();
        i10 = 0;
        while (true) {
            zHasNext = it.hasNext();
            typeTable = c1516o.f16826d;
            if (zHasNext) {
                o0Var = o0VarF;
                listI0 = CollectionsKt.i0(arrayList);
                InterfaceC3366d interfaceC3366dQ4 = typeConstructor.q();
                if (z10) {
                    if (Qd.b.f6376a.c(proto.f32021q).booleanValue()) {
                        z11 = proto.f32009e;
                        size = typeConstructor.getParameters().size() - listI0.size();
                        if (size == 0) {
                            yE2 = T.e(o0Var, typeConstructor, listI0, z11, null);
                            Intrinsics.checkNotNullParameter(yE2, "<this>");
                            Intrinsics.checkNotNullParameter(yE2, "<this>");
                            interfaceC3366dQ = yE2.M0().q();
                            if (interfaceC3366dQ != null) {
                                eVarE = i.e(interfaceC3366dQ);
                            } else {
                                eVarE = null;
                            }
                            if (Intrinsics.a(eVarE, e.a.f31488c)) {
                                yE2 = null;
                            } else {
                                interfaceC3366dQ2 = type.M0().q();
                                if (interfaceC3366dQ2 != null) {
                                    cVarG = Wd.e.g(interfaceC3366dQ2);
                                } else {
                                    cVarG = null;
                                }
                                if (type.K0().size() == 1) {
                                    type2 = ((w0) CollectionsKt.Z(type.K0())).getType();
                                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                    if (interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                        aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g;
                                    } else {
                                        aVar = null;
                                    }
                                    if (aVar != null) {
                                        cVarC = Wd.e.c(aVar);
                                    } else {
                                        cVarC = null;
                                    }
                                    if (Intrinsics.a(cVarC, P.f16760a)) {
                                        yE2 = a(yE2, type2);
                                    } else {
                                        yE2 = a(yE2, type2);
                                    }
                                }
                            }
                        } else if (size != 1) {
                            yE2 = null;
                        } else {
                            size2 = listI0.size() - 1;
                            if (size2 >= 0) {
                                p0 p0VarK2 = typeConstructor.p().w(size2).k();
                                Intrinsics.checkNotNullExpressionValue(p0VarK2, "getTypeConstructor(...)");
                                yE2 = T.e(o0Var, p0VarK2, listI0, z11, null);
                            } else {
                                yE2 = null;
                            }
                        }
                        if (yE2 == null) {
                            p093fe.i.f27419a.getClass();
                            yE = p093fe.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, listI0, typeConstructor, new String[0]);
                        } else {
                            yE = yE2;
                        }
                        protoBuf$Type = null;
                    } else {
                        protoBuf$Type = null;
                        yE = T.e(o0Var, typeConstructor, listI0, proto.f32009e, null);
                        if (Qd.b.f6377b.c(proto.f32021q).booleanValue()) {
                            c3064wA = C3064w.a.a(C3064w.f32849d, yE, true);
                            if (c3064wA == null) {
                                throw new IllegalStateException(("null DefinitelyNotNullType for '" + yE + '\'').toString());
                            }
                            yE = c3064wA;
                        }
                    }
                } else if (Qd.b.f6376a.c(proto.f32021q).booleanValue()) {
                    z11 = proto.f32009e;
                    size = typeConstructor.getParameters().size() - listI0.size();
                    if (size == 0) {
                        yE2 = T.e(o0Var, typeConstructor, listI0, z11, null);
                        Intrinsics.checkNotNullParameter(yE2, "<this>");
                        Intrinsics.checkNotNullParameter(yE2, "<this>");
                        interfaceC3366dQ = yE2.M0().q();
                        if (interfaceC3366dQ != null) {
                            eVarE = i.e(interfaceC3366dQ);
                        } else {
                            eVarE = null;
                        }
                        if (Intrinsics.a(eVarE, e.a.f31488c)) {
                            yE2 = null;
                        } else {
                            interfaceC3366dQ2 = type.M0().q();
                            if (interfaceC3366dQ2 != null) {
                                cVarG = Wd.e.g(interfaceC3366dQ2);
                            } else {
                                cVarG = null;
                            }
                            if (type.K0().size() == 1) {
                                type2 = ((w0) CollectionsKt.Z(type.K0())).getType();
                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                if (interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                    aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    cVarC = Wd.e.c(aVar);
                                } else {
                                    cVarC = null;
                                }
                                if (Intrinsics.a(cVarC, P.f16760a)) {
                                    yE2 = a(yE2, type2);
                                } else {
                                    yE2 = a(yE2, type2);
                                }
                            }
                        }
                    } else if (size != 1) {
                        yE2 = null;
                    } else {
                        size2 = listI0.size() - 1;
                        if (size2 >= 0) {
                            p0 p0VarK3 = typeConstructor.p().w(size2).k();
                            Intrinsics.checkNotNullExpressionValue(p0VarK3, "getTypeConstructor(...)");
                            yE2 = T.e(o0Var, p0VarK3, listI0, z11, null);
                        } else {
                            yE2 = null;
                        }
                    }
                    if (yE2 == null) {
                        p093fe.i.f27419a.getClass();
                        yE = p093fe.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, listI0, typeConstructor, new String[0]);
                    } else {
                        yE = yE2;
                    }
                    protoBuf$Type = null;
                } else {
                    protoBuf$Type = null;
                    yE = T.e(o0Var, typeConstructor, listI0, proto.f32009e, null);
                    if (Qd.b.f6377b.c(proto.f32021q).booleanValue()) {
                        c3064wA = C3064w.a.a(C3064w.f32849d, yE, true);
                        if (c3064wA == null) {
                            throw new IllegalStateException(("null DefinitelyNotNullType for '" + yE + '\'').toString());
                        }
                        yE = c3064wA;
                    }
                }
                Intrinsics.checkNotNullParameter(proto, "<this>");
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                i11 = proto.f32007c;
                if ((i11 & 1024) == 1024) {
                    protoBuf$TypeA = proto.f32019o;
                } else if ((i11 & 2048) == 2048) {
                    protoBuf$TypeA = typeTable.a(proto.f32020p);
                } else {
                    protoBuf$TypeA = protoBuf$Type;
                }
                if (protoBuf$TypeA != null) {
                    return yE;
                }
            }
            next2 = it.next();
            i12 = i10 + 1;
            if (i10 >= 0) {
                p174kotlin.collections.p.l();
                throw null;
            }
            argument = (ProtoBuf$Type.Argument) next2;
            C1516o c1516o3 = c1516o;
            List<p394yd.Y> parameters2 = typeConstructor.getParameters();
            Iterator it4 = it;
            Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
            y10 = (p394yd.Y) CollectionsKt.K(i10, parameters2);
            projection = argument.f32028c;
            if (projection == ProtoBuf$Type.Argument.Projection.STAR) {
                if (y10 == null) {
                    y0Var = new C3043d0(c1514m.f16803b.p());
                } else {
                    y0Var = new C3047f0(y10);
                }
                o0Var2 = o0VarF;
            } else {
                N n11 = N.f16753a;
                Intrinsics.checkNotNullExpressionValue(projection, "getProjection(...)");
                n11.getClass();
                Intrinsics.checkNotNullParameter(projection, "projection");
                i13 = N.a.f16757d[projection.ordinal()];
                o0Var2 = o0VarF;
                if (i13 != 1) {
                    variance = Variance.IN_VARIANCE;
                } else if (i13 != 2) {
                    variance = Variance.OUT_VARIANCE;
                } else {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                    }
                    variance = Variance.INVARIANT;
                }
                Intrinsics.checkNotNullParameter(argument, "<this>");
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                i14 = argument.f32027b;
                if ((i14 & 2) == 2) {
                    protoBuf$TypeA2 = argument.f32029d;
                } else if ((i14 & 4) == 4) {
                    protoBuf$TypeA2 = typeTable.a(argument.f32030e);
                } else {
                    protoBuf$TypeA2 = null;
                }
                if (protoBuf$TypeA2 == null) {
                    y0Var = new y0(p093fe.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                } else {
                    y0Var = new y0(variance, g(protoBuf$TypeA2));
                }
            }
            arrayList.add(y0Var);
            i10 = i12;
            c1516o = c1516o3;
            it = it4;
            o0VarF = o0Var2;
        }
    }

    @NotNull
    public final P g(@NotNull ProtoBuf$Type proto) {
        ProtoBuf$Type protoBuf$TypeA;
        Intrinsics.checkNotNullParameter(proto, "proto");
        if (!((proto.f32007c & 2) == 2)) {
            return d(proto, true);
        }
        C1516o c1516o = this.f16767a;
        String string = c1516o.f16824b.getString(proto.f32010f);
        Y yD = d(proto, true);
        Intrinsics.checkNotNullParameter(proto, "<this>");
        Qd.g typeTable = c1516o.f16826d;
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i10 = proto.f32007c;
        if ((i10 & 4) == 4) {
            protoBuf$TypeA = proto.f32011g;
        } else {
            protoBuf$TypeA = (i10 & 8) == 8 ? typeTable.a(proto.f32012h) : null;
        }
        Intrinsics.c(protoBuf$TypeA);
        return c1516o.f16823a.f16811j.a(proto, string, yD, d(protoBuf$TypeA, true));
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f16769c);
        W w10 = this.f16768b;
        if (w10 == null) {
            str = "";
        } else {
            str = ". Child of " + w10.f16769c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
