package com.dynatrace.agent.events.enrichment;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AttributeSupplier.kt */
/* loaded from: classes.dex */
public final class AttributeSupplierKt {
    public static final void addAttribute(List list, String key, Object obj) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        Intrinsics.checkNotNull(obj);
        list.add(new EnrichmentAttribute(key, obj));
    }

    public static final void addAttributeIfValueNotNull(List list, String key, Object obj) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            addAttribute(list, key, obj);
        }
    }
}
