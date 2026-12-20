package Ed;

import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0613i extends AbstractC0612h implements Md.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Annotation f1780c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0613i(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Annotation annotation) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f1780c = annotation;
    }

    @Override // Md.c
    @NotNull
    public final C0611g a() {
        return new C0611g(this.f1780c);
    }
}
