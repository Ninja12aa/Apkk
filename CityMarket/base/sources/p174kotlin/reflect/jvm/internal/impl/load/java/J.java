package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J<T> implements H<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<c, T> f31630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LockBasedStorageManager.j f31631c;

    /* JADX WARN: Multi-variable type inference failed */
    public J(@NotNull Map<c, ? extends T> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.f31630b = states;
        LockBasedStorageManager.j jVarI = new LockBasedStorageManager("Java nullability annotation states").i(new I(this));
        Intrinsics.checkNotNullExpressionValue(jVarI, "createMemoizedFunctionWithNullableValues(...)");
        this.f31631c = jVarI;
    }
}
