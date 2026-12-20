package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W3 implements V3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1951xc f17789a = new C1951xc(Y2.f17833c, 9);

    @Override // com.google.android.gms.internal.measurement.V3
    public final boolean zzb() {
        return ((Boolean) f17789a.a(1, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final boolean zzc() {
        return ((Boolean) f17789a.a(2, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final boolean zzd() {
        return ((Boolean) f17789a.a(4, "measurement.rb.attribution.service", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final boolean zze() {
        return ((Boolean) f17789a.a(5, "measurement.rb.attribution.enable_trigger_redaction", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final boolean zzf() {
        return ((Boolean) f17789a.a(6, "measurement.rb.attribution.uuid_generation", true).get()).booleanValue();
    }
}
