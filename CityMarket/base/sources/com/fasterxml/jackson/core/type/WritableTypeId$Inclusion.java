package com.fasterxml.jackson.core.type;

/* JADX INFO: loaded from: classes.dex */
public enum WritableTypeId$Inclusion {
    WRAPPER_ARRAY,
    WRAPPER_OBJECT,
    METADATA_PROPERTY,
    PAYLOAD_PROPERTY,
    PARENT_PROPERTY;

    public boolean requiresObjectContext() {
        return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
    }
}
