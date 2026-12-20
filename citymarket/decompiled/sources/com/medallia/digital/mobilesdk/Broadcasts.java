package com.medallia.digital.mobilesdk;

import android.content.Intent;

/* loaded from: classes3.dex */
final class Broadcasts {
    protected static final String PROPERTY_ID_CHANGE = "com.medallia.digital.mobilesdk.PROPERTY_ID_CHANGE";
    protected static final String PROPERTY_ID_VALUE = "com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE";
    protected static final String SYNC_USERJOURNEY_ACTION = "com.medallia.digital.mobilesdk.sync_userjourney_action";

    protected static class a {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22828a = "com.medallia.digital.mobilesdk.MedalliaFullFormActivity";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22829b = "com.medallia.digital.mobilesdk.MedalliaModalFormActivity";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22830c = "com.medallia.digital.mobilesdk.form_data";

        /* renamed from: d, reason: collision with root package name */
        protected static final String f22831d = "com.medallia.digital.mobilesdk.is_show_form";

        /* renamed from: e, reason: collision with root package name */
        protected static final String f22832e = "com.medallia.digital.mobilesdk.spinner_delay";

        /* renamed from: f, reason: collision with root package name */
        protected static final String f22833f = "com.medallia.digital.mobilesdk.vuln_enabled";

        /* renamed from: g, reason: collision with root package name */
        protected static final String f22834g = "com.medallia.digital.mobilesdk.FinishInvitationActivity";

        /* renamed from: h, reason: collision with root package name */
        protected static final String f22835h = "com.medallia.digital.mobilesdk.show_invitation_start_time";

        /* renamed from: i, reason: collision with root package name */
        protected static final String f22836i = "com.medallia.digital.mobilesdk.inherit_orientation";

        /* renamed from: j, reason: collision with root package name */
        protected static final String f22837j = "com.medallia.digital.mobilesdk.remove_task";

        /* renamed from: k, reason: collision with root package name */
        protected static final String f22838k = "com.medallia.digital.mobilesdk.form_preview_data";

        /* renamed from: l, reason: collision with root package name */
        protected static final String f22839l = "com.medallia.digital.mobilesdk.form_is_preview_app";

        /* renamed from: m, reason: collision with root package name */
        protected static final String f22840m = "com.medallia.digital.mobilesdk.form_header_palette";

        /* renamed from: n, reason: collision with root package name */
        protected static final String f22841n = "com.medallia.digital.mobilesdk.user_media_capture_conf";

        protected a() {
        }
    }

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22842a = "com.medallia.digital.mobilesdk.custom_intercept_action";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22843b = "com.medallia.digital.mobilesdk.extra_form_preload_timestamp";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22844c = "com.medallia.digital.mobilesdk.extra_engagement_id";

        /* renamed from: d, reason: collision with root package name */
        protected static final String f22845d = "com.medallia.digital.mobilesdk.extra_target_evaluation_timestamp";

        /* renamed from: e, reason: collision with root package name */
        protected static final String f22846e = "com.medallia.digital.mobilesdk.extra_custom_intercept_command";

        /* renamed from: f, reason: collision with root package name */
        protected static final String f22847f = "com.medallia.digital.mobilesdk.extra_engagement_type";

        /* renamed from: g, reason: collision with root package name */
        protected static final String f22848g = "com.medallia.digital.mobilesdk.extra_payload";

        protected enum a {
            TargetEvaluationSuccess
        }

        protected b() {
        }

