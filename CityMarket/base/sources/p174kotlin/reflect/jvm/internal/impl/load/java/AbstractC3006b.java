package p174kotlin.reflect.jvm.internal.impl.load.java;

import Nd.C0934j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.O;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3006b<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31653c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A f31654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<Object, TAnnotation> f31655b;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.b$a */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String javaTarget = annotationQualifierApplicabilityType.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, annotationQualifierApplicabilityType);
            }
        }
        f31653c = linkedHashMap;
    }

    public AbstractC3006b(@NotNull A javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f31654a = javaTypeEnhancementState;
        this.f31655b = new ConcurrentHashMap<>();
    }

    @NotNull
    public abstract ArrayList a(@NotNull Object obj, boolean z10);

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final B b(@Nullable B b10, @NotNull Iterable<? extends TAnnotation> annotations) {
        EnumMap<AnnotationQualifierApplicabilityType, t> enumMap;
        t tVar;
        ReportLevel reportLevelJ;
        t tVar2;
        TAnnotation tannotationD;
        TAnnotation next;
        Pair pair;
        C0934j c0934jC;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        A a10 = this.f31654a;
        if (a10.f31581c) {
            return b10;
        }
        ArrayList<t> arrayList = new ArrayList();
        for (TAnnotation tannotation : annotations) {
            t tVar3 = null;
            if (a10.f31581c || (tVar = (t) u.f31696e.get(e(tannotation))) == null) {
                tVar2 = null;
            } else {
                c cVarE = e(tannotation);
                if (cVarE == null || !u.f31694c.containsKey(cVarE)) {
                    reportLevelJ = j(tannotation);
                    if (reportLevelJ == null) {
                        reportLevelJ = a10.f31579a.f31585a;
                    }
                } else {
                    reportLevelJ = a10.f31580b.invoke(cVarE);
                }
                if (reportLevelJ == ReportLevel.IGNORE) {
                    reportLevelJ = null;
                }
                if (reportLevelJ == null) {
                    tVar2 = null;
                } else {
                    C0934j nullabilityQualifier = C0934j.a(tVar.f31689a, null, reportLevelJ.isWarning(), 1);
                    Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
                    Collection<AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes = tVar.f31690b;
                    Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                    tVar2 = new t(nullabilityQualifier, qualifierApplicabilityTypes, tVar.f31691c);
                }
            }
            if (tVar2 != null) {
                tVar3 = tVar2;
            } else {
                if (a10.f31579a.f31588d || (tannotationD = d(tannotation, G.f31614f)) == null) {
                    pair = null;
                } else {
                    Iterator<TAnnotation> it = g(tannotation).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (k(next) == null);
                    if (next == null) {
                        pair = null;
                    } else {
                        ArrayList arrayListA = a(tannotationD, true);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it2 = arrayListA.iterator();
                        while (it2.hasNext()) {
                            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) f31653c.get((String) it2.next());
                            if (annotationQualifierApplicabilityType != null) {
                                linkedHashSet.add(annotationQualifierApplicabilityType);
                            }
                        }
                        if (linkedHashSet.contains(AnnotationQualifierApplicabilityType.TYPE_USE)) {
                            linkedHashSet = O.f(O.d(C2978n.I(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), linkedHashSet);
                        }
                        pair = new Pair(next, linkedHashSet);
                    }
                }
                if (pair != null) {
                    Set set = (Set) pair.f31175b;
                    ReportLevel reportLevelJ2 = j(tannotation);
                    A a11 = pair.f31174a;
                    if (reportLevelJ2 == null && (reportLevelJ2 = j(a11)) == null) {
                        reportLevelJ2 = a10.f31579a.f31585a;
                    }
                    if (!reportLevelJ2.isIgnore() && (c0934jC = c(a11, C3005a.f31652a)) != null) {
                        tVar3 = new t(C0934j.a(c0934jC, null, reportLevelJ2.isWarning(), 1), set, false, 4, null);
                    }
                }
            }
            if (tVar3 != null) {
                arrayList.add(tVar3);
            }
        }
        if (arrayList.isEmpty()) {
            return b10;
        }
        EnumMap enumMap2 = new EnumMap(AnnotationQualifierApplicabilityType.class);
        for (t tVar4 : arrayList) {
            for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 : tVar4.f31690b) {
                enumMap2.containsKey(annotationQualifierApplicabilityType2);
                enumMap2.put(annotationQualifierApplicabilityType2, tVar4);
            }
        }
        EnumMap enumMap3 = (b10 == null || (enumMap = b10.f31583a) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap((EnumMap) enumMap);
        boolean z10 = false;
        for (Map.Entry entry : enumMap2.entrySet()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = (AnnotationQualifierApplicabilityType) entry.getKey();
            t tVar5 = (t) entry.getValue();
            if (tVar5 != null) {
                enumMap3.put(annotationQualifierApplicabilityType3, tVar5);
                z10 = true;
            }
        }
        return !z10 ? b10 : new B(enumMap3);
    }

    public final C0934j c(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        C0934j c0934jI;
        C0934j c0934jI2 = i(tannotation, function1.invoke(tannotation).booleanValue());
        if (c0934jI2 != null) {
            return c0934jI2;
        }
        TAnnotation tannotationK = k(tannotation);
        if (tannotationK == null) {
            return null;
        }
        ReportLevel reportLevelJ = j(tannotation);
        if (reportLevelJ == null) {
            reportLevelJ = this.f31654a.f31579a.f31585a;
        }
        if (reportLevelJ.isIgnore() || (c0934jI = i(tannotationK, function1.invoke(tannotationK).booleanValue())) == null) {
            return null;
        }
        return C0934j.a(c0934jI, null, reportLevelJ.isWarning(), 1);
    }

    public final TAnnotation d(TAnnotation tannotation, c cVar) {
        for (TAnnotation tannotation2 : g(tannotation)) {
            if (Intrinsics.a(e(tannotation2), cVar)) {
                return tannotation2;
            }
        }
        return null;
    }

    @Nullable
    public abstract c e(@NotNull TAnnotation tannotation);

    @NotNull
    public abstract InterfaceC3364b f(@NotNull Object obj);

    @NotNull
    public abstract Iterable<TAnnotation> g(@NotNull TAnnotation tannotation);

    public final boolean h(TAnnotation tannotation, c cVar) {
        Iterable<TAnnotation> iterableG = g(tannotation);
        if ((iterableG instanceof Collection) && ((Collection) iterableG).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableG.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(e(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r6.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r6.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Nd.C0934j i(TAnnotation r6, boolean r7) {
        /*
            r5 = this;
            kotlin.reflect.jvm.internal.impl.name.c r0 = r5.e(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            kotlin.reflect.jvm.internal.impl.load.java.A r2 = r5.f31654a
            kotlin.jvm.functions.Function1<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.load.java.ReportLevel> r2 = r2.f31580b
            java.lang.Object r2 = r2.invoke(r0)
            kotlin.reflect.jvm.internal.impl.load.java.ReportLevel r2 = (p174kotlin.reflect.jvm.internal.impl.load.java.ReportLevel) r2
            boolean r3 = r2.isIgnore()
            if (r3 == 0) goto L19
            return r1
        L19:
            java.util.Set<kotlin.reflect.jvm.internal.impl.name.c> r3 = p174kotlin.reflect.jvm.internal.impl.load.java.G.f31619k
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L25
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NOT_NULL
            goto L83
        L25:
            java.util.Set<kotlin.reflect.jvm.internal.impl.name.c> r3 = p174kotlin.reflect.jvm.internal.impl.load.java.G.f31620l
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L30
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE
            goto L83
        L30:
            java.util.Set<kotlin.reflect.jvm.internal.impl.name.c> r3 = p174kotlin.reflect.jvm.internal.impl.load.java.G.f31621m
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L3b
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.FORCE_FLEXIBILITY
            goto L83
        L3b:
            kotlin.reflect.jvm.internal.impl.name.c r3 = p174kotlin.reflect.jvm.internal.impl.load.java.G.f31615g
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L92
            java.util.ArrayList r6 = r5.a(r6, r4)
            java.lang.Object r6 = p174kotlin.collections.CollectionsKt.J(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L81
            int r0 = r6.hashCode()
            switch(r0) {
                case 73135176: goto L75;
                case 74175084: goto L6c;
                case 433141802: goto L60;
                case 1933739535: goto L57;
                default: goto L56;
            }
        L56:
            goto L7d
        L57:
            java.lang.String r0 = "ALWAYS"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L7d
            goto L81
        L60:
            java.lang.String r0 = "UNKNOWN"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L69
            goto L7d
        L69:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.FORCE_FLEXIBILITY
            goto L83
        L6c:
            java.lang.String r0 = "NEVER"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L7e
            goto L7d
        L75:
            java.lang.String r0 = "MAYBE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L7e
        L7d:
            return r1
        L7e:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE
            goto L83
        L81:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r6 = p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NOT_NULL
        L83:
            Nd.j r0 = new Nd.j
            boolean r1 = r2.isWarning()
            if (r1 != 0) goto L8d
            if (r7 == 0) goto L8e
        L8d:
            r4 = 1
        L8e:
            r0.<init>(r6, r4)
            return r0
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p174kotlin.reflect.jvm.internal.impl.load.java.AbstractC3006b.i(java.lang.Object, boolean):Nd.j");
    }

    public final ReportLevel j(TAnnotation tannotation) {
        String str;
        A a10 = this.f31654a;
        ReportLevel reportLevel = a10.f31579a.f31587c.get(e(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationD = d(tannotation, G.f31625q);
        if (tannotationD == null || (str = (String) CollectionsKt.J(a(tannotationD, false))) == null) {
            return null;
        }
        ReportLevel reportLevel2 = a10.f31579a.f31586b;
        if (reportLevel2 != null) {
            return reportLevel2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    @Nullable
    public final TAnnotation k(@NotNull TAnnotation annotation) {
        TAnnotation tannotationK;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        if (this.f31654a.f31579a.f31588d) {
            return null;
        }
        if (CollectionsKt.B(G.f31618j, e(annotation)) || h(annotation, G.f31612d)) {
            return annotation;
        }
        if (!h(annotation, G.f31613e)) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f31655b;
        InterfaceC3364b interfaceC3364bF = f(annotation);
        TAnnotation tannotation = concurrentHashMap.get(interfaceC3364bF);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = g(annotation).iterator();
        do {
            if (!it.hasNext()) {
                tannotationK = null;
                break;
            }
            tannotationK = k(it.next());
        } while (tannotationK == null);
        if (tannotationK == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC3364bF, tannotationK);
        return tannotationPutIfAbsent == null ? tannotationK : tannotationPutIfAbsent;
    }
}
