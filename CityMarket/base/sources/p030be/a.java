package p030be;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.c;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: SerializerExtensionProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f16393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h.f<p174kotlin.reflect.jvm.internal.impl.metadata.a, List<ProtoBuf$Annotation>> f16394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h.f<ProtoBuf$Class, List<ProtoBuf$Annotation>> f16395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final h.f<d, List<ProtoBuf$Annotation>> f16396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final h.f<d, List<ProtoBuf$Annotation>> f16397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final h.f<g, List<ProtoBuf$Annotation>> f16398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final h.f<g, List<ProtoBuf$Annotation>> f16399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final h.f<g, List<ProtoBuf$Annotation>> f16400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final h.f<g, List<ProtoBuf$Annotation>> f16401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final h.f<g, List<ProtoBuf$Annotation>> f16402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final h.f<g, List<ProtoBuf$Annotation>> f16403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final h.f<c, List<ProtoBuf$Annotation>> f16404l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final h.f<g, ProtoBuf$Annotation.Argument.Value> f16405m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final h.f<k, List<ProtoBuf$Annotation>> f16406n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final h.f<ProtoBuf$Type, List<ProtoBuf$Annotation>> f16407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final h.f<ProtoBuf$TypeParameter, List<ProtoBuf$Annotation>> f16408p;

    public a(@NotNull f extensionRegistry, @NotNull h.f<e, Integer> packageFqName, @NotNull h.f<p174kotlin.reflect.jvm.internal.impl.metadata.a, List<ProtoBuf$Annotation>> constructorAnnotation, @NotNull h.f<ProtoBuf$Class, List<ProtoBuf$Annotation>> classAnnotation, @NotNull h.f<d, List<ProtoBuf$Annotation>> functionAnnotation, @Nullable h.f<d, List<ProtoBuf$Annotation>> fVar, @NotNull h.f<g, List<ProtoBuf$Annotation>> propertyAnnotation, @NotNull h.f<g, List<ProtoBuf$Annotation>> propertyGetterAnnotation, @NotNull h.f<g, List<ProtoBuf$Annotation>> propertySetterAnnotation, @Nullable h.f<g, List<ProtoBuf$Annotation>> fVar2, @Nullable h.f<g, List<ProtoBuf$Annotation>> fVar3, @Nullable h.f<g, List<ProtoBuf$Annotation>> fVar4, @NotNull h.f<c, List<ProtoBuf$Annotation>> enumEntryAnnotation, @NotNull h.f<g, ProtoBuf$Annotation.Argument.Value> compileTimeValue, @NotNull h.f<k, List<ProtoBuf$Annotation>> parameterAnnotation, @NotNull h.f<ProtoBuf$Type, List<ProtoBuf$Annotation>> typeAnnotation, @NotNull h.f<ProtoBuf$TypeParameter, List<ProtoBuf$Annotation>> typeParameterAnnotation) {
        Intrinsics.checkNotNullParameter(extensionRegistry, "extensionRegistry");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(constructorAnnotation, "constructorAnnotation");
        Intrinsics.checkNotNullParameter(classAnnotation, "classAnnotation");
        Intrinsics.checkNotNullParameter(functionAnnotation, "functionAnnotation");
        Intrinsics.checkNotNullParameter(propertyAnnotation, "propertyAnnotation");
        Intrinsics.checkNotNullParameter(propertyGetterAnnotation, "propertyGetterAnnotation");
        Intrinsics.checkNotNullParameter(propertySetterAnnotation, "propertySetterAnnotation");
        Intrinsics.checkNotNullParameter(enumEntryAnnotation, "enumEntryAnnotation");
        Intrinsics.checkNotNullParameter(compileTimeValue, "compileTimeValue");
        Intrinsics.checkNotNullParameter(parameterAnnotation, "parameterAnnotation");
        Intrinsics.checkNotNullParameter(typeAnnotation, "typeAnnotation");
        Intrinsics.checkNotNullParameter(typeParameterAnnotation, "typeParameterAnnotation");
        this.f16393a = extensionRegistry;
        this.f16394b = constructorAnnotation;
        this.f16395c = classAnnotation;
        this.f16396d = functionAnnotation;
        this.f16397e = fVar;
        this.f16398f = propertyAnnotation;
        this.f16399g = propertyGetterAnnotation;
        this.f16400h = propertySetterAnnotation;
        this.f16401i = fVar2;
        this.f16402j = fVar3;
        this.f16403k = fVar4;
        this.f16404l = enumEntryAnnotation;
        this.f16405m = compileTimeValue;
        this.f16406n = parameterAnnotation;
        this.f16407o = typeAnnotation;
        this.f16408p = typeParameterAnnotation;
    }
}
