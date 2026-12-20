package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class Broadcasts {
    protected static final String PROPERTY_ID_CHANGE = "com.medallia.digital.mobilesdk.PROPERTY_ID_CHANGE";
    protected static final String PROPERTY_ID_VALUE = "com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23228a = "com.medallia.digital.mobilesdk.MedalliaFullFormActivity";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23229b = "com.medallia.digital.mobilesdk.MedalliaModalFormActivity";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23230c = "com.medallia.digital.mobilesdk.form_data";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23231d = "com.medallia.digital.mobilesdk.form_id";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final String f23232e = "com.medallia.digital.mobilesdk.is_show_form";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final String f23233f = "com.medallia.digital.mobilesdk.is_form_available";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected static final String f23234g = "com.medallia.digital.mobilesdk.spinner_delay";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected static final String f23235h = "com.medallia.digital.mobilesdk.vuln_enabled";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected static final String f23236i = "com.medallia.digital.mobilesdk.FinishInvitationActivity";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected static final String f23237j = "com.medallia.digital.mobilesdk.show_invitation_start_time";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected static final String f23238k = "com.medallia.digital.mobilesdk.inherit_orientation";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected static final String f23239l = "com.medallia.digital.mobilesdk.remove_task";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected static final String f23240m = "com.medallia.digital.mobilesdk.form_preview_data";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected static final String f23241n = "com.medallia.digital.mobilesdk.form_is_preview_app";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected static final String f23242o = "com.medallia.digital.mobilesdk.form_header_palette";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected static final String f23243p = "com.medallia.digital.mobilesdk.user_media_capture_conf";
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23244a = "com.medallia.digital.mobilesdk.custom_form_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23245b = "com.medallia.digital.mobilesdk.extra_option";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23246c = "com.medallia.digital.mobilesdk.extra_timestamp";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23247d = "com.medallia.digital.mobilesdk.extra_form_trigger_type";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final String f23248e = "com.medallia.digital.mobilesdk.extra_form_id";

        public enum a {
            customFormTrigger
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType) {
            Intent intent = new Intent(f23244a);
            intent.putExtra(f23245b, aVar);
            intent.putExtra(f23246c, System.currentTimeMillis());
            intent.putExtra(f23247d, formTriggerType);
            intent.putExtra(f23248e, str);
            if (S1.c().b() != null && S1.c().b().getPackageName() != null) {
                intent.setPackage(S1.c().b().getPackageName());
            }
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23251a = "com.medallia.digital.mobilesdk.custom_intercept_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23252b = "com.medallia.digital.mobilesdk.extra_form_preload_timestamp";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23253c = "com.medallia.digital.mobilesdk.extra_engagement_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23254d = "com.medallia.digital.mobilesdk.extra_target_evaluation_timestamp";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final String f23255e = "com.medallia.digital.mobilesdk.extra_custom_intercept_command";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final String f23256f = "com.medallia.digital.mobilesdk.extra_engagement_type";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected static final String f23257g = "com.medallia.digital.mobilesdk.extra_payload";

        public enum a {
            TargetEvaluationSuccess
        }

        public static void a(a aVar, String str, long j10, long j11, MDEngagementType mDEngagementType, MDCustomInterceptPayload mDCustomInterceptPayload) {
            Intent intent = new Intent(f23251a);
            intent.putExtra(f23255e, aVar);
            intent.putExtra(f23253c, str);
            intent.putExtra(f23252b, j10);
            intent.putExtra(f23254d, j11);
            intent.putExtra(f23256f, mDEngagementType);
            intent.putExtra(f23257g, mDCustomInterceptPayload);
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23260a = "com.medallia.digital.mobilesdk.file_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23261b = "com.medallia.digital.mobilesdk.extra_file_path";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23262c = "com.medallia.digital.mobilesdk.extra_IS_DELETED";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23263d = "com.medallia.digital.mobilesdk.extra_files_command";

        public enum a {
            fileDeleted
        }

        public static void a(a aVar, String str, boolean z10) {
            Intent intent = new Intent(f23260a);
            intent.putExtra(f23263d, aVar);
            intent.putExtra(f23261b, str);
            intent.putExtra(f23262c, z10);
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23266a = "com.medallia.digital.mobilesdk.form_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23267b = "com.medallia.digital.mobilesdk.feedback_action";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23268c = "com.medallia.digital.mobilesdk.invitation_action";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23269d = "com.medallia.digital.mobilesdk.feedback_preview_action";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final String f23270e = "com.medallia.digital.mobilesdk.extra_option";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final String f23271f = "com.medallia.digital.mobilesdk.extra_timestamp";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected static final String f23272g = "com.medallia.digital.mobilesdk.extra_form_id";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected static final String f23273h = "com.medallia.digital.mobilesdk.extra_form_view_type";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected static final String f23274i = "com.medallia.digital.mobilesdk.extra_form_locale_set";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected static final String f23275j = "com.medallia.digital.mobilesdk.extra_form_locale_display";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected static final String f23276k = "com.medallia.digital.mobilesdk.extra_form_trigger_type";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected static final String f23277l = "com.medallia.digital.mobilesdk.extra_reason";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected static final String f23278m = "com.medallia.digital.mobilesdk.extra_form_url";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected static final String f23279n = "com.medallia.digital.mobilesdk.extra_form_time_to_display";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected static final String f23280o = "com.medallia.digital.mobilesdk.extra_feedback_payload";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected static final String f23281p = "com.medallia.digital.mobilesdk.extra_feedback_id";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected static final String f23282q = "com.medallia.digital.mobilesdk.extra_thank_you_prompt_button_display";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        protected static final String f23283r = "com.medallia.digital.mobilesdk.extra_thank_you_prompt_image_display";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        protected static final String f23284s = "com.medallia.digital.mobilesdk.extra_form_header_appearance_set";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected static final String f23285t = "com.medallia.digital.mobilesdk.extra_form_header_appearance_display";

        public enum a {
            codeFormReady,
            formSubmitted,
            formDismissed,
            formClosed,
            formDisplayed,
            formLinkSelected,
            formBlockedUrl,
            feedbackPayload,
            formThankYouPrompt
        }

        public enum b {
            invitationDisplayed,
            invitationAccepted,
            invitationDeclined,
            invitationDeferred
        }

        public static void a(a aVar, String str) {
            Intent intent = new Intent(f23269d);
            intent.putExtra(f23270e, aVar);
            intent.putExtra(f23272g, str);
            if (S1.c().b() != null && S1.c().b().getPackageName() != null) {
                intent.setPackage(S1.c().b().getPackageName());
            }
            Context contextB = S1.c().b();
            if (contextB != null) {
                contextB.sendBroadcast(intent);
            }
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType) {
            a(aVar, str, formTriggerType, null, 0L, null, null, null, null);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, long j10) {
            a(aVar, str, formTriggerType, null, j10, null, null, null, null);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType) {
            a(aVar, str, formTriggerType, formViewType, 0L, null, null, null, null);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, String str2, String str3, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            a(aVar, str, formTriggerType, formViewType, null, j10, str2, str3, null, null, mDAppearanceMode, mDAppearanceMode2);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, String str2, long j10, String str3, String str4, Boolean bool, Boolean bool2, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            Intent intent = new Intent(f23266a);
            intent.putExtra(f23270e, aVar);
            intent.putExtra(f23272g, str);
            intent.putExtra(f23276k, formTriggerType);
            intent.putExtra(f23271f, System.currentTimeMillis());
            intent.putExtra(f23279n, j10);
            intent.putExtra(f23273h, formViewType);
            intent.putExtra(f23274i, str3);
            intent.putExtra(f23275j, str4);
            if (str2 != null) {
                intent.putExtra(f23278m, str2);
            }
            if (aVar == a.formThankYouPrompt) {
                intent.putExtra(f23282q, bool);
                intent.putExtra(f23283r, bool2);
                intent.putExtra(f23284s, mDAppearanceMode);
                intent.putExtra(f23285t, mDAppearanceMode2);
            }
            if (aVar == a.formDisplayed && mDAppearanceMode != null && mDAppearanceMode2 != null) {
                intent.putExtra(f23284s, mDAppearanceMode);
                intent.putExtra(f23285t, mDAppearanceMode2);
            }
            Broadcasts.sendBroadcast(intent);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            a(aVar, str, formTriggerType, formViewType, null, 0L, null, null, Boolean.valueOf(z10), Boolean.valueOf(z11), mDAppearanceMode, mDAppearanceMode2);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, String str2) {
            a(aVar, str, formTriggerType, null, str2, 0L, null, null, null, null, null, null);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, String str2, String str3) {
            Intent intent = new Intent(f23267b);
            intent.putExtra(f23270e, aVar);
            intent.putExtra(f23272g, str);
            intent.putExtra(f23276k, formTriggerType);
            intent.putExtra(f23271f, System.currentTimeMillis());
            intent.putExtra(f23281p, str2);
            intent.putExtra(f23280o, str3);
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23301a = "com.medallia.digital.mobilesdk.intercept_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23302b = "com.medallia.digital.mobilesdk.extra_timestamp";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23303c = "com.medallia.digital.mobilesdk.extra_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final String f23304d = "com.medallia.digital.mobilesdk.extra_reason";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final String f23305e = "com.medallia.digital.mobilesdk.extra_intercept_command";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final String f23306f = "com.medallia.digital.mobilesdk.extra_engagement_type";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected static final String f23307g = "com.medallia.digital.mobilesdk.extra_invite_type";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected static final String f23308h = "com.medallia.digital.mobilesdk.extra_intercept_appearance_set";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected static final String f23309i = "com.medallia.digital.mobilesdk.extra_intercept_appearance_display";

        public enum a {
            interceptDisplayed,
            interceptAccepted,
            interceptDeclined,
            interceptDeferred,
            interceptClosed,
            interceptTriggered
        }

        public static void a(a aVar, String str) {
            a(aVar, str, null, null, null, null, null);
        }

        public static void a(a aVar, String str, String str2, MDEngagementType mDEngagementType, C2566m1 c2566m1) {
            a(aVar, str, str2, mDEngagementType, c2566m1, null, null);
        }

        public static void a(a aVar, String str, String str2, MDEngagementType mDEngagementType, C2566m1 c2566m1, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            Intent intent = new Intent(f23301a);
            intent.putExtra(f23305e, aVar);
            intent.putExtra(f23303c, str);
            intent.putExtra(f23302b, System.currentTimeMillis());
            intent.putExtra(f23306f, mDEngagementType);
            intent.putExtra(f23307g, str2);
            if (c2566m1 != null) {
                intent.putExtra(f23304d, c2566m1);
            }
            if (aVar == a.interceptDisplayed && mDAppearanceMode != null && mDAppearanceMode2 != null) {
                intent.putExtra(f23308h, mDAppearanceMode);
                intent.putExtra(f23309i, mDAppearanceMode2);
            }
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23317a = "com.medallia.digital.mobilesdk.localization_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23318b = "com.medallia.digital.mobilesdk.extra_error";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23319c = "com.medallia.digital.mobilesdk.extra_success";

        public static void a() {
            Intent intent = new Intent(f23317a);
            intent.putExtra(f23319c, "");
            Broadcasts.sendBroadcast(intent);
        }

        public static void a(MDExternalError mDExternalError) {
            Intent intent = new Intent(f23317a);
            intent.putExtra(f23318b, mDExternalError);
            Broadcasts.sendBroadcast(intent);
        }

        public static void a(String str) {
            Intent intent = new Intent(f23317a);
            intent.putExtra(f23319c, str);
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23320a = "com.medallia.digital.mobilesdk.SESSION_STARTED";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23321b = "com.medallia.digital.mobilesdk.SESSION_NUMBER_VALUE";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23322c = "com.medallia.digital.mobilesdk.SESSION_ID_VALUE";
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23323a = "com.medallia.digital.mobilesdk.sync_userjourney_action";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23324b = "com.medallia.digital.mobilesdk.extra_trigger";

        public enum a {
            submitFeedback,
            invitationDisplayed,
            promptDisplayed,
            promptAccepted,
            formDisplayed
        }

        public static void a(a aVar) {
            Intent intent = new Intent(f23323a);
            intent.putExtra(f23324b, aVar.toString());
            Broadcasts.sendBroadcast(intent);
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23331a = "com.medallia.digital.mobilesdk.EvaluateReceiverFilter";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23332b = "com.medallia.digital.mobilesdk.EvaluateReceiverInitiator";
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final String f23333a = "com.medallia.digital.mobilesdk.extra_touch_event_command";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final String f23334b = "com.medallia.digital.mobilesdk.extra_motion_event_action";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final String f23335c = "com.medallia.digital.mobilesdk.touch_event_action";

        public enum a {
            TouchEvent
        }

        public static void a(a aVar, int i10) {
            Intent intent = new Intent(f23335c);
            intent.putExtra(f23333a, aVar);
            intent.putExtra(f23334b, i10);
            Broadcasts.sendBroadcast(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendBroadcast(Intent intent) {
        C2543i2 c2543i2A = C2543i2.a(S1.c().b());
        if (c2543i2A != null) {
            c2543i2A.a(intent);
        }
    }
}
