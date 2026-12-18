package com.dynatrace.agent.events.enrichment;

import com.dynatrace.agent.view.ViewContext;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewContextSupplier.kt */
/* loaded from: classes.dex */
public final class ViewContextSupplier implements AttributeSupplier {
    private final ViewContext viewContext;

    public ViewContextSupplier(ViewContext viewContext) {
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        this.viewContext = viewContext;
    }

    @Override // com.dynatrace.agent.events.enrichment.AttributeSupplier
    public List supply() {
        List createListBuilder = CollectionsKt.createListBuilder();
        AttributeSupplierKt.addAttribute(createListBuilder, "view.instance_id", this.viewContext.getId());
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "view.detected_name", this.viewContext.getDetectedName());
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "view.name", this.viewContext.getName());
        return CollectionsKt.build(createListBuilder);
    }
}
