package com.usdk.android;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class UsdkUsageCounter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f26120a = a0.f26128b;

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$10, reason: invalid class name */
    class AnonymousClass10 extends TypeToken<List<LocalBioAuthEvent>> {
        public AnonymousClass10() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$11, reason: invalid class name */
    class AnonymousClass11 extends TypeToken<List<InitEvent>> {
        public AnonymousClass11() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$12, reason: invalid class name */
    class AnonymousClass12 extends TypeToken<List<AuthenticateEvent>> {
        public AnonymousClass12() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$13, reason: invalid class name */
    class AnonymousClass13 extends TypeToken<List<CreateTransactionEvent>> {
        public AnonymousClass13() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$14, reason: invalid class name */
    class AnonymousClass14 extends TypeToken<List<GetAuthenticationRequestParametersEvent>> {
        public AnonymousClass14() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$15, reason: invalid class name */
    class AnonymousClass15 extends TypeToken<List<DoChallengeEvent>> {
        public AnonymousClass15() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$16, reason: invalid class name */
    class AnonymousClass16 extends TypeToken<List<CloseEvent>> {
        public AnonymousClass16() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$17, reason: invalid class name */
    class AnonymousClass17 extends TypeToken<List<DeviceCookieEvent>> {
        public AnonymousClass17() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$18, reason: invalid class name */
    class AnonymousClass18 extends TypeToken<List<DeviceCookieEvent>> {
        public AnonymousClass18() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$19, reason: invalid class name */
    class AnonymousClass19 extends TypeToken<List<BehavioralMetricsEvent>> {
        public AnonymousClass19() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$2, reason: invalid class name */
    class AnonymousClass2 extends TypeToken<List<AuthenticateEvent>> {
        public AnonymousClass2() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$20, reason: invalid class name */
    class AnonymousClass20 extends TypeToken<List<LocalBioAuthEvent>> {
        public AnonymousClass20() {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.UsdkUsageCounter$6, reason: invalid class name */
    class AnonymousClass6 extends TypeToken<List<CloseEvent>> {
        public AnonymousClass6() {
        }
    }

    public static class AuthenticateEvent {
        private String directoryServerID;
        private String transID;
        private long ts;

        public AuthenticateEvent(long j10, String str, String str2) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.directoryServerID = str;
            this.transID = str2;
        }
    }

    public static class BehavioralMetricsEvent {
        private String acsRefNumber;
        private String fieldID;
        private String issuerID;
        private String transID;
        private long ts;

        public BehavioralMetricsEvent(long j10, String str, String str2, String str3, String str4) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
            this.issuerID = str2;
            this.acsRefNumber = str3;
            this.fieldID = str4;
        }
    }

    public static class CloseEvent {
        private String transID;
        private long ts;

        public CloseEvent(long j10, String str) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
        }
    }

    public static class CreateTransactionEvent {
        private String directoryServerID;
        private String messageVersion;
        private String transID;
        private long ts;

        public CreateTransactionEvent(long j10, String str, String str2, String str3) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.directoryServerID = str;
            this.messageVersion = str2;
            this.transID = str3;
        }
    }

    public static class DeviceCookieEvent {
        private String acsRefNumber;
        private String issuerID;
        private String transID;
        private long ts;

        public DeviceCookieEvent(long j10, String str, String str2, String str3) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
            this.issuerID = str2;
            this.acsRefNumber = str3;
        }
    }

    public static class DoChallengeEvent {
        private String acsRefNumber;
        private String acsTransactionID;
        private String acsURL;
        private String threeDSServerTransactionID;
        private String transID;
        private long ts;

        public DoChallengeEvent(long j10, String str, String str2, String str3, String str4, String str5) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
            this.acsRefNumber = str2;
            this.acsTransactionID = str3;
            this.threeDSServerTransactionID = str4;
            this.acsURL = str5;
        }
    }

    public static class GetAuthenticationRequestParametersEvent {
        private String transID;
        private long ts;

        public GetAuthenticationRequestParametersEvent(long j10, String str) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
        }
    }

    public static class InitEvent {
        private String locale;
        private long ts;

        public InitEvent(long j10, String str) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.locale = str;
        }
    }

    public static class LocalBioAuthEvent {
        private String acsRefNumber;
        private String issuerID;
        private String reason;
        private String result;
        private String transID;
        private long ts;

        public LocalBioAuthEvent(long j10, String str, String str2, String str3, String str4, String str5) {
            this.ts = TimeUnit.MILLISECONDS.toSeconds(j10);
            this.transID = str;
            this.issuerID = str2;
            this.acsRefNumber = str3;
            this.result = str4;
            this.reason = str5;
        }
    }

    public static void a(Context context, String str, Object obj, TypeToken typeToken) {
        String str2 = a0.f26127a;
        String string = context.getSharedPreferences(str2, 0).getString(str, null);
        Gson gson = f26120a;
        List arrayList = string == null ? new ArrayList() : (List) gson.fromJson(string, typeToken.getType());
        arrayList.add(obj);
        context.getSharedPreferences(str2, 0).edit().putString(str, gson.toJson(arrayList)).apply();
    }
}
