package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3027h<A, C> extends AbstractBinaryClassAnnotationLoader.a<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<A, List<A>> f31746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<A, C> f31747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<A, C> f31748c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3027h(@NotNull Map<A, ? extends List<? extends A>> memberAnnotations, @NotNull Map<A, ? extends C> propertyConstants, @NotNull Map<A, ? extends C> annotationParametersDefaultValues) {
        Intrinsics.checkNotNullParameter(memberAnnotations, "memberAnnotations");
        Intrinsics.checkNotNullParameter(propertyConstants, "propertyConstants");
        Intrinsics.checkNotNullParameter(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f31746a = memberAnnotations;
        this.f31747b = propertyConstants;
        this.f31748c = annotationParametersDefaultValues;
    }
}
