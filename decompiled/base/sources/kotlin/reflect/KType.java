package kotlin.reflect;

import java.util.List;

/* compiled from: KType.kt */
/* loaded from: classes2.dex */
public interface KType extends KAnnotatedElement {
    List<KTypeProjection> getArguments();

    KClassifier getClassifier();

    boolean isMarkedNullable();
}
