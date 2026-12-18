package com.dynatrace.agent.compose.userinteraction.utils;

import java.util.Set;
import kotlin.collections.SetsKt;

/* compiled from: UserInteractionUtils.kt */
/* loaded from: classes.dex */
public final class UserInteractionUtilsKt {
    private static final Set CLICKABLE_MODIFIER_NAMES = SetsKt.setOf((Object[]) new String[]{"androidx.compose.foundation.ClickableElement", "androidx.compose.foundation.CombinedClickableElement"});

    public static final Set<String> getCLICKABLE_MODIFIER_NAMES() {
        return CLICKABLE_MODIFIER_NAMES;
    }
}
