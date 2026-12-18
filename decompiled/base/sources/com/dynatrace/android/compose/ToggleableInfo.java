package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToggleableInfo.kt */
/* loaded from: classes.dex */
public final class ToggleableInfo {
    private final Role role;
    private final String sourceName;
    private final ToggleableState state;

    public /* synthetic */ ToggleableInfo(ToggleableState toggleableState, Role role, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(toggleableState, role, str);
    }

    private ToggleableInfo(ToggleableState state, Role role, String sourceName) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.state = state;
        this.role = role;
        this.sourceName = sourceName;
    }

    public final ToggleableState getState() {
        return this.state;
    }

    /* renamed from: getRole-RLKlGQI, reason: not valid java name */
    public final Role m187getRoleRLKlGQI() {
        return this.role;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public String toString() {
        return "ToggleableInfo(state=" + this.state + ", role=" + this.role + ", sourceName='" + this.sourceName + "')";
    }
}
