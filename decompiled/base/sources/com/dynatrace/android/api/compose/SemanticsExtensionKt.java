package com.dynatrace.android.api.compose;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: SemanticsExtension.kt */
/* loaded from: classes.dex */
public final class SemanticsExtensionKt {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsExtensionKt.class, "dtActionName", "getDtActionName(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1))};
    private static final SemanticsPropertyKey DtActionName = new SemanticsPropertyKey("DtActionName", (Function2) null, 2, (DefaultConstructorMarker) null);

    public static final SemanticsPropertyKey getDtActionName() {
        return DtActionName;
    }
}
