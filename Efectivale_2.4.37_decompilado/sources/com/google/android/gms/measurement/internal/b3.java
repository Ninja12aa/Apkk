package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzhe;
import com.google.android.gms.internal.measurement.zzhp;
import com.google.android.gms.internal.measurement.zzia;
import com.google.android.gms.internal.measurement.zzng;
import com.google.android.gms.internal.measurement.zznj;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zznp;
import com.google.android.gms.internal.measurement.zzns;
import com.google.android.gms.internal.measurement.zznv;
import com.google.android.gms.internal.measurement.zzny;
import com.google.android.gms.internal.measurement.zzob;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.gms.internal.measurement.zzok;
import com.google.android.gms.internal.measurement.zzon;
import com.google.android.gms.internal.measurement.zzoq;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzoz;
import com.google.android.gms.internal.measurement.zzpc;
import com.google.android.gms.internal.measurement.zzpf;
import com.google.android.gms.internal.measurement.zzpi;
import com.google.android.gms.internal.measurement.zzpl;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b3 {
    public static final a3 A;
    public static final a3 A0;
    public static final a3 B;
    public static final a3 B0;
    public static final a3 C;
    public static final a3 C0;
    public static final a3 D;
    public static final a3 D0;
    public static final a3 E;
    public static final a3 F;
    public static final a3 G;
    public static final a3 H;
    public static final a3 I;
    public static final a3 J;
    public static final a3 K;
    public static final a3 L;
    public static final a3 M;
    public static final a3 N;
    public static final a3 O;
    public static final a3 P;
    public static final a3 Q;
    public static final a3 R;
    public static final a3 S;
    public static final a3 T;
    public static final a3 U;
    public static final a3 V;
    public static final a3 W;
    public static final a3 X;
    public static final a3 Y;
    public static final a3 Z;

    /* renamed from: a0 */
    public static final a3 f8063a0;

    /* renamed from: b0 */
    public static final a3 f8065b0;

    /* renamed from: c0 */
    public static final a3 f8067c0;

    /* renamed from: d0 */
    public static final a3 f8069d0;

    /* renamed from: e0 */
    public static final a3 f8071e0;

    /* renamed from: f0 */
    public static final a3 f8073f0;

    /* renamed from: g0 */
    public static final a3 f8075g0;

    /* renamed from: h0 */
    public static final a3 f8077h0;

    /* renamed from: i0 */
    public static final a3 f8079i0;

    /* renamed from: j0 */
    public static final a3 f8081j0;

    /* renamed from: k0 */
    public static final a3 f8083k0;

    /* renamed from: l0 */
    public static final a3 f8085l0;

    /* renamed from: m0 */
    public static final a3 f8087m0;

    /* renamed from: n0 */
    public static final a3 f8089n0;

    /* renamed from: o0 */
    public static final a3 f8091o0;

    /* renamed from: p0 */
    public static final a3 f8093p0;

    /* renamed from: q0 */
    public static final a3 f8095q0;

    /* renamed from: r0 */
    public static final a3 f8097r0;

    /* renamed from: s0 */
    public static final a3 f8099s0;

    /* renamed from: t0 */
    public static final a3 f8101t0;

    /* renamed from: u0 */
    public static final a3 f8103u0;

    /* renamed from: v0 */
    public static final a3 f8105v0;

    /* renamed from: w0 */
    public static final a3 f8107w0;

    /* renamed from: x0 */
    public static final a3 f8109x0;

    /* renamed from: y */
    public static final a3 f8110y;

    /* renamed from: y0 */
    public static final a3 f8111y0;

    /* renamed from: z */
    public static final a3 f8112z;

    /* renamed from: z0 */
    public static final a3 f8113z0;

    /* renamed from: a */
    private static final List f8062a = DesugarCollections.synchronizedList(new ArrayList());

    /* renamed from: b */
    private static final Set f8064b = DesugarCollections.synchronizedSet(new HashSet());

    /* renamed from: c */
    public static final a3 f8066c = a("measurement.ad_id_cache_time", 10000L, 10000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.h0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzb());
        }
    });

    /* renamed from: d */
    public static final a3 f8068d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.z
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzl());
        }
    });

    /* renamed from: e */
    public static final a3 f8070e = a("measurement.config.cache_time", 86400000L, 3600000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.l0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzd());
        }
    });

    /* renamed from: f */
    public static final a3 f8072f = a("measurement.config.url_scheme", "https", "https", new zzdx() { // from class: com.google.android.gms.measurement.internal.x0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return zznm.zzK();
        }
    });

    /* renamed from: g */
    public static final a3 f8074g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new zzdx() { // from class: com.google.android.gms.measurement.internal.k1
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return zznm.zzJ();
        }
    });

    /* renamed from: h */
    public static final a3 f8076h = a("measurement.upload.max_bundles", 100, 100, new zzdx() { // from class: com.google.android.gms.measurement.internal.w1
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzw());
        }
    });

    /* renamed from: i */
    public static final a3 f8078i = a("measurement.upload.max_batch_size", 65536, 65536, new zzdx() { // from class: com.google.android.gms.measurement.internal.j2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzE());
        }
    });

    /* renamed from: j */
    public static final a3 f8080j = a("measurement.upload.max_bundle_size", 65536, 65536, new zzdx() { // from class: com.google.android.gms.measurement.internal.r2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzv());
        }
    });

    /* renamed from: k */
    public static final a3 f8082k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new zzdx() { // from class: com.google.android.gms.measurement.internal.s2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzz());
        }
    });

    /* renamed from: l */
    public static final a3 f8084l = a("measurement.upload.max_events_per_day", 100000, 100000, new zzdx() { // from class: com.google.android.gms.measurement.internal.t2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzA());
        }
    });

    /* renamed from: m */
    public static final a3 f8086m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new zzdx() { // from class: com.google.android.gms.measurement.internal.s0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzy());
        }
    });

    /* renamed from: n */
    public static final a3 f8088n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new zzdx() { // from class: com.google.android.gms.measurement.internal.e1
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzB());
        }
    });

    /* renamed from: o */
    public static final a3 f8090o = a("measurement.upload.max_conversions_per_day", 10000, 10000, new zzdx() { // from class: com.google.android.gms.measurement.internal.p1
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzx());
        }
    });

    /* renamed from: p */
    public static final a3 f8092p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new zzdx() { // from class: com.google.android.gms.measurement.internal.b2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzD());
        }
    });

    /* renamed from: q */
    public static final a3 f8094q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new zzdx() { // from class: com.google.android.gms.measurement.internal.m2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Integer.valueOf((int) zznm.zzg());
        }
    });

    /* renamed from: r */
    public static final a3 f8096r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new zzdx() { // from class: com.google.android.gms.measurement.internal.u2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return zznm.zzL();
        }
    });

    /* renamed from: s */
    public static final a3 f8098s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.v2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzs());
        }
    });

    /* renamed from: t */
    public static final a3 f8100t = a("measurement.upload.window_interval", 3600000L, 3600000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.w2
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzH());
        }
    });

    /* renamed from: u */
    public static final a3 f8102u = a("measurement.upload.interval", 3600000L, 3600000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.w
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzu());
        }
    });

    /* renamed from: v */
    public static final a3 f8104v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.y
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzm());
        }
    });

    /* renamed from: w */
    public static final a3 f8106w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.a0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zze());
        }
    });

    /* renamed from: x */
    public static final a3 f8108x = a("measurement.upload.minimum_delay", 500L, 500L, new zzdx() { // from class: com.google.android.gms.measurement.internal.b0
        @Override // com.google.android.gms.measurement.internal.zzdx
        public final Object zza() {
            a3 a3Var = b3.f8066c;
            return Long.valueOf(zznm.zzk());
        }
    });

    static {
        Long valueOf = Long.valueOf(RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
        f8110y = a("measurement.alarm_manager.minimum_interval", valueOf, valueOf, new zzdx() { // from class: com.google.android.gms.measurement.internal.c0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzj());
            }
        });
        f8112z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.d0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzp());
            }
        });
        A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.e0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzn());
            }
        });
        B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.f0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzt());
            }
        });
        C = a("measurement.upload.retry_time", 1800000L, 1800000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.g0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzG());
            }
        });
        D = a("measurement.upload.retry_count", 6, 6, new zzdx() { // from class: com.google.android.gms.measurement.internal.i0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznm.zzF());
            }
        });
        E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.j0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzC());
            }
        });
        F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new zzdx() { // from class: com.google.android.gms.measurement.internal.k0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznm.zzf());
            }
        });
        G = a("measurement.audience.filter_result_max_count", 200, 200, new zzdx() { // from class: com.google.android.gms.measurement.internal.m0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznm.zzi());
            }
        });
        H = a("measurement.upload.max_public_user_properties", 25, 25, null);
        I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
        J = a("measurement.upload.max_public_event_params", 25, 25, null);
        K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.n0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzo());
            }
        });
        Boolean bool = Boolean.FALSE;
        L = a("measurement.test.boolean_flag", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.o0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzoq.zzg());
            }
        });
        M = a("measurement.test.string_flag", "---", "---", new zzdx() { // from class: com.google.android.gms.measurement.internal.p0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return zzoq.zzf();
            }
        });
        N = a("measurement.test.long_flag", -1L, -1L, new zzdx() { // from class: com.google.android.gms.measurement.internal.q0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zzoq.zzd());
            }
        });
        O = a("measurement.test.int_flag", -2, -2, new zzdx() { // from class: com.google.android.gms.measurement.internal.r0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zzoq.zzc());
            }
        });
        Double valueOf2 = Double.valueOf(-3.0d);
        P = a("measurement.test.double_flag", valueOf2, valueOf2, new zzdx() { // from class: com.google.android.gms.measurement.internal.t0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Double.valueOf(zzoq.zzb());
            }
        });
        Q = a("measurement.experiment.max_ids", 50, 50, new zzdx() { // from class: com.google.android.gms.measurement.internal.u0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznm.zzh());
            }
        });
        R = a("measurement.max_bundles_per_iteration", 100, 100, new zzdx() { // from class: com.google.android.gms.measurement.internal.v0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznm.zzc());
            }
        });
        S = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.w0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzq());
            }
        });
        T = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new zzdx() { // from class: com.google.android.gms.measurement.internal.z0
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Long.valueOf(zznm.zzr());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.a1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzot.zzc());
            }
        });
        V = a("measurement.quality.checksum", bool, bool, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.b1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzny.zze());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.c1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzny.zzd());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.d1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzny.zzf());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.f1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzpi.zzc());
            }
        });
        f8063a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.g1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzok.zzc());
            }
        });
        f8065b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.h1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzon.zzc());
            }
        });
        f8067c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.i1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzpf.zzd());
            }
        });
        f8069d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.j1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzpl.zzc());
            }
        });
        f8071e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.l1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zznv.zzd());
            }
        });
        f8073f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.m1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzoe.zzd());
            }
        });
        f8075g0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.n1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzpc.zzc());
            }
        });
        f8077h0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new zzdx() { // from class: com.google.android.gms.measurement.internal.o1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Integer.valueOf((int) zznp.zzb());
            }
        });
        f8079i0 = a("measurement.client.click_identifier_control.dev", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.q1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzng.zzc());
            }
        });
        f8081j0 = a("measurement.service.click_identifier_control", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.r1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zznj.zzc());
            }
        });
        f8083k0 = a("measurement.service.store_null_safelist", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.s1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzns.zzd());
            }
        });
        f8085l0 = a("measurement.service.store_safelist", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.t1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzns.zze());
            }
        });
        f8087m0 = a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.u1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzl());
            }
        });
        f8089n0 = a("measurement.redaction.config_redacted_fields", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.v1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzf());
            }
        });
        f8091o0 = a("measurement.redaction.upload_redacted_fields", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.x1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzo());
            }
        });
        f8093p0 = a("measurement.redaction.upload_subdomain_override", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.y1
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzp());
            }
        });
        f8095q0 = a("measurement.redaction.device_info", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.a2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzg());
            }
        });
        f8097r0 = a("measurement.redaction.user_id", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.c2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzq());
            }
        });
        f8099s0 = a("measurement.redaction.google_signals", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.d2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzk());
            }
        });
        f8101t0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.e2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzoz.zze());
            }
        });
        f8103u0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, new zzdx() { // from class: com.google.android.gms.measurement.internal.f2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzoz.zzd());
            }
        });
        f8105v0 = a("measurement.redaction.app_instance_id", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.g2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzd());
            }
        });
        f8107w0 = a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.h2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzj());
            }
        });
        f8109x0 = a("measurement.redaction.enhanced_uid", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.i2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzi());
            }
        });
        f8111y0 = a("measurement.redaction.e_tag", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.k2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzh());
            }
        });
        f8113z0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.l2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zze());
            }
        });
        A0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.n2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzm());
            }
        });
        B0 = a("measurement.redaction.scion_payload_generator", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.o2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzow.zzn());
            }
        });
        C0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.p2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzob.zzd());
            }
        });
        D0 = a("measurement.service.clear_global_params_on_uninstall", bool2, bool2, new zzdx() { // from class: com.google.android.gms.measurement.internal.q2
            @Override // com.google.android.gms.measurement.internal.zzdx
            public final Object zza() {
                a3 a3Var = b3.f8066c;
                return Boolean.valueOf(zzoh.zzd());
            }
        });
    }

    static a3 a(String str, Object obj, Object obj2, zzdx zzdxVar) {
        a3 a3Var = new a3(str, obj, obj2, zzdxVar, null);
        f8062a.add(a3Var);
        return a3Var;
    }

    public static Map c(Context context) {
        zzhe zza = zzhe.zza(context.getContentResolver(), zzhp.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.v
            @Override // java.lang.Runnable
            public final void run() {
                zzia.zzd();
            }
        });
        if (zza == null) {
            return Collections.EMPTY_MAP;
        }
        return zza.zzc();
    }
}
