package com.dynatrace.android.compose;

import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.state.ToggleableStateKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WrappingToggleableComposeCallback.kt */
/* loaded from: classes.dex */
public final class WrappingToggleableComposeCallback implements Function0<Object>, ToggleableDataProvider {
    private final boolean checked;
    private final Function0 function;
    private final Function1 source;

    public WrappingToggleableComposeCallback(Function0<? extends Object> function, Function1<Object, ? extends Object> source, boolean z) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(source, "source");
        this.function = function;
        this.source = source;
        this.checked = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return this.function.invoke();
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    public String providesSourceName() {
        String name = this.source.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    public ToggleableState providesToggleableState() {
        return ToggleableStateKt.ToggleableState(this.checked);
    }
}