        protected static void a(a aVar, String str, long j10, long j11, MDEngagementType mDEngagementType, MDCustomInterceptPayload mDCustomInterceptPayload) {
            Intent intent = new Intent(f22842a);
            intent.putExtra(f22846e, aVar);
            intent.putExtra(f22844c, str);
            intent.putExtra(f22843b, j10);
            intent.putExtra(f22845d, j11);
            intent.putExtra(f22847f, mDEngagementType);
            intent.putExtra(f22848g, mDCustomInterceptPayload);
            o4.a(g4.c().b()).a(intent);
        }
    }

    protected static class c {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22851a = "com.medallia.digital.mobilesdk.file_action";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22852b = "com.medallia.digital.mobilesdk.extra_file_path";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22853c = "com.medallia.digital.mobilesdk.extra_IS_DELETED";

        /* renamed from: d, reason: collision with root package name */
        protected static final String f22854d = "com.medallia.digital.mobilesdk.extra_files_command";

        protected enum a {
            fileDeleted
        }

        protected c() {
        }

        protected static void a(a aVar, String str, boolean z10) {
            Intent intent = new Intent(f22851a);
            intent.putExtra(f22854d, aVar);
            intent.putExtra(f22852b, str);
            intent.putExtra(f22853c, z10);
            o4.a(g4.c().b()).a(intent);
        }
    }

    protected static class d {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22857a = "com.medallia.digital.mobilesdk.form_action";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22858b = "com.medallia.digital.mobilesdk.feedback_action";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22859c = "com.medallia.digital.mobilesdk.invitation_action";

        /* renamed from: d, reason: collision with root package name */
        protected static final String f22860d = "com.medallia.digital.mobilesdk.feedback_preview_action";

        /* renamed from: e, reason: collision with root package name */
        protected static final String f22861e = "com.medallia.digital.mobilesdk.extra_option";

        /* renamed from: f, reason: collision with root package name */
        protected static final String f22862f = "com.medallia.digital.mobilesdk.extra_timestamp";

        /* renamed from: g, reason: collision with root package name */
        protected static final String f22863g = "com.medallia.digital.mobilesdk.extra_form_id";

        /* renamed from: h, reason: collision with root package name */
        protected static final String f22864h = "com.medallia.digital.mobilesdk.extra_form_view_type";

        /* renamed from: i, reason: collision with root package name */
        protected static final String f22865i = "com.medallia.digital.mobilesdk.extra_form_locale_set";

        /* renamed from: j, reason: collision with root package name */
        protected static final String f22866j = "com.medallia.digital.mobilesdk.extra_form_locale_display";

        /* renamed from: k, reason: collision with root package name */
        protected static final String f22867k = "com.medallia.digital.mobilesdk.extra_form_trigger_type";

        /* renamed from: l, reason: collision with root package name */
        protected static final String f22868l = "com.medallia.digital.mobilesdk.extra_reason";

        /* renamed from: m, reason: collision with root package name */
        protected static final String f22869m = "com.medallia.digital.mobilesdk.extra_form_url";

        /* renamed from: n, reason: collision with root package name */
        protected static final String f22870n = "com.medallia.digital.mobilesdk.extra_form_time_to_display";

        /* renamed from: o, reason: collision with root package name */
        protected static final String f22871o = "com.medallia.digital.mobilesdk.extra_feedback_payload";

        /* renamed from: p, reason: collision with root package name */
        protected static final String f22872p = "com.medallia.digital.mobilesdk.extra_feedback_id";

        /* renamed from: q, reason: collision with root package name */
        protected static final String f22873q = "com.medallia.digital.mobilesdk.extra_thank_you_prompt_button_display";

        /* renamed from: r, reason: collision with root package name */
        protected static final String f22874r = "com.medallia.digital.mobilesdk.extra_thank_you_prompt_image_display";

        /* renamed from: s, reason: collision with root package name */
        protected static final String f22875s = "com.medallia.digital.mobilesdk.extra_form_header_appearance_set";

        /* renamed from: t, reason: collision with root package name */
        protected static final String f22876t = "com.medallia.digital.mobilesdk.extra_form_header_appearance_display";

        protected enum a {
            formSubmitted,
            formDismissed,
            formClosed,
            formDisplayed,
            formLinkSelected,
            formBlockedUrl,
            feedbackPayload,
            formThankYouPrompt
        }

        protected enum b {
            invitationDisplayed,
            invitationAccepted,
            invitationDeclined,
            invitationDeferred
        }

        protected d() {
        }

        protected static void a(a aVar, String str) {
            Intent intent = new Intent(f22860d);
            intent.putExtra(f22861e, aVar);
            intent.putExtra(f22863g, str);
            g4.c().b().sendBroadcast(intent);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType) {
            a(aVar, str, formTriggerType, null, 0L, null, null, null, null);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, long j10) {
            a(aVar, str, formTriggerType, null, j10, null, null, null, null);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType) {
            a(aVar, str, formTriggerType, formViewType, 0L, null, null, null, null);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, String str2, String str3, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            a(aVar, str, formTriggerType, formViewType, null, j10, str2, str3, null, null, mDAppearanceMode, mDAppearanceMode2);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, String str2, long j10, String str3, String str4, Boolean bool, Boolean bool2, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            Intent intent = new Intent(f22857a);
            intent.putExtra(f22861e, aVar);
            intent.putExtra(f22863g, str);
            intent.putExtra(f22867k, formTriggerType);
            intent.putExtra(f22862f, System.currentTimeMillis());
            intent.putExtra(f22870n, j10);
            intent.putExtra(f22864h, formViewType);
            intent.putExtra(f22865i, str3);
            intent.putExtra(f22866j, str4);
            if (str2 != null) {
                intent.putExtra(f22869m, str2);
            }
            if (aVar == a.formThankYouPrompt) {
                intent.putExtra(f22873q, bool);
                intent.putExtra(f22874r, bool2);
                intent.putExtra(f22875s, mDAppearanceMode);
                intent.putExtra(f22876t, mDAppearanceMode2);
            }
            if (aVar == a.formDisplayed && mDAppearanceMode != null && mDAppearanceMode2 != null) {
                intent.putExtra(f22875s, mDAppearanceMode);
                intent.putExtra(f22876t, mDAppearanceMode2);
            }
            o4.a(g4.c().b()).a(intent);
        }

        public static void a(a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            a(aVar, str, formTriggerType, formViewType, null, 0L, null, null, Boolean.valueOf(z10), Boolean.valueOf(z11), mDAppearanceMode, mDAppearanceMode2);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, String str2) {
            a(aVar, str, formTriggerType, null, str2, 0L, null, null, null, null, null, null);
        }

        protected static void a(a aVar, String str, FormTriggerType formTriggerType, String str2, String str3) {
            Intent intent = new Intent(f22858b);
            intent.putExtra(f22861e, aVar);
            intent.putExtra(f22863g, str);
            intent.putExtra(f22867k, formTriggerType);
            intent.putExtra(f22862f, System.currentTimeMillis());
            intent.putExtra(f22872p, str2);
            intent.putExtra(f22871o, str3);
            o4.a(g4.c().b()).a(intent);
        }
    }

    protected static class e {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22891a = "com.medallia.digital.mobilesdk.intercept_action";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22892b = "com.medallia.digital.mobilesdk.extra_timestamp";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22893c = "com.medallia.digital.mobilesdk.extra_id";

        /* renamed from: d, reason: collision with root package name */
        protected static final String f22894d = "com.medallia.digital.mobilesdk.extra_reason";

        /* renamed from: e, reason: collision with root package name */
        protected static final String f22895e = "com.medallia.digital.mobilesdk.extra_intercept_command";

        /* renamed from: f, reason: collision with root package name */
        protected static final String f22896f = "com.medallia.digital.mobilesdk.extra_engagement_type";

        /* renamed from: g, reason: collision with root package name */
        protected static final String f22897g = "com.medallia.digital.mobilesdk.extra_invite_type";

        /* renamed from: h, reason: collision with root package name */
        protected static final String f22898h = "com.medallia.digital.mobilesdk.extra_intercept_appearance_set";

        /* renamed from: i, reason: collision with root package name */
        protected static final String f22899i = "com.medallia.digital.mobilesdk.extra_intercept_appearance_display";

        protected enum a {
            interceptDisplayed,
            interceptAccepted,
            interceptDeclined,
            interceptDeferred,
            interceptClosed,
            interceptTriggered
        }

        protected e() {
        }

        public static void a(a aVar, String str) {
            a(aVar, str, null, null, null, null, null);
        }

        public static void a(a aVar, String str, String str2, MDEngagementType mDEngagementType, c3 c3Var) {
            a(aVar, str, str2, mDEngagementType, c3Var, null, null);
        }

        protected static void a(a aVar, String str, String str2, MDEngagementType mDEngagementType, c3 c3Var, MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
            Intent intent = new Intent(f22891a);
            intent.putExtra(f22895e, aVar);
            intent.putExtra(f22893c, str);
            intent.putExtra(f22892b, System.currentTimeMillis());
            intent.putExtra(f22896f, mDEngagementType);
            intent.putExtra(f22897g, str2);
            if (c3Var != null) {
                intent.putExtra(f22894d, c3Var);
            }
            if (aVar == a.interceptDisplayed && mDAppearanceMode != null && mDAppearanceMode2 != null) {
                intent.putExtra(f22898h, mDAppearanceMode);
                intent.putExtra(f22899i, mDAppearanceMode2);
            }
            o4.a(g4.c().b()).a(intent);
        }
    }

    protected static class f {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22907a = "com.medallia.digital.mobilesdk.localization_action";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22908b = "com.medallia.digital.mobilesdk.extra_error";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22909c = "com.medallia.digital.mobilesdk.extra_success";

        protected f() {
        }

        protected static void a() {
            Intent intent = new Intent(f22907a);
            intent.putExtra(f22909c, "");
            o4.a(g4.c().b()).a(intent);
        }

        protected static void a(MDExternalError mDExternalError) {
            Intent intent = new Intent(f22907a);
            intent.putExtra(f22908b, mDExternalError);
            o4.a(g4.c().b()).a(intent);
        }

        protected static void a(String str) {
            Intent intent = new Intent(f22907a);
            intent.putExtra(f22909c, str);
            o4.a(g4.c().b()).a(intent);
        }
    }

    protected static class g {

        /* renamed from: a, reason: collision with root package name */
        protected static final String f22910a = "com.medallia.digital.mobilesdk.SESSION_STARTED";

        /* renamed from: b, reason: collision with root package name */
        protected static final String f22911b = "com.medallia.digital.mobilesdk.SESSION_NUMBER_VALUE";

        /* renamed from: c, reason: collision with root package name */
        protected static final String f22912c = "com.medallia.digital.mobilesdk.SESSION_ID_VALUE";

        protected g() {
        }
    }

    Broadcasts() {
    }
}
