package p046ce;

import Qd.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.b;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.A;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3033c;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3034d;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.e;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.k;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.l;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.m;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.n;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.s;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.t;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.w;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.z;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.B;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3385x;
import p394yd.T;
import p394yd.f0;
import p409zd.d;

/* JADX INFO: renamed from: ce.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1507f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f16785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final B f16786b;

    /* JADX INFO: renamed from: ce.f$a */
    /* JADX INFO: compiled from: AnnotationDeserializer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16787a;

        static {
            int[] iArr = new int[ProtoBuf$Annotation.Argument.Value.Type.values().length];
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProtoBuf$Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f16787a = iArr;
        }
    }

    public C1507f(@NotNull InterfaceC3385x module, @NotNull B notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f16785a = module;
        this.f16786b = notFoundClasses;
    }

    @NotNull
    public final d a(@NotNull ProtoBuf$Annotation proto, @NotNull c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        InterfaceC3364b interfaceC3364bC = C3379q.c(this.f16785a, K.a(nameResolver, proto.f31839c), this.f16786b);
        Map mapF = I.f();
        if (proto.f31840d.size() != 0 && !i.f(interfaceC3364bC)) {
            int i10 = Td.i.f8218a;
            if (Td.i.n(interfaceC3364bC, ClassKind.ANNOTATION_CLASS)) {
                Collection<b> collectionM = interfaceC3364bC.m();
                Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
                b bVar = (b) CollectionsKt.a0(collectionM);
                if (bVar != null) {
                    List<f0> listH = bVar.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    List<f0> list = listH;
                    int iC = H.c(q.m(list, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    for (Object obj : list) {
                        linkedHashMap.put(((f0) obj).getName(), obj);
                    }
                    List<ProtoBuf$Annotation.Argument> list2 = proto.f31840d;
                    Intrinsics.checkNotNullExpressionValue(list2, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (ProtoBuf$Annotation.Argument argument : list2) {
                        Intrinsics.c(argument);
                        f0 f0Var = (f0) linkedHashMap.get(K.b(nameResolver, argument.f31847c));
                        Object pair = null;
                        if (f0Var != null) {
                            f fVarB = K.b(nameResolver, argument.f31847c);
                            P type = f0Var.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            ProtoBuf$Annotation.Argument.Value value = argument.f31848d;
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            g<?> gVarC = c(type, value, nameResolver);
                            pair = b(gVarC, type, value) ? gVarC : null;
                            if (pair == null) {
                                l.a aVar = l.f32647b;
                                String message = "Unexpected argument value: actual type " + value.f31855c + " != expected type " + type;
                                aVar.getClass();
                                Intrinsics.checkNotNullParameter(message, "message");
                                pair = new l.b(message);
                            }
                            pair = new Pair(fVarB, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapF = I.n(arrayList);
                }
            }
        }
        return new d(interfaceC3364bC.u(), mapF, T.f38018a);
    }

    public final boolean b(g<?> gVar, P p10, ProtoBuf$Annotation.Argument.Value value) {
        ProtoBuf$Annotation.Argument.Value.Type type = value.f31855c;
        int i10 = type == null ? -1 : a.f16787a[type.ordinal()];
        if (i10 != 10) {
            InterfaceC3385x interfaceC3385x = this.f16785a;
            if (i10 != 13) {
                return Intrinsics.a(gVar.a(interfaceC3385x), p10);
            }
            if (gVar instanceof C3032b) {
                C3032b c3032b = (C3032b) gVar;
                if (((List) c3032b.f32642a).size() == value.f31863k.size()) {
                    P pG = interfaceC3385x.p().g(p10);
                    if (pG == null) {
                        return false;
                    }
                    Iterable iterableE = p.e((Collection) c3032b.f32642a);
                    if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
                        return true;
                    }
                    Iterator<Integer> it = iterableE.iterator();
                    while (((p299sd.a) it).f35960c) {
                        int iB = ((IntIterator) it).b();
                        g<?> gVar2 = (g) ((List) c3032b.f32642a).get(iB);
                        ProtoBuf$Annotation.Argument.Value value2 = value.f31863k.get(iB);
                        Intrinsics.checkNotNullExpressionValue(value2, "getArrayElement(...)");
                        if (!b(gVar2, pG, value2)) {
                        }
                    }
                    return true;
                }
            }
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
        }
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
        if (interfaceC3364b == null) {
            return true;
        }
        f fVar = j.f37423e;
        if (j.b(interfaceC3364b, xd.p.a.f37479R)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final g<?> c(@NotNull P type, @NotNull ProtoBuf$Annotation.Argument.Value value, @NotNull c nameResolver) {
        g<?> eVar;
        Intrinsics.checkNotNullParameter(type, "expectedType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        boolean zS = androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6375N, value.f31865m, "get(...)");
        ProtoBuf$Annotation.Argument.Value.Type type2 = value.f31855c;
        switch (type2 == null ? -1 : a.f16787a[type2.ordinal()]) {
            case 1:
                byte b10 = (byte) value.f31856d;
                return zS ? new z(b10) : new C3034d(b10);
            case 2:
                eVar = new e((char) value.f31856d);
                break;
            case 3:
                short s10 = (short) value.f31856d;
                return zS ? new C(s10) : new v(s10);
            case 4:
                int i10 = (int) value.f31856d;
                return zS ? new A(i10) : new n(i10);
            case 5:
                long j10 = value.f31856d;
                return zS ? new p174kotlin.reflect.jvm.internal.impl.resolve.constants.B(j10) : new t(j10);
            case 6:
                eVar = new m(value.f31857e);
                break;
            case 7:
                eVar = new p174kotlin.reflect.jvm.internal.impl.resolve.constants.j(value.f31858f);
                break;
            case 8:
                eVar = new C3033c(value.f31856d != 0);
                break;
            case 9:
                eVar = new w(nameResolver.getString(value.f31859g));
                break;
            case 10:
                eVar = new s(K.a(nameResolver, value.f31860h), value.f31864l);
                break;
            case 11:
                eVar = new k(K.a(nameResolver, value.f31860h), K.b(nameResolver, value.f31861i));
                break;
            case 12:
                ProtoBuf$Annotation protoBuf$Annotation = value.f31862j;
                Intrinsics.checkNotNullExpressionValue(protoBuf$Annotation, "getAnnotation(...)");
                eVar = new C3031a(a(protoBuf$Annotation, nameResolver));
                break;
            case 13:
                p174kotlin.reflect.jvm.internal.impl.resolve.constants.i iVar = p174kotlin.reflect.jvm.internal.impl.resolve.constants.i.f32644a;
                List<ProtoBuf$Annotation.Argument.Value> list = value.f31863k;
                Intrinsics.checkNotNullExpressionValue(list, "getArrayElementList(...)");
                List<ProtoBuf$Annotation.Argument.Value> list2 = list;
                ArrayList value2 = new ArrayList(q.m(list2, 10));
                for (ProtoBuf$Annotation.Argument.Value value3 : list2) {
                    Y yE = this.f16785a.p().e();
                    Intrinsics.checkNotNullExpressionValue(yE, "getAnyType(...)");
                    Intrinsics.c(value3);
                    value2.add(c(yE, value3, nameResolver));
                }
                iVar.getClass();
                Intrinsics.checkNotNullParameter(value2, "value");
                Intrinsics.checkNotNullParameter(type, "type");
                return new y(value2, type);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f31855c + " (expected " + type + ')').toString());
        }
        return eVar;
    }
}
