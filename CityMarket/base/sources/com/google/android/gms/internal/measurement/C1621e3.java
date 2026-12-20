package com.google.android.gms.internal.measurement;

import com.medallia.digital.mobilesdk.C2527f4;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1621e3 implements InterfaceC1604d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1951xc f17976a = new C1951xc(Y2.f17833c, 86);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long A() {
        return ((Long) f17976a.b(62, "measurement.rb.attribution.max_queue_time", 864000000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long B() {
        return ((Long) f17976a.b(79, "measurement.upload.max_realtime_events_per_day", 10L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long C() {
        return ((Long) f17976a.b(81, "measurement.upload.retry_count", 6L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String D() {
        return (String) f17976a.c(44, "45811201", "de.aboutyou.mobile.app,de.zalando.prive,it.gruppobper.ams.android.bper,com.measurement.testapp,com.ingka.ikea.app,net.skyscanner.android.main,pl.com.rossmann.centauros").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long E() {
        return ((Long) f17976a.b(26, "measurement.alarm_manager.minimum_interval", C2527f4.b.f24736b).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long F() {
        return ((Long) f17976a.b(72, "measurement.upload.max_bundles", 100L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long G() {
        return ((Long) f17976a.b(33, "measurement.upload.refresh_blacklisted_config_interval", 604800000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long H() {
        return ((Long) f17976a.b(53, "measurement.sgtm.upload.min_delay_after_background", 600000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String I() {
        return (String) f17976a.c(63, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long J() {
        return ((Long) f17976a.b(80, "measurement.upload.max_batch_size", 65536L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long K() {
        return ((Long) f17976a.b(69, "measurement.upload.initial_upload_delay_time", 15000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long L() {
        return ((Long) f17976a.b(41, "measurement.sgtm.batch.retry_max_count", -1L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long M() {
        return ((Long) f17976a.b(84, "measurement.upload.window_interval", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long N() {
        return ((Long) f17976a.b(60, "measurement.rb.attribution.client.min_time_after_boot_seconds", 90L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long O() {
        return ((Long) f17976a.b(77, "measurement.upload.max_public_events_per_day", 50000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long P() {
        return ((Long) f17976a.b(50, "45784435", 50L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long Q() {
        return ((Long) f17976a.b(42, "measurement.sgtm.batch.retry_max_wait", 7200000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long R() {
        return ((Long) f17976a.b(70, "measurement.upload.interval", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String S() {
        return (String) f17976a.c(31, "measurement.rb.attribution.app_allowlist", "").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long T() {
        return ((Long) f17976a.b(51, "measurement.sgtm.upload.batches_retrieval_limit", 5L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long U() {
        return ((Long) f17976a.b(24, "measurement.rb.max_trigger_registrations_per_day", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String V() {
        return (String) f17976a.c(85, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String W() {
        return (String) f17976a.c(61, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long X() {
        return ((Long) f17976a.b(78, "measurement.upload.max_queue_time", 518400000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long Y() {
        return ((Long) f17976a.b(67, "measurement.redaction.app_instance_id.ttl", 7200000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long Z() {
        return ((Long) f17976a.b(39, "measurement.sgtm.batch.long_queuing_threshold", 14400000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long a() {
        return ((Long) f17976a.b(9, "measurement.upload.debug_upload_interval", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long a0() {
        return ((Long) f17976a.b(82, "measurement.upload.retry_time", 1800000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String b() {
        return (String) f17976a.c(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long b0() {
        return ((Long) f17976a.b(75, "measurement.upload.max_events_per_bundle", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long c() {
        return ((Long) f17976a.b(32, "measurement.upload.realtime_upload_interval", 10000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long c0() {
        return ((Long) f17976a.b(21, "measurement.experiment.max_ids", 50L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long d() {
        return ((Long) f17976a.b(12, "45776281", 10L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String d0() {
        return (String) f17976a.c(48, "measurement.sgtm.service_upload_apps_list", "de.aboutyou.mobile.app").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long e() {
        return ((Long) f17976a.b(11, "45769094", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long e0() {
        return ((Long) f17976a.b(68, "measurement.upload.backoff_period", 43200000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String f() {
        return (String) f17976a.c(14, "measurement.rb.attribution.event_params", "value|currency").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long f0() {
        return ((Long) f17976a.b(40, "measurement.sgtm.batch.retry_interval", 120000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long g() {
        return ((Long) f17976a.b(15, "measurement.upload.google_signal_max_queue_time", 605000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String g0() {
        return (String) f17976a.c(83, "measurement.upload.url", "https://app-measurement.com/a").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String h() {
        return (String) f17976a.c(7, "measurement.config.url_authority", "app-measurement.com").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long h0() {
        return ((Long) f17976a.b(76, "measurement.upload.max_events_per_day", 100000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final boolean i() {
        return ((Boolean) f17976a.a(10, "measurement.config.default_flag_values", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String i0() {
        return (String) f17976a.c(49, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long j() {
        return ((Long) f17976a.b(13, "measurement.session.engagement_interval", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String j0() {
        return (String) f17976a.c(65, "measurement.rb.attribution.uri_scheme", "https").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long k() {
        return ((Long) f17976a.b(17, "measurement.lifetimevalue.max_currency_tracked", 4L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long k0() {
        return ((Long) f17976a.b(45, "45811200", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long l() {
        return ((Long) f17976a.b(18, "measurement.dma_consent.max_daily_dcu_realtime_events", 1L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long l0() {
        return ((Long) f17976a.b(73, "measurement.upload.max_conversions_per_day", 10000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long m() {
        return ((Long) f17976a.b(58, "measurement.upload.stale_data_deletion_interval", C2527f4.b.f24738d).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long m0() {
        return ((Long) f17976a.b(54, "measurement.sgtm.upload.min_delay_after_broadcast", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final boolean n() {
        return ((Boolean) f17976a.a(30, "measurement.config.notify_trigger_uris_on_backgrounded", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long n0() {
        return ((Long) f17976a.b(46, "45782767", 300000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long o() {
        return ((Long) f17976a.b(59, "measurement.rb.attribution.max_retry_delay_seconds", 16L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String o0() {
        return (String) f17976a.c(64, "measurement.rb.attribution.query_parameters_to_remove", "").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long p() {
        return ((Long) f17976a.b(29, "measurement.rb.attribution.notify_app_delay_millis", 3000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long p0() {
        return ((Long) f17976a.b(66, "measurement.sdk.attribution.cache.ttl", 604800000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long q() {
        return ((Long) f17976a.b(28, "measurement.monitoring.sample_period_millis", C2527f4.b.f24738d).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long q0() {
        return ((Long) f17976a.b(37, "measurement.service_client.reconnect_millis", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long r() {
        return ((Long) f17976a.b(56, "measurement.sgtm.upload.retry_interval", 120000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long r0() {
        return ((Long) f17976a.b(57, "measurement.sgtm.upload.retry_max_wait", 7200000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long s() {
        return ((Long) f17976a.b(55, "measurement.sgtm.upload.min_delay_after_startup", 5000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long s0() {
        return ((Long) f17976a.b(74, "measurement.upload.max_error_events_per_day", 1000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long t() {
        return ((Long) f17976a.b(20, "measurement.store.max_stored_events_per_app", 100000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String t0() {
        return (String) f17976a.c(47, "45787041", "de.aboutyou.mobile.app:100,de.zalando.prive:100,it.gruppobper.ams.android.bper:100").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long u() {
        return ((Long) f17976a.b(43, "45786130", 20000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long v() {
        return ((Long) f17976a.b(71, "measurement.upload.max_bundle_size", 65536L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long w() {
        return ((Long) f17976a.b(35, "measurement.service_client.idle_disconnect_millis", 5000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long x() {
        return ((Long) f17976a.b(27, "measurement.upload.minimum_delay", 500L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long y() {
        return ((Long) f17976a.b(52, "measurement.sgtm.upload.max_queued_batches", 5000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long z() {
        return ((Long) f17976a.b(25, "measurement.rb.attribution.client.min_ad_services_version", 7L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zza() {
        return ((Long) f17976a.b(0, "measurement.ad_id_cache_time", 10000L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzb() {
        return ((Long) f17976a.b(1, "measurement.app_uninstalled_additional_ad_id_cache_time", C2527f4.b.f24737c).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final boolean zzc() {
        return ((Boolean) f17976a.a(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzd() {
        return ((Long) f17976a.b(3, "measurement.max_bundles_per_iteration", 100L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String zze() {
        return (String) f17976a.c(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzf() {
        return ((Long) f17976a.b(5, "measurement.config.cache_time", C2527f4.b.f24738d).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final String zzh() {
        return (String) f17976a.c(8, "measurement.config.url_scheme", "https").get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzs() {
        return ((Long) f17976a.b(19, "measurement.upload.max_event_parameter_value_length", 500L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzv() {
        return ((Long) f17976a.b(22, "measurement.audience.filter_result_max_count", 200L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1604d3
    public final long zzw() {
        return ((Long) f17976a.b(23, "measurement.upload.max_item_scoped_custom_parameters", 27L).get()).longValue();
    }
}
