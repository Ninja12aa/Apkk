package com.dynatrace.agent.events.enrichment;

import com.dynatrace.android.agent.util.Utility;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AttributeAggregator.kt */
/* loaded from: classes.dex */
public final class AttributeAggregator {
    private final List suppliers;

    public AttributeAggregator(List suppliers) {
        Intrinsics.checkNotNullParameter(suppliers, "suppliers");
        this.suppliers = suppliers;
    }

    public final Map aggregatedAttributes() {
        TreeMap treeMap = new TreeMap();
        Iterator it = this.suppliers.iterator();
        while (it.hasNext()) {
            for (EnrichmentAttribute enrichmentAttribute : ((AttributeSupplier) it.next()).supply()) {
                if (treeMap.containsKey(enrichmentAttribute.getKey())) {
                    Utility.devLog("dtxEnrichment", "attribute aggregation: overriding existing attribute " + treeMap.get(enrichmentAttribute.getKey()) + " with " + enrichmentAttribute);
                }
                treeMap.put(enrichmentAttribute.getKey(), enrichmentAttribute);
            }
        }
        return treeMap;
    }
}
