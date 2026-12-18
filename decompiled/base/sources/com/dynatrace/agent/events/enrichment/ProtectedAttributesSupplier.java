package com.dynatrace.agent.events.enrichment;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProtectedAttributesSupplier.kt */
/* loaded from: classes.dex */
public final class ProtectedAttributesSupplier implements AttributeSupplier {
    public static final Companion Companion = new Companion(null);
    private final String agentVersion;
    private final String applicationId;

    public ProtectedAttributesSupplier(String applicationId, String agentVersion) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(agentVersion, "agentVersion");
        this.applicationId = applicationId;
        this.agentVersion = agentVersion;
    }

    @Override // com.dynatrace.agent.events.enrichment.AttributeSupplier
    public List supply() {
        List createListBuilder = CollectionsKt.createListBuilder();
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "dt.rum.schema_version", "0.23.0");
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "dt.rum.agent.version", this.agentVersion);
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "dt.rum.agent.type", "android");
        AttributeSupplierKt.addAttributeIfValueNotNull(createListBuilder, "dt.rum.application.id", this.applicationId);
        return CollectionsKt.build(createListBuilder);
    }

    /* compiled from: ProtectedAttributesSupplier.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
