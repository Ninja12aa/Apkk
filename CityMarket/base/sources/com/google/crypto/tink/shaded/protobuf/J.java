package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class J<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f21214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f21215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f21216c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat$FieldType f21217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f21218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat$FieldType f21219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f21220d;

        public a(WireFormat$FieldType wireFormat$FieldType, K k10, WireFormat$FieldType wireFormat$FieldType2, V v10) {
            this.f21217a = wireFormat$FieldType;
            this.f21218b = k10;
            this.f21219c = wireFormat$FieldType2;
            this.f21220d = v10;
        }
    }

    private J(a<K, V> aVar, K k10, V v10) {
        this.f21214a = aVar;
        this.f21215b = k10;
        this.f21216c = v10;
    }

    private J(WireFormat$FieldType wireFormat$FieldType, K k10, WireFormat$FieldType wireFormat$FieldType2, V v10) {
        this.f21214a = new a<>(wireFormat$FieldType, k10, wireFormat$FieldType2, v10);
        this.f21215b = k10;
        this.f21216c = v10;
    }

    public static <K, V> int a(a<K, V> aVar, K k10, V v10) {
        return C2428v.c(aVar.f21219c, 2, v10) + C2428v.c(aVar.f21217a, 1, k10);
    }

    public static <K, V> void b(AbstractC2419l abstractC2419l, a<K, V> aVar, K k10, V v10) {
        C2428v.q(abstractC2419l, aVar.f21217a, 1, k10);
        C2428v.q(abstractC2419l, aVar.f21219c, 2, v10);
    }
}
