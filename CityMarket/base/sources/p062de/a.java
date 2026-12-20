package p062de;

import Pd.b;
import java.util.List;
import org.jetbrains.annotations.NotNull;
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
import p174kotlin.text.n;

/* JADX INFO: compiled from: BuiltInSerializerProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends p030be.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a f26605q = new a();

    private a() {
        f fVar = new f();
        b.a(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "apply(...)");
        h.f<e, Integer> packageFqName = b.f6051a;
        Intrinsics.checkNotNullExpressionValue(packageFqName, "packageFqName");
        h.f<p174kotlin.reflect.jvm.internal.impl.metadata.a, List<ProtoBuf$Annotation>> constructorAnnotation = b.f6053c;
        Intrinsics.checkNotNullExpressionValue(constructorAnnotation, "constructorAnnotation");
        h.f<ProtoBuf$Class, List<ProtoBuf$Annotation>> classAnnotation = b.f6052b;
        Intrinsics.checkNotNullExpressionValue(classAnnotation, "classAnnotation");
        h.f<d, List<ProtoBuf$Annotation>> functionAnnotation = b.f6054d;
        Intrinsics.checkNotNullExpressionValue(functionAnnotation, "functionAnnotation");
        h.f<g, List<ProtoBuf$Annotation>> propertyAnnotation = b.f6055e;
        Intrinsics.checkNotNullExpressionValue(propertyAnnotation, "propertyAnnotation");
        h.f<g, List<ProtoBuf$Annotation>> propertyGetterAnnotation = b.f6056f;
        Intrinsics.checkNotNullExpressionValue(propertyGetterAnnotation, "propertyGetterAnnotation");
        h.f<g, List<ProtoBuf$Annotation>> propertySetterAnnotation = b.f6057g;
        Intrinsics.checkNotNullExpressionValue(propertySetterAnnotation, "propertySetterAnnotation");
        h.f<c, List<ProtoBuf$Annotation>> enumEntryAnnotation = b.f6059i;
        Intrinsics.checkNotNullExpressionValue(enumEntryAnnotation, "enumEntryAnnotation");
        h.f<g, ProtoBuf$Annotation.Argument.Value> compileTimeValue = b.f6058h;
        Intrinsics.checkNotNullExpressionValue(compileTimeValue, "compileTimeValue");
        h.f<k, List<ProtoBuf$Annotation>> parameterAnnotation = b.f6060j;
        Intrinsics.checkNotNullExpressionValue(parameterAnnotation, "parameterAnnotation");
        h.f<ProtoBuf$Type, List<ProtoBuf$Annotation>> typeAnnotation = b.f6061k;
        Intrinsics.checkNotNullExpressionValue(typeAnnotation, "typeAnnotation");
        h.f<ProtoBuf$TypeParameter, List<ProtoBuf$Annotation>> typeParameterAnnotation = b.f6062l;
        Intrinsics.checkNotNullExpressionValue(typeParameterAnnotation, "typeParameterAnnotation");
        super(fVar, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    @NotNull
    public static String a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        String strC;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n.n(fqName.f32390a.f32394a, '.', '/'));
        sb2.append('/');
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder sb3 = new StringBuilder();
        p174kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.f32390a;
        if (dVar.c()) {
            strC = "default-package";
        } else {
            strC = dVar.f().c();
            Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        }
        sb3.append(strC);
        sb3.append(".kotlin_builtins");
        sb2.append(sb3.toString());
        return sb2.toString();
    }
}
