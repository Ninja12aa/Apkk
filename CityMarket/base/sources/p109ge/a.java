package p109ge;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<n0> f28566a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends n0> translators) {
        Intrinsics.checkNotNullParameter(translators, "translators");
        this.f28566a = translators;
    }
}
