package com.facebook.appevents.codeless;

import H1.B;
import H1.C0144a;
import H1.F;
import H1.I;
import H1.K;
import H1.w;
import L3.a;
import N1.A;
import V.J;
import W2.u;
import X2.H;
import a5.AbstractC0617a;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.facebook.appevents.codeless.ViewIndexer;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ViewIndexer {
    private static final String APP_VERSION_PARAM = "app_version";
    public static final Companion Companion = new Companion(null);
    private static final String PLATFORM_PARAM = "platform";
    private static final String REQUEST_TYPE = "request_type";
    private static final String SUCCESS = "success";
    private static final String TAG;
    private static final String TREE_PARAM = "tree";
    private static ViewIndexer instance;
    private final WeakReference<Activity> activityReference;
    private Timer indexingTimer;
    private String previousDigest;
    private final Handler uiThreadHandler;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void buildAppIndexingRequest$lambda$0(I it) {
            l.f(it, "it");
            a aVar = A.f2570c;
            a.q(K.f1863U, ViewIndexer.access$getTAG$cp(), "App index sent to FB!");
        }

        public final F buildAppIndexingRequest(String str, C0144a c0144a, String str2, String requestType) {
            l.f(requestType, "requestType");
            if (str == null) {
                return null;
            }
            String str3 = F.j;
            F q2 = u.q(c0144a, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
            Bundle bundle = q2.f1840d;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString(ViewIndexer.TREE_PARAM, str);
            bundle.putString(ViewIndexer.APP_VERSION_PARAM, AppEventUtility.getAppVersion());
            bundle.putString(ViewIndexer.PLATFORM_PARAM, Constants.PLATFORM);
            bundle.putString(ViewIndexer.REQUEST_TYPE, requestType);
            if (requestType.equals(Constants.APP_INDEXING)) {
                bundle.putString(Constants.DEVICE_SESSION_ID, CodelessManager.getCurrentDeviceSessionID$facebook_core_release());
            }
            q2.f1840d = bundle;
            q2.j(new B(2));
            return q2;
        }

        public final void sendToServerUnityInstance(String tree) {
            l.f(tree, "tree");
            ViewIndexer access$getInstance$cp = ViewIndexer.access$getInstance$cp();
            if (access$getInstance$cp != null) {
                ViewIndexer.access$sendToServer(access$getInstance$cp, tree);
            }
        }

        private Companion() {
        }
    }

    public static final class ScreenshotTaker implements Callable<String> {
        private final WeakReference<View> rootView;

        public ScreenshotTaker(View rootView) {
            l.f(rootView, "rootView");
            this.rootView = new WeakReference<>(rootView);
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            View view = this.rootView.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            l.e(createBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
            view.draw(new Canvas(createBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            l.e(encodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
            return encodeToString;
        }
    }

    static {
        String canonicalName = ViewIndexer.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        TAG = canonicalName;
    }

    public ViewIndexer(Activity activity) {
        l.f(activity, "activity");
        this.activityReference = new WeakReference<>(activity);
        this.previousDigest = null;
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        instance = this;
    }

    public static final /* synthetic */ WeakReference access$getActivityReference$p(ViewIndexer viewIndexer) {
        if (S1.a.b(ViewIndexer.class)) {
            return null;
        }
        try {
            return viewIndexer.activityReference;
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
            return null;
        }
    }

    public static final /* synthetic */ ViewIndexer access$getInstance$cp() {
        if (S1.a.b(ViewIndexer.class)) {
            return null;
        }
        try {
            return instance;
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        if (S1.a.b(ViewIndexer.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
            return null;
        }
    }

    public static final /* synthetic */ Handler access$getUiThreadHandler$p(ViewIndexer viewIndexer) {
        if (S1.a.b(ViewIndexer.class)) {
            return null;
        }
        try {
            return viewIndexer.uiThreadHandler;
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
            return null;
        }
    }

    public static final /* synthetic */ void access$sendToServer(ViewIndexer viewIndexer, String str) {
        if (S1.a.b(ViewIndexer.class)) {
            return;
        }
        try {
            viewIndexer.sendToServer(str);
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
        }
    }

    public static final F buildAppIndexingRequest(String str, C0144a c0144a, String str2, String str3) {
        if (S1.a.b(ViewIndexer.class)) {
            return null;
        }
        try {
            return Companion.buildAppIndexingRequest(str, c0144a, str2, str3);
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedule$lambda$0(ViewIndexer this$0, TimerTask indexingTask) {
        if (S1.a.b(ViewIndexer.class)) {
            return;
        }
        try {
            l.f(this$0, "this$0");
            l.f(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.indexingTimer;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.previousDigest = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.indexingTimer = timer2;
            } catch (Exception e6) {
                Log.e(TAG, "Error scheduling indexing job", e6);
            }
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
        }
    }

    private final void sendToServer(String str) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            w.c().execute(new J(24, str, this));
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendToServer$lambda$1(String tree, ViewIndexer this$0) {
        if (S1.a.b(ViewIndexer.class)) {
            return;
        }
        try {
            l.f(tree, "$tree");
            l.f(this$0, "this$0");
            byte[] bytes = tree.getBytes(AbstractC0617a.f5265a);
            l.e(bytes, "this as java.lang.String).getBytes(charset)");
            String s6 = N1.K.s("MD5", bytes);
            Date date = C0144a.f1892d0;
            C0144a b2 = H.b();
            if (s6 == null || !s6.equals(this$0.previousDigest)) {
                this$0.processRequest(Companion.buildAppIndexingRequest(tree, b2, w.b(), Constants.APP_INDEXING), s6);
            }
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
        }
    }

    public static final void sendToServerUnityInstance(String str) {
        if (S1.a.b(ViewIndexer.class)) {
            return;
        }
        try {
            Companion.sendToServerUnityInstance(str);
        } catch (Throwable th) {
            S1.a.a(ViewIndexer.class, th);
        }
    }

    public final void processRequest(F f6, String str) {
        if (S1.a.b(this) || f6 == null) {
            return;
        }
        try {
            I c6 = f6.c();
            try {
                JSONObject jSONObject = c6.f1855b;
                if (jSONObject == null) {
                    Log.e(TAG, "Error sending UI component tree to Facebook: " + c6.f1856c);
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    a aVar = A.f2570c;
                    a.q(K.f1863U, TAG, "Successfully send UI component tree to server");
                    this.previousDigest = str;
                }
                if (jSONObject.has(Constants.APP_INDEXING_ENABLED)) {
                    CodelessManager.updateAppIndexing$facebook_core_release(jSONObject.getBoolean(Constants.APP_INDEXING_ENABLED));
                }
            } catch (JSONException e6) {
                Log.e(TAG, "Error decoding server response.", e6);
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void schedule() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            try {
                w.c().execute(new J(23, this, new TimerTask() { // from class: com.facebook.appevents.codeless.ViewIndexer$schedule$indexingTask$1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            Activity activity = (Activity) ViewIndexer.access$getActivityReference$p(ViewIndexer.this).get();
                            View rootView = AppEventUtility.getRootView(activity);
                            if (activity != null && rootView != null) {
                                String simpleName = activity.getClass().getSimpleName();
                                if (CodelessManager.getIsAppIndexingEnabled$facebook_core_release()) {
                                    FutureTask futureTask = new FutureTask(new ViewIndexer.ScreenshotTaker(rootView));
                                    ViewIndexer.access$getUiThreadHandler$p(ViewIndexer.this).post(futureTask);
                                    String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                    try {
                                        str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                                    } catch (Exception e6) {
                                        Log.e(ViewIndexer.access$getTAG$cp(), "Failed to take screenshot.", e6);
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put(ViewHierarchyConstants.SCREEN_NAME_KEY, simpleName);
                                        jSONObject.put("screenshot", str);
                                        JSONArray jSONArray = new JSONArray();
                                        jSONArray.put(ViewHierarchy.getDictionaryOfView(rootView));
                                        jSONObject.put(ViewHierarchyConstants.VIEW_KEY, jSONArray);
                                    } catch (JSONException unused) {
                                        Log.e(ViewIndexer.access$getTAG$cp(), "Failed to create JSONObject");
                                    }
                                    String jSONObject2 = jSONObject.toString();
                                    l.e(jSONObject2, "viewTree.toString()");
                                    ViewIndexer.access$sendToServer(ViewIndexer.this, jSONObject2);
                                }
                            }
                        } catch (Exception e7) {
                            Log.e(ViewIndexer.access$getTAG$cp(), "UI Component tree indexing failure!", e7);
                        }
                    }
                }));
            } catch (RejectedExecutionException e6) {
                Log.e(TAG, "Error scheduling indexing job", e6);
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void unschedule() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (this.activityReference.get() == null) {
                return;
            }
            try {
                Timer timer = this.indexingTimer;
                if (timer != null) {
                    timer.cancel();
                }
                this.indexingTimer = null;
            } catch (Exception e6) {
                Log.e(TAG, "Error unscheduling indexing job", e6);
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }
}
