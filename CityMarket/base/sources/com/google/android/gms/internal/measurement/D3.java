package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D3 implements C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f17341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Eb f17342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Eb f17343c;

    static {
        Ob ob2 = Y2.f17833c;
        f17341a = ob2.a("measurement.audience.refresh_event_count_filters_timestamp", false);
        f17342b = ob2.a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f17343c = ob2.a("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final boolean zzb() {
        return ((Boolean) f17341a.get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final boolean zzc() {
        return ((Boolean) f17342b.get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final boolean zzd() {
        return ((Boolean) f17343c.get()).booleanValue();
    }
}
