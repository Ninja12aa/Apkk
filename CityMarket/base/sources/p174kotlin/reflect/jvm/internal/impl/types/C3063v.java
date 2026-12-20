package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;
import p409zd.g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3063v implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3063v f32841a = new C3063v();

    private C3063v() {
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    public final o0 a(@NotNull g annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (annotations.isEmpty()) {
            o0.f32825b.getClass();
            return o0.f32826c;
        }
        o0.a aVar = o0.f32825b;
        List listC = C2979o.c(new C3059q(annotations));
        aVar.getClass();
        return o0.a.a(listC);
    }
}
