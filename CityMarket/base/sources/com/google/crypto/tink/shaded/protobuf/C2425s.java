package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2425s extends r<GeneratedMessageLite.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21376a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f21376a = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21376a[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21376a[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21376a[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21376a[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21376a[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21376a[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21376a[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21376a[WireFormat$FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21376a[WireFormat$FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21376a[WireFormat$FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21376a[WireFormat$FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21376a[WireFormat$FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21376a[WireFormat$FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21376a[WireFormat$FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21376a[WireFormat$FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21376a[WireFormat$FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21376a[WireFormat$FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).f21199b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final GeneratedMessageLite.e b(C2424q c2424q, Q q10, int i10) {
        c2424q.getClass();
        return c2424q.f21373a.get(new C2424q.a(q10, i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final C2428v<GeneratedMessageLite.d> c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final C2428v<GeneratedMessageLite.d> d(Object obj) {
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        C2428v<GeneratedMessageLite.d> c2428v = cVar.extensions;
        if (c2428v.f21395b) {
            cVar.extensions = c2428v.clone();
        }
        return cVar.extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean e(Q q10) {
        return q10 instanceof GeneratedMessageLite.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void f(Object obj) {
        ((GeneratedMessageLite.c) obj).extensions.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final Object g(Object obj, C2418k c2418k, Object obj2, C2424q c2424q, C2428v c2428v, Object obj3, l0 l0Var) throws A {
        Object objValueOf;
        Object objF;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj2;
        GeneratedMessageLite.d dVar = eVar.f21206d;
        int i10 = dVar.f21199b;
        WireFormat$FieldType wireFormat$FieldType = dVar.f21200c;
        if (dVar.f21201d && dVar.f21202e) {
            switch (a.f21376a[wireFormat$FieldType.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    c2418k.h(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    c2418k.m(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    c2418k.o(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    c2418k.w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    c2418k.n(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    c2418k.l(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    c2418k.k(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    c2418k.e(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    c2418k.v(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    c2418k.q(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    c2418k.r(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    c2418k.s(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    c2418k.t(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    c2418k.i(arrayList);
                    obj3 = f0.z(obj, i10, arrayList, dVar.f21198a, obj3, l0Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: ".concat(String.valueOf(dVar.f21200c)));
            }
            c2428v.o(dVar, arrayList);
        } else {
            if (wireFormat$FieldType != WireFormat$FieldType.ENUM) {
                int i11 = a.f21376a[wireFormat$FieldType.ordinal()];
                Q q10 = eVar.f21205c;
                switch (i11) {
                    case 1:
                        c2418k.y(1);
                        objValueOf = Double.valueOf(c2418k.f21339a.k());
                        break;
                    case 2:
                        c2418k.y(5);
                        objValueOf = Float.valueOf(c2418k.f21339a.o());
                        break;
                    case 3:
                        c2418k.y(0);
                        objValueOf = Long.valueOf(c2418k.f21339a.q());
                        break;
                    case 4:
                        c2418k.y(0);
                        objValueOf = Long.valueOf(c2418k.f21339a.z());
                        break;
                    case 5:
                        c2418k.y(0);
                        objValueOf = Integer.valueOf(c2418k.f21339a.p());
                        break;
                    case 6:
                        c2418k.y(1);
                        objValueOf = Long.valueOf(c2418k.f21339a.n());
                        break;
                    case 7:
                        c2418k.y(5);
                        objValueOf = Integer.valueOf(c2418k.f21339a.m());
                        break;
                    case 8:
                        c2418k.y(0);
                        objValueOf = Boolean.valueOf(c2418k.f21339a.i());
                        break;
                    case 9:
                        c2418k.y(0);
                        objValueOf = Integer.valueOf(c2418k.f21339a.y());
                        break;
                    case 10:
                        c2418k.y(5);
                        objValueOf = Integer.valueOf(c2418k.f21339a.r());
                        break;
                    case 11:
                        c2418k.y(1);
                        objValueOf = Long.valueOf(c2418k.f21339a.s());
                        break;
                    case 12:
                        c2418k.y(0);
                        objValueOf = Integer.valueOf(c2418k.f21339a.t());
                        break;
                    case 13:
                        c2418k.y(0);
                        objValueOf = Long.valueOf(c2418k.f21339a.u());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = c2418k.f();
                        break;
                    case 16:
                        c2418k.y(2);
                        objValueOf = c2418k.f21339a.v();
                        break;
                    case 17:
                        if (!dVar.f21201d) {
                            Object objF2 = c2428v.f(dVar);
                            if (objF2 instanceof GeneratedMessageLite) {
                                e0 e0VarB = b0.f21257c.b(objF2);
                                if (!((GeneratedMessageLite) objF2).x()) {
                                    Object objB = e0VarB.b();
                                    e0VarB.a(objB, objF2);
                                    c2428v.o(dVar, objB);
                                    objF2 = objB;
                                }
                                c2418k.y(3);
                                c2418k.c(objF2, e0VarB, c2424q);
                                return obj3;
                            }
                        }
                        Class<?> cls = q10.getClass();
                        c2418k.y(3);
                        e0 e0VarA = b0.f21257c.a(cls);
                        Object objB2 = e0VarA.b();
                        c2418k.c(objB2, e0VarA, c2424q);
                        e0VarA.c(objB2);
                        objValueOf = objB2;
                        break;
                    case 18:
                        if (!dVar.f21201d) {
                            Object objF3 = c2428v.f(dVar);
                            if (objF3 instanceof GeneratedMessageLite) {
                                e0 e0VarB2 = b0.f21257c.b(objF3);
                                if (!((GeneratedMessageLite) objF3).x()) {
                                    Object objB3 = e0VarB2.b();
                                    e0VarB2.a(objB3, objF3);
                                    c2428v.o(dVar, objB3);
                                    objF3 = objB3;
                                }
                                c2418k.y(2);
                                c2418k.d(objF3, e0VarB2, c2424q);
                                return obj3;
                            }
                        }
                        objValueOf = c2418k.p(q10.getClass(), c2424q);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                c2418k.y(0);
                int iP = c2418k.f21339a.p();
                if (dVar.f21198a.a(iP) == null) {
                    return f0.D(obj, i10, iP, obj3, l0Var);
                }
                objValueOf = Integer.valueOf(iP);
            }
            if (dVar.f21201d) {
                c2428v.a(dVar, objValueOf);
            } else {
                int i12 = a.f21376a[dVar.f21200c.ordinal()];
                if ((i12 == 17 || i12 == 18) && (objF = c2428v.f(dVar)) != null) {
                    objValueOf = ((Q) objF).c().l0((Q) objValueOf).B0();
                }
                c2428v.o(dVar, objValueOf);
            }
        }
        return obj3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void h(C2418k c2418k, Object obj, C2424q c2424q, C2428v c2428v) throws A {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        c2428v.o(eVar.f21206d, c2418k.p(eVar.f21205c.getClass(), c2424q));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void i(AbstractC2416i abstractC2416i, Object obj, C2424q c2424q, C2428v<GeneratedMessageLite.d> c2428v) throws A {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        GeneratedMessageLite.a aVarF = eVar.f21205c.f();
        AbstractC2417j.a aVarG = abstractC2416i.g();
        aVarF.Q(aVarG, c2424q);
        c2428v.o(eVar.f21206d, aVarF.B0());
        aVarG.a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void j(Writer writer, Map.Entry<?, ?> entry) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        boolean z10 = dVar.f21201d;
        WireFormat$FieldType wireFormat$FieldType = dVar.f21200c;
        int i10 = dVar.f21199b;
        if (z10) {
            int i11 = a.f21376a[wireFormat$FieldType.ordinal()];
            boolean z11 = dVar.f21202e;
            switch (i11) {
                case 1:
                    f0.G(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 2:
                    f0.K(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 3:
                    f0.N(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 4:
                    f0.V(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 5:
                    f0.M(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 6:
                    f0.J(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 7:
                    f0.I(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 8:
                    f0.E(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 9:
                    f0.U(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 10:
                    f0.P(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 11:
                    f0.Q(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 12:
                    f0.R(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 13:
                    f0.S(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 14:
                    f0.M(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 15:
                    f0.F(i10, (List) entry.getValue(), writer);
                    break;
                case 16:
                    f0.T(i10, (List) entry.getValue(), writer);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        f0.L(i10, (List) entry.getValue(), writer, b0.f21257c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        f0.O(i10, (List) entry.getValue(), writer, b0.f21257c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (a.f21376a[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((C2420m) writer).d(i10, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((C2420m) writer).h(i10, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((C2420m) writer).k(i10, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((C2420m) writer).s(i10, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((C2420m) writer).j(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((C2420m) writer).g(i10, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((C2420m) writer).f(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((C2420m) writer).b(i10, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((C2420m) writer).r(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((C2420m) writer).n(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((C2420m) writer).o(i10, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((C2420m) writer).p(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((C2420m) writer).q(i10, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((C2420m) writer).j(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((C2420m) writer).c(i10, (AbstractC2416i) entry.getValue());
                break;
            case 16:
                ((C2420m) writer).f21351a.N(i10, (String) entry.getValue());
                break;
            case 17:
                ((C2420m) writer).i(i10, entry.getValue(), b0.f21257c.a(entry.getValue().getClass()));
                break;
            case 18:
                ((C2420m) writer).l(i10, entry.getValue(), b0.f21257c.a(entry.getValue().getClass()));
                break;
        }
    }
}
