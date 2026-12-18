package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClickableInfo.kt */
/* loaded from: classes.dex */
public final class ClickableInfo {
    private final Function0 function;
    private final String interactionType;
    private final Role role;

    public /* synthetic */ ClickableInfo(String str, Role role, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, role, function0);
    }

    private ClickableInfo(String interactionType, Role role, Function0 function) {
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        Intrinsics.checkNotNullParameter(function, "function");
        this.interactionType = interactionType;
        this.role = role;
        this.function = function;
    }

    public final String getInteractionType() {
        return this.interactionType;
    }

    /* renamed from: getRole-RLKlGQI, reason: not valid java name */
    public final Role m186getRoleRLKlGQI() {
        return this.role;
    }

    public final Function0 getFunction() {
        return this.function;
    }

    public String toString() {
        return "ClickableInfo{interactionType='" + this.interactionType + "', role=" + this.role + ", function=" + this.function.getClass().getName() + '}';
    }
}
