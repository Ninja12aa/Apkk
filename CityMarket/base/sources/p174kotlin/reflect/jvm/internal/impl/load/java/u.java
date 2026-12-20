package p174kotlin.reflect.jvm.internal.impl.load.java;

import Nd.C0934j;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> f31692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> f31693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f31694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Object f31695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31696e;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List<AnnotationQualifierApplicabilityType> listG = p.g(annotationQualifierApplicabilityType, annotationQualifierApplicabilityType2, annotationQualifierApplicabilityType3, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f31692a = listG;
        List<AnnotationQualifierApplicabilityType> listC = C2979o.c(annotationQualifierApplicabilityType3);
        f31693b = listC;
        c cVar = G.f31609a;
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        List<AnnotationQualifierApplicabilityType> list = listG;
        Map mapH = I.h(new Pair(cVar, new t(new C0934j(nullabilityQualifier, false, 2, null), list, false)), new Pair(G.f31610b, new t(new C0934j(nullabilityQualifier, false, 2, null), list, false)), new Pair(G.f31611c, new t(new C0934j(NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null), list, false, 4, null)));
        f31694c = mapH;
        List<AnnotationQualifierApplicabilityType> list2 = listC;
        Map mapH2 = I.h(new Pair(G.f31616h, new t(new C0934j(nullabilityQualifier, false, 2, null), list2, false, 4, null)), new Pair(G.f31617i, new t(new C0934j(NullabilityQualifier.NULLABLE, false, 2, null), list2, false, 4, null)));
        f31695d = mapH2;
        f31696e = I.j(mapH, mapH2);
    }
}
