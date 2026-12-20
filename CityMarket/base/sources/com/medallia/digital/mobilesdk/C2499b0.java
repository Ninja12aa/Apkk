package com.medallia.digital.mobilesdk;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2499b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f24536a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f24537b = "medallia_df_session_id";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String f24538c = "com.google.firebase.crashlytics.FirebaseCrashlytics";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b0$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            try {
                Object objInvoke = FirebaseCrashlytics.class.getMethod("getInstance", null).invoke(null, null);
                if (objInvoke == null) {
                    J1.b("Crashlytics instance was null. Skipping medallia_df_session_id custom key injection");
                    return;
                }
                J1.b("Trying to inject custom key: medallia_df_session_id with value: " + sessionId);
                FirebaseCrashlytics.class.getMethod("setCustomKey", String.class, String.class).invoke(objInvoke, C2499b0.f24537b, sessionId);
                J1.b("Successfully injected custom key: medallia_df_session_id with value: " + sessionId);
            } catch (ClassNotFoundException unused) {
                J1.b("Crashlytics was not detected. Skipping medallia_df_session_id custom key injection");
            } catch (Exception e10) {
                J1.b(B.l.k("medallia_df_session_id custom key injection failed. Error message: ", e10.getMessage()));
            }
        }
    }

    public static final void a(@NotNull String str) {
        f24536a.a(str);
    }
}
