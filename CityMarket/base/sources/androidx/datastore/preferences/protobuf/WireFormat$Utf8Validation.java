package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
enum WireFormat$Utf8Validation {
    LOOSE { // from class: androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation.1
        @Override // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC1448j abstractC1448j) {
            return abstractC1448j.t();
        }
    },
    STRICT { // from class: androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation.2
        @Override // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC1448j abstractC1448j) {
            return abstractC1448j.u();
        }
    },
    LAZY { // from class: androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation.3
        @Override // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC1448j abstractC1448j) {
            return abstractC1448j.h();
        }
    };

    public abstract Object readString(AbstractC1448j abstractC1448j);
}
