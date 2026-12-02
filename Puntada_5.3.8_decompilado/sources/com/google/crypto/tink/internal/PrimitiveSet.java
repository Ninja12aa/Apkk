package com.google.crypto.tink.internal;

import com.google.crypto.tink.CryptoFormat;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class PrimitiveSet {
    private final MonitoringAnnotations annotations;
    private final Map entries;
    private final List entriesInKeysetOrder;
    private final Entry primary;
    private final Class primitiveClass;

    /* loaded from: classes2.dex */
    public static final class Entry {
        private final Object fullPrimitive;
        private final Key key;
        private final int keyId;
        private final String keyTypeUrl;
        private final Bytes outputPrefix;
        private final OutputPrefixType outputPrefixType;
        private final KeyStatusType status;

        private Entry(Object obj, Bytes bytes, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i, String str, Key key) {
            this.fullPrimitive = obj;
            this.outputPrefix = bytes;
            this.status = keyStatusType;
            this.outputPrefixType = outputPrefixType;
            this.keyId = i;
            this.keyTypeUrl = str;
            this.key = key;
        }

        public Object getFullPrimitive() {
            return this.fullPrimitive;
        }

        public KeyStatusType getStatus() {
            return this.status;
        }

        public OutputPrefixType getOutputPrefixType() {
            return this.outputPrefixType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bytes getOutputPrefix() {
            return this.outputPrefix;
        }

        public int getKeyId() {
            return this.keyId;
        }

        public String getKeyTypeUrl() {
            return this.keyTypeUrl;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void storeEntryInPrimitiveSet(Entry entry, Map map, List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(entry);
        List list2 = (List) map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList));
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list2);
            arrayList2.add(entry);
            map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList2));
        }
        list.add(entry);
    }

    public Entry getPrimary() {
        return this.primary;
    }

    public boolean hasAnnotations() {
        return !this.annotations.toMap().isEmpty();
    }

    public MonitoringAnnotations getAnnotations() {
        return this.annotations;
    }

    public List getRawPrimitives() {
        return getPrimitive(CryptoFormat.RAW_PREFIX);
    }

    public List getPrimitive(byte[] bArr) {
        List list = (List) this.entries.get(Bytes.copyFrom(bArr));
        return list != null ? list : Collections.emptyList();
    }

    public Collection getAll() {
        return this.entries.values();
    }

    private PrimitiveSet(Map map, List list, Entry entry, MonitoringAnnotations monitoringAnnotations, Class cls) {
        this.entries = map;
        this.entriesInKeysetOrder = list;
        this.primary = entry;
        this.primitiveClass = cls;
        this.annotations = monitoringAnnotations;
    }

    public Class getPrimitiveClass() {
        return this.primitiveClass;
    }

    /* loaded from: classes2.dex */
    public static class Builder {
        private MonitoringAnnotations annotations;
        private Map entries;
        private final List entriesInKeysetOrder;
        private Entry primary;
        private final Class primitiveClass;

        private Builder addEntry(Object obj, Key key, Keyset.Key key2, boolean z) {
            if (this.entries == null) {
                throw new IllegalStateException("addEntry cannot be called after build");
            }
            if (obj == null) {
                throw new NullPointerException("`fullPrimitive` must not be null");
            }
            if (key2.getStatus() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            Entry entry = new Entry(obj, Bytes.copyFrom(CryptoFormat.getOutputPrefix(key2)), key2.getStatus(), key2.getOutputPrefixType(), key2.getKeyId(), key2.getKeyData().getTypeUrl(), key);
            PrimitiveSet.storeEntryInPrimitiveSet(entry, this.entries, this.entriesInKeysetOrder);
            if (z) {
                if (this.primary != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.primary = entry;
            }
            return this;
        }

        public Builder addFullPrimitive(Object obj, Key key, Keyset.Key key2) {
            return addEntry(obj, key, key2, false);
        }

        public Builder addPrimaryFullPrimitive(Object obj, Key key, Keyset.Key key2) {
            return addEntry(obj, key, key2, true);
        }

        public Builder setAnnotations(MonitoringAnnotations monitoringAnnotations) {
            if (this.entries == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.annotations = monitoringAnnotations;
            return this;
        }

        public PrimitiveSet build() {
            Map map = this.entries;
            if (map == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            PrimitiveSet primitiveSet = new PrimitiveSet(map, this.entriesInKeysetOrder, this.primary, this.annotations, this.primitiveClass);
            this.entries = null;
            return primitiveSet;
        }

        private Builder(Class cls) {
            this.entries = new HashMap();
            this.entriesInKeysetOrder = new ArrayList();
            this.primitiveClass = cls;
            this.annotations = MonitoringAnnotations.EMPTY;
        }
    }

    public static Builder newBuilder(Class cls) {
        return new Builder(cls);
    }
}
