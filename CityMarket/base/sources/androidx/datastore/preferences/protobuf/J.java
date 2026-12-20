package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class J<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f14654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f14655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f14656c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat$FieldType f14657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f14658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat$FieldType f14659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f14660d;

        public a(WireFormat$FieldType wireFormat$FieldType, K k10, WireFormat$FieldType wireFormat$FieldType2, V v10) {
            this.f14657a = wireFormat$FieldType;
            this.f14658b = k10;
            this.f14659c = wireFormat$FieldType2;
            this.f14660d = v10;
        }
    }

    private J(a<K, V> aVar, K k10, V v10) {
        this.f14654a = aVar;
        this.f14655b = k10;
        this.f14656c = v10;
    }

    private J(WireFormat$FieldType wireFormat$FieldType, K k10, WireFormat$FieldType wireFormat$FieldType2, V v10) {
        this.f14654a = new a<>(wireFormat$FieldType, k10, wireFormat$FieldType2, v10);
        this.f14655b = k10;
        this.f14656c = v10;
    }

    public static <K, V> int a(a<K, V> aVar, K k10, V v10) {
        return C1459v.b(aVar.f14659c, 2, v10) + C1459v.b(aVar.f14657a, 1, k10);
    }

    public static J b(WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, PreferencesProto$Value preferencesProto$Value) {
        return new J(wireFormat$FieldType, "", wireFormat$FieldType2, preferencesProto$Value);
    }

    public static <K, V> void c(AbstractC1450l abstractC1450l, a<K, V> aVar, K k10, V v10) {
        C1459v.p(abstractC1450l, aVar.f14657a, 1, k10);
        C1459v.p(abstractC1450l, aVar.f14659c, 2, v10);
    }
}
