package com.dynatrace.android.compose;

import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TriToggleableComposeCallback.kt */
/* loaded from: classes.dex */
public final class TriToggleableComposeCallback implements Function0<Object>, ToggleableDataProvider {
    private final Function0 source;
    private final ToggleableState state;

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return this.source.invoke();
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    public String providesSourceName() {
        String name = this.source.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    public ToggleableState providesToggleableState() {
        return this.state;
    }
}
