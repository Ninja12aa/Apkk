package Nd;

import Jd.C0852d;
import Jd.C0858j;
import Jd.C0862n;
import Md.InterfaceC0894a;
import com.google.android.gms.internal.mlkit_common.z8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3007c;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3016l;
import p174kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.C3375m;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0931g f5214a;

    public k0(@NotNull C0931g typeEnhancement) {
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.f5214a = typeEnhancement;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:134:0x0201  */
    /* JADX WARN: Code duplicated, block: B:141:0x0218  */
    /* JADX WARN: Code duplicated, block: B:144:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x021e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0220  */
    /* JADX WARN: Code duplicated, block: B:150:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x022e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0239  */
    /* JADX WARN: Code duplicated, block: B:161:0x0244  */
    /* JADX WARN: Code duplicated, block: B:162:0x0247  */
    /* JADX WARN: Code duplicated, block: B:164:0x024a  */
    /* JADX WARN: Code duplicated, block: B:166:0x024f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0253  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:312:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:84:0x0179  */
    /* JADX WARN: Code duplicated, block: B:87:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlin.reflect.jvm.internal.impl.load.java.c] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v69 */
    public final p174kotlin.reflect.jvm.internal.impl.types.P a(m0 m0Var, p174kotlin.reflect.jvm.internal.impl.types.P p10, List<? extends p174kotlin.reflect.jvm.internal.impl.types.P> list, n0 n0Var, boolean z10) {
        int size;
        boolean z11;
        p125he.e eVar;
        Iterable iterableD;
        Iterable annotations;
        int i10;
        p394yd.Y yS;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
        ArrayList arrayList;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2;
        boolean z12;
        Iterable annotations2;
        Id.k kVar;
        Iterator it;
        MutabilityQualifier mutabilityQualifier;
        ?? r10;
        C0932h[] c0932hArr;
        C3007c c3007cM;
        C0925a forceWarning;
        Iterator it2;
        C0934j c0934j;
        p409zd.a aVar;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3;
        p174kotlin.reflect.jvm.internal.impl.load.java.B b10;
        p174kotlin.reflect.jvm.internal.impl.load.java.t tVar;
        C0934j c0934jE;
        C0934j c0934jA;
        NullabilityQualifier nullabilityQualifier;
        boolean z13;
        C0934j c0934jE2;
        C0932h c0932h;
        NullabilityQualifier nullabilityQualifier2;
        boolean z14;
        boolean z15;
        NullabilityQualifier nullabilityQualifier3;
        NullabilityQualifier nullabilityQualifier4;
        NullabilityQualifier nullabilityQualifier5;
        NullabilityQualifier nullabilityQualifier6;
        boolean z16;
        C0934j c0934jC;
        C3007c c3007c;
        Iterator it3;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarE;
        MutabilityQualifier mutabilityQualifier2;
        p0 p0VarR;
        boolean z17;
        NullabilityQualifier nullabilityQualifier7;
        boolean z18;
        C0932h c0932h2;
        p125he.e eVar2;
        NullabilityQualifier nullabilityQualifierH;
        boolean z19;
        TypeVariance typeVarianceU;
        List<? extends p174kotlin.reflect.jvm.internal.impl.types.P> overrides = list;
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        ArrayList arrayListL = m0Var.l(p10);
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(overrides, 10));
        Iterator it4 = overrides.iterator();
        while (it4.hasNext()) {
            arrayList2.add(m0Var.l((p125he.e) it4.next()));
        }
        Id.k kVar2 = m0Var.f5227c;
        boolean z20 = m0Var.f5226b;
        if (!z20 || ((overrides instanceof Collection) && overrides.isEmpty())) {
            size = arrayListL.size();
            break;
        }
        Iterator it5 = overrides.iterator();
        while (true) {
            if (!it5.hasNext()) {
                size = arrayListL.size();
                break;
            }
            p125he.e other = (p125he.e) it5.next();
            Intrinsics.checkNotNullParameter(p10, "<this>");
            Intrinsics.checkNotNullParameter(other, "other");
            if (!kVar2.f3236a.f3222u.b(p10, (p174kotlin.reflect.jvm.internal.impl.types.P) other)) {
                size = 1;
                break;
            }
        }
        C0932h[] c0932hArr2 = new C0932h[size];
        int i11 = 0;
        while (i11 < size) {
            AbstractC0928d.a aVar2 = (AbstractC0928d.a) arrayListL.get(i11);
            p125he.e eVar3 = aVar2.f5180a;
            p409zd.a aVar3 = m0Var.f5225a;
            p125he.k kVar3 = aVar2.f5182c;
            if (eVar3 == null) {
                p174kotlin.reflect.jvm.internal.impl.types.checker.t tVar2 = p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a;
                if (kVar3 != null) {
                    tVar2.getClass();
                    typeVarianceU = kotlin.reflect.jvm.internal.impl.types.checker.b.a.u(kVar3);
                } else {
                    typeVarianceU = null;
                }
                if (typeVarianceU == TypeVariance.IN) {
                    C0932h.f5201e.getClass();
                    c0932h = C0932h.f5202f;
                    i10 = size;
                    arrayList = arrayListL;
                    kVar = kVar2;
                    c0932hArr = c0932hArr2;
                    aVar = aVar3;
                } else {
                    if (kVar3 == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    eVar = aVar2.f5180a;
                    if (eVar != null || (iterableD = m0Var.d(eVar)) == null) {
                        iterableD = EmptyList.f31207a;
                    }
                    annotations = iterableD;
                    i10 = size;
                    p174kotlin.reflect.jvm.internal.impl.types.checker.t tVar3 = p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a;
                    if (eVar != null || (p0VarR = tVar3.r(eVar)) == null) {
                        yS = null;
                    } else {
                        yS = kotlin.reflect.jvm.internal.impl.types.checker.b.a.s(p0VarR);
                    }
                    annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                    arrayList = arrayListL;
                    annotationQualifierApplicabilityType2 = m0Var.f5228d;
                    if (annotationQualifierApplicabilityType2 == annotationQualifierApplicabilityType) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                        if (!z12) {
                            kVar2.f3236a.f3221t.getClass();
                        }
                        if (aVar3 != null || (annotations2 = aVar3.getAnnotations()) == null) {
                            annotations2 = EmptyList.f31207a;
                        }
                        annotations = CollectionsKt.T(annotations2, annotations);
                    }
                    C3007c c3007cM2 = m0Var.c();
                    c3007cM2.getClass();
                    kVar = kVar2;
                    Intrinsics.checkNotNullParameter(annotations, "annotations");
                    it = annotations.iterator();
                    mutabilityQualifier = null;
                    r10 = c3007cM2;
                    while (true) {
                        if (it.hasNext()) {
                            c0932hArr = c0932hArr2;
                            break;
                        }
                        c0932hArr = c0932hArr2;
                        cVarE = r10.e(it.next());
                        ?? r22 = r10;
                        if (CollectionsKt.B(p174kotlin.reflect.jvm.internal.impl.load.java.G.f31622n, cVarE)) {
                            mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                        } else {
                            if (CollectionsKt.B(p174kotlin.reflect.jvm.internal.impl.load.java.G.f31623o, cVarE)) {
                                mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                            } else {
                                continue;
                            }
                            c0932hArr2 = c0932hArr;
                            r10 = r22;
                        }
                        if (mutabilityQualifier == null && mutabilityQualifier != mutabilityQualifier2) {
                            mutabilityQualifier = null;
                            break;
                        }
                        mutabilityQualifier = mutabilityQualifier2;
                        c0932hArr2 = c0932hArr;
                        r10 = r22;
                    }
                    c3007cM = m0Var.c();
                    forceWarning = new C0925a(m0Var, aVar2);
                    c3007cM.getClass();
                    Intrinsics.checkNotNullParameter(annotations, "annotations");
                    Intrinsics.checkNotNullParameter(forceWarning, "forceWarning");
                    it2 = annotations.iterator();
                    c0934j = null;
                    while (true) {
                        if (it2.hasNext()) {
                            aVar = aVar3;
                            break;
                        }
                        aVar = aVar3;
                        c0934jC = c3007cM.c(it2.next(), forceWarning);
                        if (c0934j == null) {
                            c3007c = c3007cM;
                            it3 = it2;
                        } else {
                            if (c0934jC != null || c0934jC.equals(c0934j)) {
                                c3007c = c3007cM;
                                it3 = it2;
                            } else {
                                c3007c = c3007cM;
                                boolean z21 = c0934j.f5211b;
                                it3 = it2;
                                boolean z22 = c0934jC.f5211b;
                                if (!z22 || z21) {
                                    if (z22 || !z21) {
                                        c0934j = null;
                                        break;
                                    }
                                }
                            }
                            aVar3 = aVar;
                            c3007cM = c3007c;
                            it2 = it3;
                        }
                        c0934j = c0934jC;
                        aVar3 = aVar;
                        c3007cM = c3007c;
                        it2 = it3;
                    }
                    if (c0934j != null) {
                        nullabilityQualifier5 = NullabilityQualifier.NOT_NULL;
                        nullabilityQualifier6 = c0934j.f5210a;
                        if (nullabilityQualifier6 == nullabilityQualifier5 || yS == null) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        c0932h = new C0932h(nullabilityQualifier6, mutabilityQualifier, z16, c0934j.f5211b);
                    } else {
                        if (!z11 || z12) {
                            annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                        } else {
                            annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.TYPE_USE;
                        }
                        b10 = aVar2.f5181b;
                        if (b10 != null) {
                            tVar = b10.f31583a.get(annotationQualifierApplicabilityType3);
                        } else {
                            tVar = null;
                        }
                        if (yS != null) {
                            c0934jE = m0Var.e(yS);
                        } else {
                            c0934jE = null;
                        }
                        if (c0934jE != null) {
                            c0934jA = C0934j.a(c0934jE, NullabilityQualifier.NOT_NULL, false, 2);
                        } else if (tVar != null) {
                            c0934jA = tVar.f31689a;
                        } else {
                            c0934jA = null;
                        }
                        if (c0934jE != null) {
                            nullabilityQualifier = c0934jE.f5210a;
                        } else {
                            nullabilityQualifier = null;
                        }
                        if (nullabilityQualifier == NullabilityQualifier.NOT_NULL && (yS == null || tVar == null || !tVar.f31691c)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (kVar3 != null || (c0934jE2 = m0Var.e(kVar3)) == null) {
                            c0934jE2 = null;
                        } else if (c0934jE2.f5210a == NullabilityQualifier.NULLABLE) {
                            c0934jE2 = C0934j.a(c0934jE2, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2);
                        }
                        if (c0934jE2 != null) {
                            if (c0934jA == null) {
                                c0934jA = c0934jE2;
                            } else {
                                boolean z23 = c0934jA.f5211b;
                                z15 = c0934jE2.f5211b;
                                if (z15 || z23) {
                                    if (z15 && z23) {
                                        c0934jA = c0934jE2;
                                    } else {
                                        nullabilityQualifier3 = c0934jE2.f5210a;
                                        nullabilityQualifier4 = c0934jA.f5210a;
                                        if (nullabilityQualifier3.compareTo(nullabilityQualifier4) >= 0 && nullabilityQualifier3.compareTo(nullabilityQualifier4) > 0) {
                                            c0934jA = c0934jE2;
                                        }
                                    }
                                }
                            }
                        }
                        if (c0934jA != null) {
                            nullabilityQualifier2 = c0934jA.f5210a;
                        } else {
                            nullabilityQualifier2 = null;
                        }
                        if (c0934jA != null) {
                            z14 = true;
                            boolean z24 = c0934jA.f5211b;
                            c0932h = new C0932h(nullabilityQualifier2, mutabilityQualifier, z13, z24);
                        } else {
                            z14 = true;
                        }
                        c0932h = new C0932h(nullabilityQualifier2, mutabilityQualifier, z13, z24);
                    }
                }
                z14 = true;
            } else {
                if (kVar3 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                eVar = aVar2.f5180a;
                if (eVar != null) {
                    iterableD = EmptyList.f31207a;
                } else {
                    iterableD = EmptyList.f31207a;
                }
                annotations = iterableD;
                i10 = size;
                p174kotlin.reflect.jvm.internal.impl.types.checker.t tVar4 = p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a;
                if (eVar != null) {
                    yS = null;
                } else {
                    yS = null;
                }
                annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                arrayList = arrayListL;
                annotationQualifierApplicabilityType2 = m0Var.f5228d;
                if (annotationQualifierApplicabilityType2 == annotationQualifierApplicabilityType) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z11) {
                    if (!z12) {
                        kVar2.f3236a.f3221t.getClass();
                    }
                    if (aVar3 != null) {
                        annotations2 = EmptyList.f31207a;
                    } else {
                        annotations2 = EmptyList.f31207a;
                    }
                    annotations = CollectionsKt.T(annotations2, annotations);
                }
                C3007c c3007cM3 = m0Var.c();
                c3007cM3.getClass();
                kVar = kVar2;
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                it = annotations.iterator();
                mutabilityQualifier = null;
                r10 = c3007cM3;
                while (true) {
                    if (it.hasNext()) {
                        c0932hArr = c0932hArr2;
                        break;
                    }
                    c0932hArr = c0932hArr2;
                    cVarE = r10.e(it.next());
                    ?? r23 = r10;
                    if (CollectionsKt.B(p174kotlin.reflect.jvm.internal.impl.load.java.G.f31622n, cVarE)) {
                        mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                    } else {
                        if (CollectionsKt.B(p174kotlin.reflect.jvm.internal.impl.load.java.G.f31623o, cVarE)) {
                            mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                        } else {
                            continue;
                        }
                        c0932hArr2 = c0932hArr;
                        r10 = r23;
                    }
                    if (mutabilityQualifier == null) {
                    }
                    mutabilityQualifier = mutabilityQualifier2;
                    c0932hArr2 = c0932hArr;
                    r10 = r23;
                }
                c3007cM = m0Var.c();
                forceWarning = new C0925a(m0Var, aVar2);
                c3007cM.getClass();
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                Intrinsics.checkNotNullParameter(forceWarning, "forceWarning");
                it2 = annotations.iterator();
                c0934j = null;
                while (true) {
                    if (it2.hasNext()) {
                        aVar = aVar3;
                        break;
                    }
                    aVar = aVar3;
                    c0934jC = c3007cM.c(it2.next(), forceWarning);
                    if (c0934j == null) {
                        c3007c = c3007cM;
                        it3 = it2;
                    } else {
                        if (c0934jC != null) {
                            c3007c = c3007cM;
                            it3 = it2;
                        } else {
                            c3007c = c3007cM;
                            it3 = it2;
                        }
                        aVar3 = aVar;
                        c3007cM = c3007c;
                        it2 = it3;
                    }
                    c0934j = c0934jC;
                    aVar3 = aVar;
                    c3007cM = c3007c;
                    it2 = it3;
                }
                if (c0934j != null) {
                    nullabilityQualifier5 = NullabilityQualifier.NOT_NULL;
                    nullabilityQualifier6 = c0934j.f5210a;
                    if (nullabilityQualifier6 == nullabilityQualifier5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    c0932h = new C0932h(nullabilityQualifier6, mutabilityQualifier, z16, c0934j.f5211b);
                    z14 = true;
                } else {
                    if (z11) {
                        annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                    } else {
                        annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                    }
                    b10 = aVar2.f5181b;
                    if (b10 != null) {
                        tVar = b10.f31583a.get(annotationQualifierApplicabilityType3);
                    } else {
                        tVar = null;
                    }
                    if (yS != null) {
                        c0934jE = m0Var.e(yS);
                    } else {
                        c0934jE = null;
                    }
                    if (c0934jE != null) {
                        c0934jA = C0934j.a(c0934jE, NullabilityQualifier.NOT_NULL, false, 2);
                    } else if (tVar != null) {
                        c0934jA = tVar.f31689a;
                    } else {
                        c0934jA = null;
                    }
                    if (c0934jE != null) {
                        nullabilityQualifier = c0934jE.f5210a;
                    } else {
                        nullabilityQualifier = null;
                    }
                    if (nullabilityQualifier == NullabilityQualifier.NOT_NULL) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    if (kVar3 != null) {
                        c0934jE2 = null;
                    } else {
                        c0934jE2 = null;
                    }
                    if (c0934jE2 != null) {
                        if (c0934jA == null) {
                            c0934jA = c0934jE2;
                        } else {
                            boolean z25 = c0934jA.f5211b;
                            z15 = c0934jE2.f5211b;
                            if (z15) {
                                if (z15) {
                                    nullabilityQualifier3 = c0934jE2.f5210a;
                                    nullabilityQualifier4 = c0934jA.f5210a;
                                    if (nullabilityQualifier3.compareTo(nullabilityQualifier4) >= 0) {
                                        c0934jA = c0934jE2;
                                    }
                                } else {
                                    nullabilityQualifier3 = c0934jE2.f5210a;
                                    nullabilityQualifier4 = c0934jA.f5210a;
                                    if (nullabilityQualifier3.compareTo(nullabilityQualifier4) >= 0) {
                                        c0934jA = c0934jE2;
                                    }
                                }
                            } else if (z15) {
                                nullabilityQualifier3 = c0934jE2.f5210a;
                                nullabilityQualifier4 = c0934jA.f5210a;
                                if (nullabilityQualifier3.compareTo(nullabilityQualifier4) >= 0) {
                                    c0934jA = c0934jE2;
                                }
                            } else {
                                nullabilityQualifier3 = c0934jE2.f5210a;
                                nullabilityQualifier4 = c0934jA.f5210a;
                                if (nullabilityQualifier3.compareTo(nullabilityQualifier4) >= 0) {
                                    c0934jA = c0934jE2;
                                }
                            }
                        }
                    }
                    if (c0934jA != null) {
                        nullabilityQualifier2 = c0934jA.f5210a;
                    } else {
                        nullabilityQualifier2 = null;
                    }
                    if (c0934jA != null) {
                        z14 = true;
                        if (c0934jA.f5211b) {
                        }
                        c0932h = new C0932h(nullabilityQualifier2, mutabilityQualifier, z13, z24);
                    } else {
                        z14 = true;
                    }
                    c0932h = new C0932h(nullabilityQualifier2, mutabilityQualifier, z13, z24);
                }
            }
            ArrayList<C0932h> superQualifiers = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                AbstractC0928d.a aVar4 = (AbstractC0928d.a) CollectionsKt.K(i11, (List) it6.next());
                if (aVar4 == null || (eVar2 = aVar4.f5180a) == null) {
                    c0932h2 = null;
                } else {
                    NullabilityQualifier nullabilityQualifierH2 = m0Var.h(eVar2);
                    if (nullabilityQualifierH2 == null) {
                        p174kotlin.reflect.jvm.internal.impl.types.P pG = m0Var.g(eVar2);
                        nullabilityQualifierH = pG != null ? m0Var.h(pG) : null;
                    } else {
                        nullabilityQualifierH = nullabilityQualifierH2;
                    }
                    p174kotlin.reflect.jvm.internal.impl.types.checker.t tVar5 = p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a;
                    p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
                    p174kotlin.reflect.jvm.internal.impl.name.d dVarN = m0Var.n(tVar5.d0(eVar2));
                    cVar.getClass();
                    MutabilityQualifier mutabilityQualifier3 = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31529l.containsKey(dVarN) ? MutabilityQualifier.READ_ONLY : p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31528k.containsKey(m0Var.n(tVar5.T(eVar2))) ? MutabilityQualifier.MUTABLE : null;
                    if (tVar5.s0(eVar2)) {
                        z19 = z14;
                    } else {
                        Intrinsics.checkNotNullParameter(eVar2, "<this>");
                        if (((p174kotlin.reflect.jvm.internal.impl.types.P) eVar2).P0() instanceof C0933i) {
                            z19 = z14;
                        } else {
                            z19 = false;
                        }
                    }
                    c0932h2 = new C0932h(nullabilityQualifierH, mutabilityQualifier3, z19, nullabilityQualifierH != nullabilityQualifierH2 ? z14 : false);
                }
                if (c0932h2 != null) {
                    superQualifiers.add(c0932h2);
                }
            }
            boolean z26 = (i11 == 0 && z20) ? z14 : false;
            if (i11 == 0) {
                p409zd.a aVar5 = aVar;
                if (!(aVar5 instanceof p394yd.f0) || ((p394yd.f0) aVar5).k0() == null) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
            } else {
                z17 = false;
            }
            Intrinsics.checkNotNullParameter(c0932h, "<this>");
            Intrinsics.checkNotNullParameter(superQualifiers, "superQualifiers");
            ArrayList arrayList3 = new ArrayList();
            for (C0932h c0932h3 : superQualifiers) {
                NullabilityQualifier nullabilityQualifier8 = c0932h3.f5206d ? null : c0932h3.f5203a;
                if (nullabilityQualifier8 != null) {
                    arrayList3.add(nullabilityQualifier8);
                }
            }
            Set setL0 = CollectionsKt.l0(arrayList3);
            boolean z27 = c0932h.f5206d;
            NullabilityQualifier nullabilityQualifier9 = c0932h.f5203a;
            NullabilityQualifier nullabilityQualifier10 = z27 ? null : nullabilityQualifier9;
            NullabilityQualifier nullabilityQualifier11 = NullabilityQualifier.FORCE_FLEXIBILITY;
            if (nullabilityQualifier10 != nullabilityQualifier11) {
                nullabilityQualifier11 = (NullabilityQualifier) z8.h(setL0, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier10, z26);
            }
            if (nullabilityQualifier11 == null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it7 = superQualifiers.iterator();
                while (it7.hasNext()) {
                    NullabilityQualifier nullabilityQualifier12 = ((C0932h) it7.next()).f5203a;
                    if (nullabilityQualifier12 != null) {
                        arrayList4.add(nullabilityQualifier12);
                    }
                }
                Set setL1 = CollectionsKt.l0(arrayList4);
                nullabilityQualifier7 = NullabilityQualifier.FORCE_FLEXIBILITY;
                if (nullabilityQualifier9 != nullabilityQualifier7) {
                    nullabilityQualifier7 = (NullabilityQualifier) z8.h(setL1, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier9, z26);
                }
            } else {
                nullabilityQualifier7 = nullabilityQualifier11;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it8 = superQualifiers.iterator();
            while (it8.hasNext()) {
                MutabilityQualifier mutabilityQualifier4 = ((C0932h) it8.next()).f5204b;
                if (mutabilityQualifier4 != null) {
                    arrayList5.add(mutabilityQualifier4);
                }
            }
            MutabilityQualifier mutabilityQualifier5 = (MutabilityQualifier) z8.h(CollectionsKt.l0(arrayList5), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, c0932h.f5204b, z26);
            NullabilityQualifier nullabilityQualifier13 = (nullabilityQualifier7 == null || z10 || (z17 && nullabilityQualifier7 == NullabilityQualifier.NULLABLE)) ? null : nullabilityQualifier7;
            if (nullabilityQualifier13 != NullabilityQualifier.NOT_NULL) {
                z18 = false;
            } else {
                if (!c0932h.f5205c) {
                    if (!superQualifiers.isEmpty()) {
                        Iterator it9 = superQualifiers.iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                if (((C0932h) it9.next()).f5205c) {
                                }
                            }
                        }
                    }
                    z18 = false;
                }
                z18 = z14;
            }
            c0932hArr[i11] = new C0932h(nullabilityQualifier13, mutabilityQualifier5, z18, (nullabilityQualifier13 == null || nullabilityQualifier11 == nullabilityQualifier7) ? false : z14);
            i11++;
            size = i10;
            arrayListL = arrayList;
            kVar2 = kVar;
            c0932hArr2 = c0932hArr;
        }
        C0926b qualifiers = new C0926b(n0Var, c0932hArr2);
        C0931g c0931g = this.f5214a;
        c0931g.getClass();
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return c0931g.b(p10.P0(), qualifiers, 0, m0Var.f5229e).f5195a;
    }

    public final p174kotlin.reflect.jvm.internal.impl.types.P b(p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar, p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, boolean z10, Id.k kVar, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, n0 n0Var, boolean z11, Function1 function1) {
        m0 m0Var = new m0(aVar2, z10, kVar, annotationQualifierApplicabilityType, false, 16, null);
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = (p174kotlin.reflect.jvm.internal.impl.types.P) function1.invoke(aVar);
        Collection<? extends CallableMemberDescriptor> collectionQ = aVar.q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionQ;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Intrinsics.c(callableMemberDescriptor);
            arrayList.add((p174kotlin.reflect.jvm.internal.impl.types.P) function1.invoke(callableMemberDescriptor));
        }
        return a(m0Var, p10, arrayList, n0Var, z11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:111:0x0207  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0217  */
    /* JADX WARN: Code duplicated, block: B:119:0x021b  */
    /* JADX WARN: Code duplicated, block: B:120:0x021e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0243  */
    /* JADX WARN: Code duplicated, block: B:128:0x0255  */
    /* JADX WARN: Code duplicated, block: B:130:0x0258  */
    /* JADX WARN: Code duplicated, block: B:135:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x027a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0293  */
    /* JADX WARN: Code duplicated, block: B:144:0x0295  */
    /* JADX WARN: Code duplicated, block: B:146:0x0298  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:169:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:170:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:176:0x0302  */
    /* JADX WARN: Code duplicated, block: B:178:0x0306  */
    /* JADX WARN: Code duplicated, block: B:183:0x0323  */
    /* JADX WARN: Code duplicated, block: B:189:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:? A[LOOP:4: B:136:0x0274->B:206:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0151  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    @NotNull
    public final ArrayList c(@NotNull Id.k c10, @NotNull Collection platformSignatures) {
        p409zd.g annotations;
        p174kotlin.reflect.jvm.internal.impl.types.P type;
        e0 e0Var;
        boolean z10;
        ArrayList arrayList;
        p394yd.M m10;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
        n0 n0Var;
        p174kotlin.reflect.jvm.internal.impl.types.P pB;
        p174kotlin.reflect.jvm.internal.impl.types.P returnType;
        j0 j0Var;
        boolean z11;
        Pair pair;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        p174kotlin.reflect.jvm.internal.impl.types.P type2;
        p394yd.P pL0;
        p394yd.P pL1;
        boolean zD;
        List<p394yd.f0> list;
        Iterator<T> it;
        p174kotlin.reflect.jvm.internal.impl.types.P type3;
        boolean z12;
        p174kotlin.reflect.jvm.internal.impl.types.P type4;
        n0 n0Var2;
        Id.k kVar;
        Id.k kVarB;
        List<n0> list2;
        Id.k kVarB2;
        Bd.O o10;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(platformSignatures, "platformSignatures");
        Collection<CallableMemberDescriptor> collection = platformSignatures;
        int i13 = 10;
        ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        for (CallableMemberDescriptor memberDescriptor : collection) {
            if (memberDescriptor instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) {
                boolean z13 = true;
                if (memberDescriptor.f() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && memberDescriptor.G0().q().size() == 1) {
                    i10 = i13;
                } else {
                    InterfaceC3366d interfaceC3366dA = C3375m.a(memberDescriptor);
                    if (interfaceC3366dA == null) {
                        annotations = memberDescriptor.getAnnotations();
                    } else {
                        C0862n c0862n = interfaceC3366dA instanceof C0862n ? (C0862n) interfaceC3366dA : null;
                        List list3 = c0862n != null ? (List) c0862n.f4005m.getValue() : null;
                        List list4 = list3;
                        if (list4 == null || list4.isEmpty()) {
                            annotations = memberDescriptor.getAnnotations();
                        } else {
                            List list5 = list3;
                            ArrayList arrayList4 = new ArrayList(p174kotlin.collections.q.m(list5, i13));
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(new C0858j(c10, (InterfaceC0894a) it2.next(), true));
                            }
                            zd.g.a aVar = p409zd.g.f38359k3;
                            ArrayList arrayListT = CollectionsKt.T(memberDescriptor.getAnnotations(), arrayList4);
                            aVar.getClass();
                            annotations = zd.g.a.a(arrayListT);
                        }
                    }
                    Id.k kVarB3 = Id.c.b(c10, annotations);
                    p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (!(memberDescriptor instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) || (o10 = ((Bd.N) memberDescriptor).f690x) == null || o10.f666e) ? memberDescriptor : o10;
                    if (memberDescriptor.l0() != null) {
                        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar = aVar2 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e ? (p174kotlin.reflect.jvm.internal.impl.descriptors.e) aVar2 : null;
                        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar3 = eVar != null ? (p394yd.f0) eVar.i0(JavaMethodDescriptor.f31657G) : null;
                        type = b((p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor, aVar3, false, (aVar3 == null || (kVarB2 = Id.c.b(kVarB3, aVar3.getAnnotations())) == null) ? kVarB3 : kVarB2, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, null, false, f0.f5193a);
                    } else {
                        type = null;
                    }
                    JavaMethodDescriptor javaMethodDescriptor = memberDescriptor instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) memberDescriptor : null;
                    if (javaMethodDescriptor != null) {
                        p174kotlin.reflect.jvm.internal.impl.load.kotlin.F f10 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f31718a;
                        InterfaceC3369g interfaceC3369gE = javaMethodDescriptor.e();
                        Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String strA = p174kotlin.reflect.jvm.internal.impl.load.kotlin.B.a(f10, (InterfaceC3364b) interfaceC3369gE, p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(javaMethodDescriptor, 3));
                        if (strA == null || (e0Var = (e0) d0.f5186d.get(strA)) == null) {
                            e0Var = null;
                        } else {
                            String str = e0Var.f5190c;
                            if (str != null && !p174kotlin.text.n.q(str, "2.", false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (str != null) {
                                e0Var = e0Var.f5191d;
                            }
                        }
                    } else {
                        e0Var = null;
                    }
                    if (e0Var != null) {
                        e0Var.f5189b.size();
                        ((JavaMethodDescriptor) memberDescriptor).h().size();
                    }
                    p174kotlin.reflect.jvm.internal.impl.load.java.A javaTypeEnhancementState = c10.f3236a.f3223v;
                    Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
                    if (javaTypeEnhancementState.f31580b.invoke(p174kotlin.reflect.jvm.internal.impl.load.java.y.f31702a) == ReportLevel.STRICT) {
                        Intrinsics.checkNotNullParameter(memberDescriptor, "memberDescriptor");
                        if ((memberDescriptor instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e) && Intrinsics.a(memberDescriptor.i0(JavaMethodDescriptor.f31658H), Boolean.TRUE)) {
                            z10 = true;
                        }
                        List<p394yd.f0> listH = aVar2.h();
                        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                        List<p394yd.f0> list6 = listH;
                        arrayList = new ArrayList(p174kotlin.collections.q.m(list6, i13));
                        for (p394yd.f0 f0Var : list6) {
                            if (e0Var != null || (list2 = e0Var.f5189b) == null) {
                                n0Var2 = null;
                            } else {
                                n0Var2 = (n0) CollectionsKt.K(f0Var.i(), list2);
                            }
                            Function1 g0Var = new g0(f0Var);
                            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar4 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                            if (f0Var != null || (kVarB = Id.c.b(kVarB3, f0Var.getAnnotations())) == null) {
                                kVar = kVarB3;
                            } else {
                                kVar = kVarB;
                            }
                            arrayList.add(b(aVar4, f0Var, false, kVar, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, n0Var2, z10, g0Var));
                        }
                        if (memberDescriptor instanceof p394yd.M) {
                            m10 = (p394yd.M) memberDescriptor;
                        } else {
                            m10 = null;
                        }
                        if (m10 == null && C0852d.a(m10)) {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
                        } else {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                        }
                        if (e0Var != null) {
                            n0Var = e0Var.f5188a;
                        } else {
                            n0Var = null;
                        }
                        pB = b((p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor, aVar2, true, kVarB3, annotationQualifierApplicabilityType, n0Var, false, h0.f5207a);
                        returnType = memberDescriptor.getReturnType();
                        Intrinsics.c(returnType);
                        j0Var = j0.f5212a;
                        if (D0.c(returnType, j0Var)) {
                            z11 = true;
                        } else {
                            pL1 = memberDescriptor.l0();
                            if (pL1 != null || (type4 = pL1.getType()) == null) {
                                zD = false;
                            } else {
                                zD = D0.d(type4, j0Var, null);
                            }
                            if (zD) {
                                z11 = true;
                            } else {
                                List<p394yd.f0> listH2 = memberDescriptor.h();
                                Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                                list = listH2;
                                if (!(list instanceof Collection) && list.isEmpty()) {
                                    z12 = false;
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((p394yd.f0) it.next()).getType();
                                    Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                                    if (D0.c(type3, j0.f5212a)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                                if (z12) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                        }
                        if (z11) {
                            pair = new Pair(Vd.c.f8611a, new C3016l(memberDescriptor));
                        } else {
                            pair = null;
                        }
                        if (type == null || pB != null) {
                            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar5 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                            if (type == null) {
                                pL0 = memberDescriptor.l0();
                                if (pL0 != null) {
                                    type = pL0.getType();
                                } else {
                                    type = null;
                                }
                            }
                            i10 = 10;
                            arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
                            i11 = 0;
                            for (Object obj : arrayList) {
                                i12 = i11 + 1;
                                if (i11 >= 0) {
                                    p174kotlin.collections.p.l();
                                    throw null;
                                }
                                type2 = (p174kotlin.reflect.jvm.internal.impl.types.P) obj;
                                if (type2 == null) {
                                    type2 = memberDescriptor.h().get(i11).getType();
                                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                }
                                arrayList2.add(type2);
                                i11 = i12;
                            }
                            if (pB == null) {
                                pB = memberDescriptor.getReturnType();
                                Intrinsics.c(pB);
                            }
                            memberDescriptor = aVar5.n0(type, arrayList2, pB, pair);
                        } else {
                            if (arrayList.isEmpty()) {
                                z13 = false;
                                break;
                            }
                            Iterator it3 = arrayList.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    z13 = false;
                                    break;
                                }
                            } while (!(((p174kotlin.reflect.jvm.internal.impl.types.P) it3.next()) != null));
                            if (z13 || pair != null) {
                                p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar6 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                                if (type == null) {
                                    pL0 = memberDescriptor.l0();
                                    if (pL0 != null) {
                                        type = pL0.getType();
                                    } else {
                                        type = null;
                                    }
                                }
                                i10 = 10;
                                arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
                                i11 = 0;
                                while (r10.hasNext()) {
                                    i12 = i11 + 1;
                                    if (i11 >= 0) {
                                        p174kotlin.collections.p.l();
                                        throw null;
                                    }
                                    type2 = (p174kotlin.reflect.jvm.internal.impl.types.P) obj;
                                    if (type2 == null) {
                                        type2 = memberDescriptor.h().get(i11).getType();
                                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                    }
                                    arrayList2.add(type2);
                                    i11 = i12;
                                }
                                if (pB == null) {
                                    pB = memberDescriptor.getReturnType();
                                    Intrinsics.c(pB);
                                }
                                memberDescriptor = aVar6.n0(type, arrayList2, pB, pair);
                            } else {
                                i10 = 10;
                            }
                        }
                    } else {
                        kVarB3.f3236a.f3221t.getClass();
                    }
                    z10 = false;
                    List<p394yd.f0> listH3 = aVar2.h();
                    Intrinsics.checkNotNullExpressionValue(listH3, "getValueParameters(...)");
                    List<p394yd.f0> list7 = listH3;
                    arrayList = new ArrayList(p174kotlin.collections.q.m(list7, i13));
                    while (r11.hasNext()) {
                        if (e0Var != null) {
                            n0Var2 = null;
                        } else {
                            n0Var2 = null;
                        }
                        Function1 g0Var2 = new g0(f0Var);
                        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar7 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                        if (f0Var != null) {
                            kVar = kVarB3;
                        } else {
                            kVar = kVarB3;
                        }
                        arrayList.add(b(aVar7, f0Var, false, kVar, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, n0Var2, z10, g0Var2));
                    }
                    if (memberDescriptor instanceof p394yd.M) {
                        m10 = (p394yd.M) memberDescriptor;
                    } else {
                        m10 = null;
                    }
                    if (m10 == null) {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    } else {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    }
                    if (e0Var != null) {
                        n0Var = e0Var.f5188a;
                    } else {
                        n0Var = null;
                    }
                    pB = b((p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor, aVar2, true, kVarB3, annotationQualifierApplicabilityType, n0Var, false, h0.f5207a);
                    returnType = memberDescriptor.getReturnType();
                    Intrinsics.c(returnType);
                    j0Var = j0.f5212a;
                    if (D0.c(returnType, j0Var)) {
                        z11 = true;
                    } else {
                        pL1 = memberDescriptor.l0();
                        if (pL1 != null) {
                            zD = false;
                        } else {
                            zD = false;
                        }
                        if (zD) {
                            List<p394yd.f0> listH4 = memberDescriptor.h();
                            Intrinsics.checkNotNullExpressionValue(listH4, "getValueParameters(...)");
                            list = listH4;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((p394yd.f0) it.next()).getType();
                                    Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                                    if (D0.c(type3, j0.f5212a)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((p394yd.f0) it.next()).getType();
                                    Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                                    if (D0.c(type3, j0.f5212a)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            }
                            if (z12) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else {
                            z11 = true;
                        }
                    }
                    if (z11) {
                        pair = new Pair(Vd.c.f8611a, new C3016l(memberDescriptor));
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar8 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                        if (type == null) {
                            pL0 = memberDescriptor.l0();
                            if (pL0 != null) {
                                type = pL0.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
                        i11 = 0;
                        while (r10.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                p174kotlin.collections.p.l();
                                throw null;
                            }
                            type2 = (p174kotlin.reflect.jvm.internal.impl.types.P) obj;
                            if (type2 == null) {
                                type2 = memberDescriptor.h().get(i11).getType();
                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                            }
                            arrayList2.add(type2);
                            i11 = i12;
                        }
                        if (pB == null) {
                            pB = memberDescriptor.getReturnType();
                            Intrinsics.c(pB);
                        }
                        memberDescriptor = aVar8.n0(type, arrayList2, pB, pair);
                    } else {
                        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar9 = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) memberDescriptor;
                        if (type == null) {
                            pL0 = memberDescriptor.l0();
                            if (pL0 != null) {
                                type = pL0.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
                        i11 = 0;
                        while (r10.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                p174kotlin.collections.p.l();
                                throw null;
                            }
                            type2 = (p174kotlin.reflect.jvm.internal.impl.types.P) obj;
                            if (type2 == null) {
                                type2 = memberDescriptor.h().get(i11).getType();
                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                            }
                            arrayList2.add(type2);
                            i11 = i12;
                        }
                        if (pB == null) {
                            pB = memberDescriptor.getReturnType();
                            Intrinsics.c(pB);
                        }
                        memberDescriptor = aVar9.n0(type, arrayList2, pB, pair);
                    }
                }
            } else {
                i10 = i13;
            }
            arrayList3.add(memberDescriptor);
            i13 = i10;
        }
        return arrayList3;
    }
}
