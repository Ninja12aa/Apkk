package com.genexus.android.core.externalobjects;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.WindowManager;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.externalapi.h;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class InteropAPI extends com.genexus.android.core.externalapi.h {
    private static final int APPLICATION_STATE_ACTIVE = 0;
    private static final int APPLICATION_STATE_BACKGROUND = 2;
    private static final n9.h KNOWN_SETTINGS_URLS$delegate;
    private static final String METHOD_CAN_OPEN = "CanOpen";
    private static final String METHOD_CLEAR_CACHE = "ClearCache";
    private static final String METHOD_CONFIRM = "Confirm";
    private static final String METHOD_FORMAT = "Format";
    private static final String METHOD_GET_APPLICATION_STATE = "ApplicationState";
    private static final String METHOD_IS_ONLINE = "IsOnline";
    private static final String METHOD_OPEN = "Open";
    private static final String METHOD_OPEN_IN_BROWSER = "OpenInBrowser";
    private static final String METHOD_OPEN_SETTINGS = "OpenSettings";
    private static final String METHOD_OPEN_SETTINGS_URL = "OpenSettingsUrl";
    private static final String METHOD_PLACE_CALL = "PlaceCall";
    private static final String METHOD_PLAY_AUDIO = "PlayAudio";
    private static final String METHOD_PLAY_VIDEO = "PlayVideo";
    private static final String METHOD_SEND_EMAIL = "SendEmail";
    private static final String METHOD_SEND_EMAIL_ADVANCED = "SendEmailAdvanced";
    private static final String METHOD_SEND_MESSAGE = "SendMessage";
    private static final String METHOD_SEND_SMS = "SendSms";
    private static final String METHOD_SET_BADGE_NUMBER = "SetBadgeNumber";
    private static final String METHOD_SLEEP = "Sleep";
    private static final String METHOD_TO_STRING = "ToString";
    public static final String OBJECT_NAME = "GeneXus.SD.Interop";
    private static final String PARAMETER_MESSAGE_LOG = "status";
    private static final String PARAMETER_MESSAGE_TOAST = "nowait";
    private static final int PLAY_AUDIO_CODE = 82852;
    private static final int PLAY_VIDEO_CODE = 82853;
    private static final String PROPERTY_SCREEN_BRIGHTNESS = "ScreenBrightness";
    private static final com.genexus.android.core.externalapi.m interopActionFailureResult;
    private final h.d canOpen;
    private final h.d clearCache;
    private final c confirm;
    private final h.d format;
    private final h.d getApplicationState;
    private final h.d getScreenBrightness;
    private final h.d isOnline;
    private final h.d message;
    private final h.d methodToString;
    private final h.d open;
    private final d openInBrowser;
    private final h.d openSettings;
    private final h.d openSettingsUrl;
    private final h.d placeCall;
    private final e playAudio;
    private final f playVideo;
    private final h.d sendEmail;
    private final h.d sendEmailAdvanced;
    private final h.d sendMessage;
    private final h.d sendSMS;
    private final h.d setBadgeNumber;
    private final h.d setScreenBrightness;
    private final g showError;
    private final h.d sleep;
    public static final b Companion = new b(null);
    private static final String[] IGNORED_METHODS = {"IOSSetBadgeNumber", "IOSSetBadgeTextToTabIndex", "IOSSetSelectedTabIndex"};
    private static final String METHOD_MESSAGE = "Msg";
    private static final String METHOD_SHOW_ERROR = "ShowError";
    private static final String[] DO_NOT_CLEAR_ERROR_CODE_METHODS = {METHOD_MESSAGE, METHOD_SHOW_ERROR};

    static final class a extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final a f7177b = new a();

        a() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map b() {
            return InteropAPI.Companion.k();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] g(String str) {
            return (String[]) h(str).toArray(new String[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List h(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    aa.k.e(string, "value");
                    arrayList.add(string);
                }
            } catch (JSONException unused) {
                u3.g0.f34465j.c("Cannot convert " + str + " to json array");
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Intent i(Context context, String str) {
            boolean G;
            if (!x3.v.d(str)) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            if (x3.v.h(str, "file://")) {
                String substring = str.substring(7);
                aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
                File file = new File(substring);
                String guessContentTypeFromName = URLConnection.guessContentTypeFromName(file.getName());
                if (o2.a.a(context, file)) {
                    intent.setDataAndType(o2.a.d(context, file), guessContentTypeFromName);
                    o2.a.e(context, intent);
                } else {
                    intent.setDataAndType(Uri.fromFile(file), guessContentTypeFromName);
                }
            } else {
                G = ha.r.G(str, ":", false, 2, null);
                if (!G) {
                    str = "http://" + str;
                }
                intent.setData(Uri.parse(str));
            }
            return intent;
        }

        private final Map j() {
            return (Map) InteropAPI.KNOWN_SETTINGS_URLS$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map k() {
            Map f10;
            f10 = o9.f0.f(n9.q.a("Bluetooth", "android.settings.BLUETOOTH_SETTINGS"), n9.q.a("Wifi", "android.settings.WIFI_SETTINGS"), n9.q.a("Sound", "android.settings.SOUND_SETTINGS"), n9.q.a("Display", "android.settings.DISPLAY_SETTINGS"), n9.q.a("AirplaneMode", "android.settings.AIRPLANE_MODE_SETTINGS"), n9.q.a(HttpHeaders.LOCATION, "android.settings.LOCATION_SOURCE_SETTINGS"), n9.q.a("Network", "android.settings.NETWORK_OPERATOR_SETTINGS"));
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 26) {
                f10.put("Notifications", "android.settings.APP_NOTIFICATION_SETTINGS");
            }
            if (i10 >= 31) {
                f10.put("Media", "android.settings.REQUEST_MANAGE_MEDIA");
            }
            return f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Intent l(Context context, String str, String str2) {
            Intent intent = aa.k.a(str, "General") ? new Intent("android.settings.SETTINGS") : null;
            if (aa.k.a(str, "Application")) {
                intent = new Intent();
                int i10 = Build.VERSION.SDK_INT;
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                if (i10 < 26) {
                    intent.putExtra("app_package", context.getPackageName());
                    intent.putExtra("app_uid", context.getApplicationInfo().uid);
                } else if (!aa.k.a(str2, "Notifications") || i10 < 26) {
                    intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                } else {
                    intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                }
            }
            if (str2 != null && str2.length() != 0 && j().containsKey(str2) && intent != null) {
                intent.setAction((String) j().get(str2));
            }
            return intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Intent m(Context context, String str) {
            Intent intent = new Intent();
            intent.setAction(str);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                return intent;
            }
            return null;
        }
    }

    public static final class c implements h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x2.m f7178a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InteropAPI f7179b;

        c(x2.m mVar, InteropAPI interopAPI) {
            this.f7178a = mVar;
            this.f7179b = interopAPI;
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return i11 == 0 ? new com.genexus.android.core.externalapi.m(x2.i.SUCCESS_CONTINUE, Boolean.FALSE, 2, "") : com.genexus.android.core.externalapi.m.f7135e.i(Boolean.TRUE);
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
            u5.f(this.f7178a, this.f7179b.getActivity(), (String) hVar.get(0), hVar.size() >= 2 ? (String) hVar.get(1) : null, hVar.size() >= 3 ? (String) hVar.get(2) : null);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    public static final class d implements h.e {

        /* renamed from: a, reason: collision with root package name */
        private String f7180a;

        d() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            ComponentCallbacks2 activity = InteropAPI.this.getActivity();
            aa.k.d(activity, "null cannot be cast to non-null type com.genexus.android.core.activities.IGxActivity");
            WebBrowserAPI.fireOnCloseEvent((com.genexus.android.core.activities.z) activity, this.f7180a);
            this.f7180a = null;
            return com.genexus.android.core.externalapi.m.f7136f;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            this.f7180a = String.valueOf(list != null ? list.get(0) : null);
            com.genexus.android.core.externalapi.m callOpenMethod = WebBrowserAPI.callOpenMethod(InteropAPI.this.getContext(), this.f7180a);
            aa.k.e(callOpenMethod, "callOpenMethod(context, lastUrl)");
            return callOpenMethod;
        }
    }

    public static final class e implements h.e {
        e() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return com.genexus.android.core.externalapi.m.f7136f;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            aa.k.f(list, "parameters");
            InteropAPI.this.startActivityForResult(com.genexus.android.core.activities.d0.p(InteropAPI.this.getContext(), list.get(0).toString()), InteropAPI.PLAY_AUDIO_CODE);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    public static final class f implements h.e {
        f() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return com.genexus.android.core.externalapi.m.f7136f;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            aa.k.f(list, "parameters");
            InteropAPI.this.startActivityForResult(com.genexus.android.core.activities.d0.q(InteropAPI.this.getContext(), list.get(0).toString()), InteropAPI.PLAY_VIDEO_CODE);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    public static final class g implements h.e {

        /* renamed from: a, reason: collision with root package name */
        private int f7184a = 1;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ x2.m f7186c;

        g(x2.m mVar) {
            this.f7186c = mVar;
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return com.genexus.android.core.externalapi.m.f7135e.i(Integer.valueOf(this.f7184a));
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        
            if (r3 == null) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            r0 = ha.p.h(r0);
         */
        @Override // com.genexus.android.core.externalapi.h.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public com.genexus.android.core.externalapi.m invoke(List list) {
            String b10;
            r3.b t10;
            Integer h10;
            x2.m action = InteropAPI.this.getAction();
            if (action != null && (t10 = action.t()) != null) {
                Object a10 = t10.a("&Err");
                int intValue = (a10 == null || (r0 = a10.toString()) == null || h10 == null) ? 1 : h10.intValue();
                this.f7184a = intValue;
                if (intValue == 0 || intValue == 2) {
                    return com.genexus.android.core.externalapi.m.f7135e.i(Integer.valueOf(intValue));
                }
                Object a11 = t10.a("&ErrMsg");
                b10 = a11 != null ? a11.toString() : null;
            }
            b10 = u3.g0.f34463h.b("GXM_ThereWasAnErrorExecutingAction");
            u5.g(this.f7186c, InteropAPI.this.getActivity(), b10);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    static {
        n9.h a10;
        a10 = n9.j.a(a.f7177b);
        KNOWN_SETTINGS_URLS$delegate = a10;
        interopActionFailureResult = com.genexus.android.core.externalapi.m.f7135e.a(f5.f7247a);
    }

    public InteropAPI(final x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.v2
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m57sendMessage$lambda0;
                m57sendMessage$lambda0 = InteropAPI.m57sendMessage$lambda0(InteropAPI.this, list);
                return m57sendMessage$lambda0;
            }
        };
        this.sendMessage = dVar;
        f fVar = new f();
        this.playVideo = fVar;
        e eVar = new e();
        this.playAudio = eVar;
        h.d dVar2 = new h.d() { // from class: com.genexus.android.core.externalobjects.w2
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m54placeCall$lambda1;
                m54placeCall$lambda1 = InteropAPI.m54placeCall$lambda1(InteropAPI.this, list);
                return m54placeCall$lambda1;
            }
        };
        this.placeCall = dVar2;
        h.d dVar3 = new h.d() { // from class: com.genexus.android.core.externalobjects.x2
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m56sendEmailAdvanced$lambda2;
                m56sendEmailAdvanced$lambda2 = InteropAPI.m56sendEmailAdvanced$lambda2(InteropAPI.this, list);
                return m56sendEmailAdvanced$lambda2;
            }
        };
        this.sendEmailAdvanced = dVar3;
        h.d dVar4 = new h.d() { // from class: com.genexus.android.core.externalobjects.y2
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m55sendEmail$lambda3;
                m55sendEmail$lambda3 = InteropAPI.m55sendEmail$lambda3(InteropAPI.this, list);
                return m55sendEmail$lambda3;
            }
        };
        this.sendEmail = dVar4;
        h.d dVar5 = new h.d() { // from class: com.genexus.android.core.externalobjects.z2
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m58sendSMS$lambda4;
                m58sendSMS$lambda4 = InteropAPI.m58sendSMS$lambda4(InteropAPI.this, list);
                return m58sendSMS$lambda4;
            }
        };
        this.sendSMS = dVar5;
        h.d dVar6 = new h.d() { // from class: com.genexus.android.core.externalobjects.a3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m49message$lambda5;
                m49message$lambda5 = InteropAPI.m49message$lambda5(x2.m.this, this, list);
                return m49message$lambda5;
            }
        };
        this.message = dVar6;
        c cVar = new c(mVar, this);
        this.confirm = cVar;
        h.d dVar7 = new h.d() { // from class: com.genexus.android.core.externalobjects.b3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m51open$lambda6;
                m51open$lambda6 = InteropAPI.m51open$lambda6(InteropAPI.this, list);
                return m51open$lambda6;
            }
        };
        this.open = dVar7;
        h.d dVar8 = new h.d() { // from class: com.genexus.android.core.externalobjects.c3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m52openSettings$lambda7;
                m52openSettings$lambda7 = InteropAPI.m52openSettings$lambda7(InteropAPI.this, list);
                return m52openSettings$lambda7;
            }
        };
        this.openSettings = dVar8;
        h.d dVar9 = new h.d() { // from class: com.genexus.android.core.externalobjects.d3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m53openSettingsUrl$lambda8;
                m53openSettingsUrl$lambda8 = InteropAPI.m53openSettingsUrl$lambda8(InteropAPI.this, list);
                return m53openSettingsUrl$lambda8;
            }
        };
        this.openSettingsUrl = dVar9;
        d dVar10 = new d();
        this.openInBrowser = dVar10;
        h.d dVar11 = new h.d() { // from class: com.genexus.android.core.externalobjects.e3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m43canOpen$lambda9;
                m43canOpen$lambda9 = InteropAPI.m43canOpen$lambda9(InteropAPI.this, list);
                return m43canOpen$lambda9;
            }
        };
        this.canOpen = dVar11;
        h.d dVar12 = new h.d() { // from class: com.genexus.android.core.externalobjects.g3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m44clearCache$lambda10;
                m44clearCache$lambda10 = InteropAPI.m44clearCache$lambda10(list);
                return m44clearCache$lambda10;
            }
        };
        this.clearCache = dVar12;
        h.d dVar13 = new h.d() { // from class: com.genexus.android.core.externalobjects.h3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m48isOnline$lambda11;
                m48isOnline$lambda11 = InteropAPI.m48isOnline$lambda11(list);
                return m48isOnline$lambda11;
            }
        };
        this.isOnline = dVar13;
        h.d dVar14 = new h.d() { // from class: com.genexus.android.core.externalobjects.i3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m62sleep$lambda12;
                m62sleep$lambda12 = InteropAPI.m62sleep$lambda12(list);
                return m62sleep$lambda12;
            }
        };
        this.sleep = dVar14;
        h.d dVar15 = new h.d() { // from class: com.genexus.android.core.externalobjects.j3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m50methodToString$lambda13;
                m50methodToString$lambda13 = InteropAPI.m50methodToString$lambda13(x2.m.this, list);
                return m50methodToString$lambda13;
            }
        };
        this.methodToString = dVar15;
        h.d dVar16 = new h.d() { // from class: com.genexus.android.core.externalobjects.k3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m45format$lambda14;
                m45format$lambda14 = InteropAPI.m45format$lambda14(x2.m.this, list);
                return m45format$lambda14;
            }
        };
        this.format = dVar16;
        h.d dVar17 = new h.d() { // from class: com.genexus.android.core.externalobjects.l3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m46getApplicationState$lambda15;
                m46getApplicationState$lambda15 = InteropAPI.m46getApplicationState$lambda15(list);
                return m46getApplicationState$lambda15;
            }
        };
        this.getApplicationState = dVar17;
        h.d dVar18 = new h.d() { // from class: com.genexus.android.core.externalobjects.m3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m59setBadgeNumber$lambda16;
                m59setBadgeNumber$lambda16 = InteropAPI.m59setBadgeNumber$lambda16(InteropAPI.this, list);
                return m59setBadgeNumber$lambda16;
            }
        };
        this.setBadgeNumber = dVar18;
        g gVar = new g(mVar);
        this.showError = gVar;
        h.d dVar19 = new h.d() { // from class: com.genexus.android.core.externalobjects.n3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m47getScreenBrightness$lambda17;
                m47getScreenBrightness$lambda17 = InteropAPI.m47getScreenBrightness$lambda17(InteropAPI.this, list);
                return m47getScreenBrightness$lambda17;
            }
        };
        this.getScreenBrightness = dVar19;
        h.d dVar20 = new h.d() { // from class: com.genexus.android.core.externalobjects.o3
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m60setScreenBrightness$lambda19;
                m60setScreenBrightness$lambda19 = InteropAPI.m60setScreenBrightness$lambda19(InteropAPI.this, list);
                return m60setScreenBrightness$lambda19;
            }
        };
        this.setScreenBrightness = dVar20;
        addMethodHandler(METHOD_SEND_MESSAGE, 1, dVar);
        addMethodHandler(METHOD_SEND_MESSAGE, 2, dVar);
        addMethodHandler(METHOD_PLAY_VIDEO, 1, fVar);
        addMethodHandler(METHOD_PLAY_AUDIO, 1, eVar);
        addMethodHandler(METHOD_PLACE_CALL, 1, dVar2);
        addMethodHandler(METHOD_SEND_EMAIL_ADVANCED, 5, dVar3);
        addMethodHandler(METHOD_SEND_EMAIL_ADVANCED, 6, dVar3);
        addMethodHandler(METHOD_SEND_EMAIL, 3, dVar4);
        addMethodHandler(METHOD_SEND_SMS, 2, dVar5);
        addMethodHandler(METHOD_MESSAGE, 1, dVar6);
        addMethodHandler(METHOD_MESSAGE, 2, dVar6);
        addMethodHandler(METHOD_CONFIRM, 1, cVar);
        addMethodHandler(METHOD_CONFIRM, 2, cVar);
        addMethodHandler(METHOD_CONFIRM, 3, cVar);
        addMethodHandler("Open", 1, dVar7);
        addMethodHandler(METHOD_OPEN_SETTINGS, 1, dVar8);
        addMethodHandler(METHOD_OPEN_SETTINGS, 2, dVar8);
        addMethodHandler(METHOD_OPEN_SETTINGS_URL, 1, dVar9);
        addMethodHandler(METHOD_OPEN_IN_BROWSER, 1, dVar10);
        addMethodHandler(METHOD_CAN_OPEN, 1, dVar11);
        addMethodHandler(METHOD_CLEAR_CACHE, 0, dVar12);
        addMethodHandler(METHOD_IS_ONLINE, 0, dVar13);
        addMethodHandler(METHOD_SLEEP, 1, dVar14);
        addMethodHandler(METHOD_TO_STRING, 1, dVar15);
        addMethodHandler(METHOD_TO_STRING, 2, dVar15);
        addMethodHandler(METHOD_TO_STRING, 3, dVar15);
        addMethodHandler(METHOD_FORMAT, 1, dVar16);
        addMethodHandler(METHOD_FORMAT, 2, dVar16);
        addMethodHandler(METHOD_FORMAT, 3, dVar16);
        addMethodHandler(METHOD_FORMAT, 4, dVar16);
        addMethodHandler(METHOD_FORMAT, 5, dVar16);
        addMethodHandler(METHOD_FORMAT, 6, dVar16);
        addMethodHandler(METHOD_FORMAT, 7, dVar16);
        addMethodHandler(METHOD_FORMAT, 8, dVar16);
        addMethodHandler(METHOD_FORMAT, 9, dVar16);
        addMethodHandler(METHOD_GET_APPLICATION_STATE, 0, dVar17);
        addMethodHandler(METHOD_SET_BADGE_NUMBER, 1, dVar18);
        addMethodHandler(METHOD_SHOW_ERROR, 0, gVar);
        addPropertyHandler(PROPERTY_SCREEN_BRIGHTNESS, dVar19, dVar20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: canOpen$lambda-9, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m43canOpen$lambda9(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        boolean z10 = false;
        String obj = list.get(0).toString();
        b bVar = Companion;
        x2.h1 context = interopAPI.getContext();
        aa.k.e(context, "context");
        Intent i10 = bVar.i(context, obj);
        if (i10 != null) {
            x2.h1 context2 = interopAPI.getContext();
            aa.k.e(context2, "context");
            if (!new y3.w(context2).d(i10, 0L).isEmpty()) {
                z10 = true;
            }
        }
        return com.genexus.android.core.externalapi.m.f7135e.i(z10 ? "true" : "false");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: clearCache$lambda-10, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m44clearCache$lambda10(List list) {
        x4.d.d();
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: format$lambda-14, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m45format$lambda14(x2.m mVar, List list) {
        return com.genexus.android.core.externalapi.m.f7135e.i(m1.a(mVar, com.genexus.android.core.externalapi.h.toString(list)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getApplicationState$lambda-15, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m46getApplicationState$lambda15(List list) {
        return com.genexus.android.core.externalapi.m.f7135e.i(String.valueOf(ActivityHelper.p() ? 0 : 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getScreenBrightness$lambda-17, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m47getScreenBrightness$lambda17(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(Float.valueOf(interopAPI.getActivity().getWindow().getAttributes().screenBrightness));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: isOnline$lambda-11, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m48isOnline$lambda11(List list) {
        return com.genexus.android.core.externalapi.m.f7135e.i(String.valueOf(u3.g0.f34461f.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: message$lambda-5, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m49message$lambda5(x2.m mVar, InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
        boolean z10 = false;
        String str = (String) hVar.get(0);
        boolean z11 = hVar.size() >= 2 && ha.q.n(PARAMETER_MESSAGE_TOAST, (String) hVar.get(1), true);
        if (hVar.size() >= 2 && ha.q.n(PARAMETER_MESSAGE_LOG, (String) hVar.get(1), true)) {
            z10 = true;
        }
        String str2 = hVar.size() >= 2 ? (String) hVar.get(1) : null;
        if (z10) {
            u3.g0.f34465j.b(str);
        } else {
            u5.h(mVar, interopAPI.getActivity(), str, z11, str2);
            if (!z11) {
                return com.genexus.android.core.externalapi.m.f7137g;
            }
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodToString$lambda-13, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m50methodToString$lambda13(x2.m mVar, List list) {
        x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
        return com.genexus.android.core.externalapi.m.f7135e.i(m1.b(mVar, (String) hVar.get(0), hVar.size() >= 2 ? u3.g0.f34473r.o((String) hVar.get(1)) : null, hVar.size() >= 3 ? u3.g0.f34473r.o((String) hVar.get(2)) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: open$lambda-6, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m51open$lambda6(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        String obj = list.get(0).toString();
        b bVar = Companion;
        x2.h1 context = interopAPI.getContext();
        aa.k.e(context, "context");
        Intent i10 = bVar.i(context, obj);
        return i10 == null ? interopActionFailureResult : interopAPI.tryOpenIntent(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: openSettings$lambda-7, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m52openSettings$lambda7(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        String obj = list.get(0).toString();
        String obj2 = list.size() == 2 ? list.get(1).toString() : null;
        b bVar = Companion;
        x2.h1 context = interopAPI.getContext();
        aa.k.e(context, "context");
        Intent l10 = bVar.l(context, obj, obj2);
        return l10 == null ? interopActionFailureResult : interopAPI.tryOpenIntent(l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: openSettingsUrl$lambda-8, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m53openSettingsUrl$lambda8(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        String obj = list.get(0).toString();
        b bVar = Companion;
        x2.h1 context = interopAPI.getContext();
        aa.k.e(context, "context");
        Intent m10 = bVar.m(context, obj);
        return m10 == null ? interopActionFailureResult : interopAPI.tryOpenIntent(m10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: placeCall$lambda-1, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m54placeCall$lambda1(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        return y3.t1.c(interopAPI.getActivity(), list.get(0).toString()) ? com.genexus.android.core.externalapi.m.f7137g : interopActionFailureResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendEmail$lambda-3, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m55sendEmail$lambda3(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
        return y3.t1.G(interopAPI.getActivity(), (String) hVar.get(0), (String) hVar.get(1), (String) hVar.get(2)) ? com.genexus.android.core.externalapi.m.f7137g : interopActionFailureResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendEmailAdvanced$lambda-2, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m56sendEmailAdvanced$lambda2(InteropAPI interopAPI, List list) {
        List list2;
        aa.k.f(interopAPI, "this$0");
        x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
        b bVar = Companion;
        Object obj = hVar.get(0);
        aa.k.e(obj, "parameterValues[0]");
        String[] g10 = bVar.g((String) obj);
        Object obj2 = hVar.get(1);
        aa.k.e(obj2, "parameterValues[1]");
        String[] g11 = bVar.g((String) obj2);
        Object obj3 = hVar.get(2);
        aa.k.e(obj3, "parameterValues[2]");
        String[] g12 = bVar.g((String) obj3);
        String str = (String) hVar.get(3);
        String str2 = (String) hVar.get(4);
        if (hVar.size() > 5) {
            Object obj4 = hVar.get(5);
            aa.k.e(obj4, "parameterValues[5]");
            list2 = bVar.h((String) obj4);
        } else {
            list2 = null;
        }
        return y3.t1.H(interopAPI.getActivity(), g10, g11, g12, str, str2, list2) ? com.genexus.android.core.externalapi.m.f7137g : interopActionFailureResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendMessage$lambda-0, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m57sendMessage$lambda0(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        u5.e(interopAPI.getActivity(), com.genexus.android.core.externalapi.h.toString(list));
        return com.genexus.android.core.externalapi.m.f7137g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendSMS$lambda-4, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m58sendSMS$lambda4(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
        return y3.t1.I(interopAPI.getActivity(), (String) hVar.get(0), (String) hVar.get(1)) ? com.genexus.android.core.externalapi.m.f7137g : interopActionFailureResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setBadgeNumber$lambda-16, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m59setBadgeNumber$lambda16(InteropAPI interopAPI, List list) {
        aa.k.f(interopAPI, "this$0");
        int parseInt = Integer.parseInt(list.get(0).toString());
        d6.a aVar = d6.a.f26189a;
        x2.h1 context = interopAPI.getContext();
        aa.k.e(context, "context");
        aVar.a(context, parseInt);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setScreenBrightness$lambda-19, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m60setScreenBrightness$lambda19(final InteropAPI interopAPI, List list) {
        Float g10;
        aa.k.f(interopAPI, "this$0");
        aa.k.f(list, "parameters");
        Object obj = list.get(0);
        aa.k.d(obj, "null cannot be cast to non-null type kotlin.String");
        g10 = ha.o.g((String) obj);
        if (g10 == null) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        final float floatValue = g10.floatValue();
        if (floatValue > 1.0f || (floatValue < 0.0f && floatValue != -1.0f)) {
            u3.g0.f34465j.c("Brightness value must be between 0 and 1. Or -1 for default value");
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        u3.g0.f34458c.h(new Runnable() { // from class: com.genexus.android.core.externalobjects.f3
            @Override // java.lang.Runnable
            public final void run() {
                InteropAPI.m61setScreenBrightness$lambda19$lambda18(InteropAPI.this, floatValue);
            }
        });
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setScreenBrightness$lambda-19$lambda-18, reason: not valid java name */
    public static final void m61setScreenBrightness$lambda19$lambda18(InteropAPI interopAPI, float f10) {
        aa.k.f(interopAPI, "this$0");
        WindowManager.LayoutParams attributes = interopAPI.getActivity().getWindow().getAttributes();
        attributes.screenBrightness = f10;
        interopAPI.getActivity().getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sleep$lambda-12, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m62sleep$lambda12(List list) {
        Double p10 = u3.g0.f34473r.p(list.get(0).toString());
        if (p10 != null) {
            try {
                Thread.sleep((long) (p10.doubleValue() * 1000));
            } catch (InterruptedException unused) {
            }
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    private final com.genexus.android.core.externalapi.m tryOpenIntent(Intent intent) {
        try {
            com.genexus.android.core.activities.d0.u(intent);
            return y3.t1.K(getActivity(), intent) ? com.genexus.android.core.externalapi.m.f7137g : interopActionFailureResult;
        } catch (ActivityNotFoundException unused) {
            return interopActionFailureResult;
        }
    }

    @Override // com.genexus.android.core.externalapi.h
    public com.genexus.android.core.externalapi.m execute(String str, List<? extends Object> list) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        aa.k.f(list, "parameters");
        if (x3.v.c(IGNORED_METHODS, str, true)) {
            return com.genexus.android.core.externalapi.m.f7136f;
        }
        com.genexus.android.core.externalapi.m execute = super.execute(str, list);
        aa.k.e(execute, "super.execute(method, parameters)");
        return execute;
    }

    @Override // com.genexus.android.core.externalapi.h
    public boolean shouldClearErrorCode(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return !x3.v.c(DO_NOT_CLEAR_ERROR_CODE_METHODS, str, true);
    }
}
