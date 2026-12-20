package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1456s extends r<GeneratedMessageLite.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14809a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f14809a = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14809a[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14809a[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14809a[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14809a[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14809a[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14809a[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14809a[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14809a[WireFormat$FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14809a[WireFormat$FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14809a[WireFormat$FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14809a[WireFormat$FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14809a[WireFormat$FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14809a[WireFormat$FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14809a[WireFormat$FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14809a[WireFormat$FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14809a[WireFormat$FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14809a[WireFormat$FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).f14640b;
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final GeneratedMessageLite.e b(C1455q c1455q, Q q10, int i10) {
        c1455q.getClass();
        return c1455q.f14805a.get(new C1455q.a(q10, i10));
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final C1459v<GeneratedMessageLite.d> c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final C1459v<GeneratedMessageLite.d> d(Object obj) {
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        C1459v<GeneratedMessageLite.d> c1459v = cVar.extensions;
        if (c1459v.f14828b) {
            cVar.extensions = c1459v.clone();
        }
        return cVar.extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final boolean e(Q q10) {
        return q10 instanceof GeneratedMessageLite.c;
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final void f(Object obj) {
        ((GeneratedMessageLite.c) obj).extensions.l();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.datastore.preferences.protobuf.r
    public final Object g(Object obj, C1449k c1449k, Object obj2, C1455q c1455q, C1459v c1459v, Object obj3, m0 m0Var) throws A {
        Object objValueOf;
        Object objE;
        List arrayList;
        ArrayList arrayList2;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj2;
        GeneratedMessageLite.d dVar = eVar.f14647d;
        int i10 = dVar.f14640b;
        WireFormat$FieldType wireFormat$FieldType = dVar.f14641c;
        if (dVar.f14642d && dVar.f14643e) {
            switch (a.f14809a[wireFormat$FieldType.ordinal()]) {
                case 1:
                    arrayList2 = new ArrayList();
                    c1449k.h(arrayList2);
                    break;
                case 2:
                    arrayList2 = new ArrayList();
                    c1449k.m(arrayList2);
                    break;
                case 3:
                    arrayList2 = new ArrayList();
                    c1449k.o(arrayList2);
                    break;
                case 4:
                    arrayList2 = new ArrayList();
                    c1449k.w(arrayList2);
                    break;
                case 5:
                    arrayList2 = new ArrayList();
                    c1449k.n(arrayList2);
                    break;
                case 6:
                    arrayList2 = new ArrayList();
                    c1449k.l(arrayList2);
                    break;
                case 7:
                    arrayList2 = new ArrayList();
                    c1449k.k(arrayList2);
                    break;
                case 8:
                    arrayList2 = new ArrayList();
                    c1449k.e(arrayList2);
                    break;
                case 9:
                    arrayList2 = new ArrayList();
                    c1449k.v(arrayList2);
                    break;
                case 10:
                    arrayList2 = new ArrayList();
                    c1449k.q(arrayList2);
                    break;
                case 11:
                    arrayList2 = new ArrayList();
                    c1449k.r(arrayList2);
                    break;
                case 12:
                    arrayList2 = new ArrayList();
                    c1449k.s(arrayList2);
                    break;
                case 13:
                    arrayList2 = new ArrayList();
                    c1449k.t(arrayList2);
                    break;
                case 14:
                    arrayList2 = new ArrayList();
                    c1449k.i(arrayList2);
                    C1463z.b<?> bVar = dVar.f14639a;
                    Class<?> cls = g0.f14711a;
                    if (bVar != null) {
                        int size = arrayList2.size();
                        int i11 = 0;
                        for (int i12 = 0; i12 < size; i12++) {
                            Integer num = (Integer) arrayList2.get(i12);
                            int iIntValue = num.intValue();
                            if (bVar.a(iIntValue) != null) {
                                if (i12 != i11) {
                                    arrayList2.set(i11, num);
                                }
                                i11++;
                            } else {
                                obj3 = g0.C(obj, i10, iIntValue, obj3, m0Var);
                            }
                        }
                        if (i11 != size) {
                            arrayList2.subList(i11, size).clear();
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.f14641c);
            }
            c1459v.n(dVar, arrayList2);
        } else {
            if (wireFormat$FieldType != WireFormat$FieldType.ENUM) {
                int i13 = a.f14809a[wireFormat$FieldType.ordinal()];
                Q q10 = eVar.f14646c;
                switch (i13) {
                    case 1:
                        c1449k.y(1);
                        objValueOf = Double.valueOf(c1449k.f14768a.i());
                        break;
                    case 2:
                        c1449k.y(5);
                        objValueOf = Float.valueOf(c1449k.f14768a.m());
                        break;
                    case 3:
                        c1449k.y(0);
                        objValueOf = Long.valueOf(c1449k.f14768a.o());
                        break;
                    case 4:
                        c1449k.y(0);
                        objValueOf = Long.valueOf(c1449k.f14768a.x());
                        break;
                    case 5:
                        c1449k.y(0);
                        objValueOf = Integer.valueOf(c1449k.f14768a.n());
                        break;
                    case 6:
                        c1449k.y(1);
                        objValueOf = Long.valueOf(c1449k.f14768a.l());
                        break;
                    case 7:
                        c1449k.y(5);
                        objValueOf = Integer.valueOf(c1449k.f14768a.k());
                        break;
                    case 8:
                        c1449k.y(0);
                        objValueOf = Boolean.valueOf(c1449k.f14768a.g());
                        break;
                    case 9:
                        c1449k.y(0);
                        objValueOf = Integer.valueOf(c1449k.f14768a.w());
                        break;
                    case 10:
                        c1449k.y(5);
                        objValueOf = Integer.valueOf(c1449k.f14768a.p());
                        break;
                    case 11:
                        c1449k.y(1);
                        objValueOf = Long.valueOf(c1449k.f14768a.q());
                        break;
                    case 12:
                        c1449k.y(0);
                        objValueOf = Integer.valueOf(c1449k.f14768a.r());
                        break;
                    case 13:
                        c1449k.y(0);
                        objValueOf = Long.valueOf(c1449k.f14768a.s());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = c1449k.f();
                        break;
                    case 16:
                        c1449k.y(2);
                        objValueOf = c1449k.f14768a.t();
                        break;
                    case 17:
                        if (!dVar.f14642d) {
                            Object objE2 = c1459v.e(dVar);
                            if (objE2 instanceof GeneratedMessageLite) {
                                c0 c0Var = c0.f14696c;
                                c0Var.getClass();
                                f0 f0VarA = c0Var.a(objE2.getClass());
                                if (!((GeneratedMessageLite) objE2).r()) {
                                    Object objB = f0VarA.b();
                                    f0VarA.a(objB, objE2);
                                    c1459v.n(dVar, objB);
                                    objE2 = objB;
                                }
                                c1449k.y(3);
                                c1449k.c(objE2, f0VarA, c1455q);
                                return obj3;
                            }
                        }
                        Class<?> cls2 = q10.getClass();
                        c1449k.y(3);
                        f0 f0VarA2 = c0.f14696c.a(cls2);
                        Object objB2 = f0VarA2.b();
                        c1449k.c(objB2, f0VarA2, c1455q);
                        f0VarA2.c(objB2);
                        objValueOf = objB2;
                        break;
                    case 18:
                        if (!dVar.f14642d) {
                            Object objE3 = c1459v.e(dVar);
                            if (objE3 instanceof GeneratedMessageLite) {
                                c0 c0Var2 = c0.f14696c;
                                c0Var2.getClass();
                                f0 f0VarA3 = c0Var2.a(objE3.getClass());
                                if (!((GeneratedMessageLite) objE3).r()) {
                                    Object objB3 = f0VarA3.b();
                                    f0VarA3.a(objB3, objE3);
                                    c1459v.n(dVar, objB3);
                                    objE3 = objB3;
                                }
                                c1449k.y(2);
                                c1449k.d(objE3, f0VarA3, c1455q);
                                return obj3;
                            }
                        }
                        objValueOf = c1449k.p(q10.getClass(), c1455q);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                c1449k.y(0);
                int iN = c1449k.f14768a.n();
                if (dVar.f14639a.a(iN) == null) {
                    return g0.C(obj, i10, iN, obj3, m0Var);
                }
                objValueOf = Integer.valueOf(iN);
            }
            if (dVar.f14642d) {
                c1459v.getClass();
                if (!dVar.f14642d) {
                    throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
                }
                C1459v.o(dVar, objValueOf);
                Object objE4 = c1459v.e(dVar);
                if (objE4 == null) {
                    arrayList = new ArrayList();
                    c1459v.f14827a.put(dVar, arrayList);
                } else {
                    arrayList = (List) objE4;
                }
                arrayList.add(objValueOf);
            } else {
                int i14 = a.f14809a[dVar.f14641c.ordinal()];
                if ((i14 == 17 || i14 == 18) && (objE = c1459v.e(dVar)) != null) {
                    GeneratedMessageLite.a aVarC = ((Q) objE).c();
                    Q q11 = (Q) objValueOf;
                    if (!aVarC.f14636a.getClass().isInstance(q11)) {
                        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
                    }
                    objValueOf = aVarC.l((AbstractC1439a) q11).n();
                }
                c1459v.n(dVar, objValueOf);
            }
        }
        return obj3;
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final void h(C1449k c1449k, Object obj, C1455q c1455q, C1459v c1459v) throws A {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        c1459v.n(eVar.f14647d, c1449k.p(eVar.f14646c.getClass(), c1455q));
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final void i(AbstractC1447i abstractC1447i, Object obj, C1455q c1455q, C1459v<GeneratedMessageLite.d> c1459v) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        GeneratedMessageLite.a aVarF = eVar.f14646c.f();
        AbstractC1448j.b bVarG = abstractC1447i.g();
        aVarF.o();
        try {
            c0 c0Var = c0.f14696c;
            MessageType messagetype = aVarF.f14637b;
            c0Var.getClass();
            c0Var.a(messagetype.getClass()).i(aVarF.f14637b, C1449k.a(bVarG), c1455q);
            c1459v.n(eVar.f14647d, aVarF.n());
            bVarG.a(0);
        } catch (RuntimeException e10) {
            if (!(e10.getCause() instanceof IOException)) {
                throw e10;
            }
            throw ((IOException) e10.getCause());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r
    public final void j(Writer writer, Map.Entry<?, ?> entry) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        boolean z10 = dVar.f14642d;
        WireFormat$FieldType wireFormat$FieldType = dVar.f14641c;
        int i10 = dVar.f14640b;
        if (z10) {
            int i11 = a.f14809a[wireFormat$FieldType.ordinal()];
            boolean z11 = dVar.f14643e;
            switch (i11) {
                case 1:
                    g0.F(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 2:
                    g0.J(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 3:
                    g0.M(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 4:
                    g0.U(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 5:
                    g0.L(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 6:
                    g0.I(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 7:
                    g0.H(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 8:
                    g0.D(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 9:
                    g0.T(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 10:
                    g0.O(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 11:
                    g0.P(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 12:
                    g0.Q(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 13:
                    g0.R(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 14:
                    g0.L(i10, (List) entry.getValue(), writer, z11);
                    break;
                case 15:
                    g0.E(i10, (List) entry.getValue(), writer);
                    break;
                case 16:
                    g0.S(i10, (List) entry.getValue(), writer);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        g0.K(i10, (List) entry.getValue(), writer, c0.f14696c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        g0.N(i10, (List) entry.getValue(), writer, c0.f14696c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (a.f14809a[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((C1451m) writer).d(i10, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((C1451m) writer).h(i10, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((C1451m) writer).k(i10, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((C1451m) writer).s(i10, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((C1451m) writer).j(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((C1451m) writer).g(i10, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((C1451m) writer).f(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((C1451m) writer).b(i10, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((C1451m) writer).r(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((C1451m) writer).n(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((C1451m) writer).o(i10, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((C1451m) writer).p(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((C1451m) writer).q(i10, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((C1451m) writer).j(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((C1451m) writer).c(i10, (AbstractC1447i) entry.getValue());
                break;
            case 16:
                ((C1451m) writer).f14785a.Q(i10, (String) entry.getValue());
                break;
            case 17:
                ((C1451m) writer).i(i10, entry.getValue(), c0.f14696c.a(entry.getValue().getClass()));
                break;
            case 18:
                ((C1451m) writer).l(i10, entry.getValue(), c0.f14696c.a(entry.getValue().getClass()));
                break;
        }
    }
}
