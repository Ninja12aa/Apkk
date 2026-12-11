package com.facebook.appevents.aam;

import B.RunnableC0008c;
import S1.a;
import a5.o;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.appevents.internal.AppEventUtility;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MetadataViewObserver implements ViewTreeObserver.OnGlobalFocusChangeListener {
    private static final int MAX_TEXT_LENGTH = 100;
    private final WeakReference<Activity> activityWeakReference;
    private final AtomicBoolean isTracking;
    private final Set<String> processedText;
    private final Handler uiThreadHandler;
    public static final Companion Companion = new Companion(null);
    private static final Map<Integer, MetadataViewObserver> observers = new HashMap();

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String preNormalize(String str, String input) {
            if (!"r2".equals(str)) {
                return input;
            }
            Pattern compile = Pattern.compile("[^\\d.]");
            l.e(compile, "compile(...)");
            l.f(input, "input");
            String replaceAll = compile.matcher(input).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            l.e(replaceAll, "replaceAll(...)");
            return replaceAll;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
        
            if (r7.equals("r5") == false) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
        
            r0 = java.util.regex.Pattern.compile("[^a-z]+");
            kotlin.jvm.internal.l.e(r0, "compile(...)");
            kotlin.jvm.internal.l.f(r8, "input");
            r8 = r0.matcher(r8).replaceAll(com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            kotlin.jvm.internal.l.e(r8, "replaceAll(...)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x008b, code lost:
        
            if (r7.equals("r4") == false) goto L37;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void putUserData(java.util.Map<java.lang.String, java.lang.String> r6, java.lang.String r7, java.lang.String r8) {
            /*
                r5 = this;
                int r0 = r7.hashCode()
                java.lang.String r1 = "input"
                java.lang.String r2 = "compile(...)"
                switch(r0) {
                    case 3585: goto Laa;
                    case 3586: goto L85;
                    case 3587: goto L7c;
                    case 3588: goto Ld;
                    default: goto Lb;
                }
            Lb:
                goto Ld0
            Ld:
                java.lang.String r0 = "r6"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L17
                goto Ld0
            L17:
                java.lang.String r0 = "-"
                boolean r3 = a5.o.c(r8, r0)
                if (r3 == 0) goto Ld0
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                kotlin.jvm.internal.l.e(r0, r2)
                kotlin.jvm.internal.l.f(r8, r1)
                r1 = 0
                a5.o.l(r1)
                java.util.regex.Matcher r0 = r0.matcher(r8)
                boolean r2 = r0.find()
                if (r2 != 0) goto L40
                java.lang.String r8 = r8.toString()
                java.util.List r8 = G4.l.e(r8)
                goto L71
            L40:
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                r2.<init>(r3)
                r3 = r1
            L48:
                int r4 = r0.start()
                java.lang.CharSequence r3 = r8.subSequence(r3, r4)
                java.lang.String r3 = r3.toString()
                r2.add(r3)
                int r3 = r0.end()
                boolean r4 = r0.find()
                if (r4 != 0) goto L48
                int r0 = r8.length()
                java.lang.CharSequence r8 = r8.subSequence(r3, r0)
                java.lang.String r8 = r8.toString()
                r2.add(r8)
                r8 = r2
            L71:
                java.lang.String[] r0 = new java.lang.String[r1]
                java.lang.Object[] r8 = r8.toArray(r0)
                java.lang.String[] r8 = (java.lang.String[]) r8
                r8 = r8[r1]
                goto Ld0
            L7c:
                java.lang.String r0 = "r5"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L8e
                goto Ld0
            L85:
                java.lang.String r0 = "r4"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L8e
                goto Ld0
            L8e:
                java.lang.String r0 = "[^a-z]+"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                kotlin.jvm.internal.l.e(r0, r2)
                kotlin.jvm.internal.l.f(r8, r1)
                java.util.regex.Matcher r8 = r0.matcher(r8)
                java.lang.String r0 = ""
                java.lang.String r8 = r8.replaceAll(r0)
                java.lang.String r0 = "replaceAll(...)"
                kotlin.jvm.internal.l.e(r8, r0)
                goto Ld0
            Laa:
                java.lang.String r0 = "r3"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto Lb3
                goto Ld0
            Lb3:
                java.lang.String r0 = "m"
                boolean r1 = a5.o.o(r8, r0)
                if (r1 != 0) goto Lcf
                java.lang.String r1 = "b"
                boolean r1 = a5.o.o(r8, r1)
                if (r1 != 0) goto Lcf
                java.lang.String r1 = "ge"
                boolean r8 = a5.o.o(r8, r1)
                if (r8 == 0) goto Lcc
                goto Lcf
            Lcc:
                java.lang.String r8 = "f"
                goto Ld0
            Lcf:
                r8 = r0
            Ld0:
                r6.put(r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.aam.MetadataViewObserver.Companion.putUserData(java.util.Map, java.lang.String, java.lang.String):void");
        }

        public final void startTrackingActivity(Activity activity) {
            l.f(activity, "activity");
            int hashCode = activity.hashCode();
            Map access$getObservers$cp = MetadataViewObserver.access$getObservers$cp();
            Integer valueOf = Integer.valueOf(hashCode);
            Object obj = access$getObservers$cp.get(valueOf);
            if (obj == null) {
                obj = new MetadataViewObserver(activity, null);
                access$getObservers$cp.put(valueOf, obj);
            }
            MetadataViewObserver.access$startTracking((MetadataViewObserver) obj);
        }

        public final void stopTrackingActivity(Activity activity) {
            l.f(activity, "activity");
            MetadataViewObserver metadataViewObserver = (MetadataViewObserver) MetadataViewObserver.access$getObservers$cp().remove(Integer.valueOf(activity.hashCode()));
            if (metadataViewObserver != null) {
                MetadataViewObserver.access$stopTracking(metadataViewObserver);
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetadataViewObserver(Activity activity, f fVar) {
        this(activity);
    }

    public static final /* synthetic */ Map access$getObservers$cp() {
        if (a.b(MetadataViewObserver.class)) {
            return null;
        }
        try {
            return observers;
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
            return null;
        }
    }

    public static final /* synthetic */ void access$startTracking(MetadataViewObserver metadataViewObserver) {
        if (a.b(MetadataViewObserver.class)) {
            return;
        }
        try {
            metadataViewObserver.startTracking();
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
        }
    }

    public static final /* synthetic */ void access$stopTracking(MetadataViewObserver metadataViewObserver) {
        if (a.b(MetadataViewObserver.class)) {
            return;
        }
        try {
            metadataViewObserver.stopTracking();
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
        }
    }

    private final void process(View view) {
        if (a.b(this)) {
            return;
        }
        try {
            runOnUIThread(new RunnableC0008c(19, view, this));
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$0(View view, MetadataViewObserver this$0) {
        if (a.b(MetadataViewObserver.class)) {
            return;
        }
        try {
            l.f(view, "$view");
            l.f(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.processEditText(view);
            }
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
        }
    }

    private final void processEditText(View view) {
        if (a.b(this)) {
            return;
        }
        try {
            l.d(view, "null cannot be cast to non-null type android.widget.EditText");
            String lowerCase = o.r(((EditText) view).getText().toString()).toString().toLowerCase();
            l.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() != 0 && !this.processedText.contains(lowerCase) && lowerCase.length() <= 100) {
                this.processedText.add(lowerCase);
                HashMap hashMap = new HashMap();
                List<String> currentViewIndicators = MetadataMatcher.getCurrentViewIndicators(view);
                List<String> list = null;
                for (MetadataRule metadataRule : MetadataRule.Companion.getRules()) {
                    Companion companion = Companion;
                    String preNormalize = companion.preNormalize(metadataRule.getName(), lowerCase);
                    if (metadataRule.getValRule().length() <= 0 || MetadataMatcher.matchValue(preNormalize, metadataRule.getValRule())) {
                        if (MetadataMatcher.matchIndicator(currentViewIndicators, metadataRule.getKeyRules())) {
                            companion.putUserData(hashMap, metadataRule.getName(), preNormalize);
                        } else {
                            if (list == null) {
                                list = MetadataMatcher.getAroundViewIndicators(view);
                            }
                            if (MetadataMatcher.matchIndicator(list, metadataRule.getKeyRules())) {
                                companion.putUserData(hashMap, metadataRule.getName(), preNormalize);
                            }
                        }
                    }
                }
                InternalAppEventsLogger.Companion.setInternalUserData(hashMap);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final void runOnUIThread(Runnable runnable) {
        if (a.b(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.uiThreadHandler.post(runnable);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final void startTracking() {
        View rootView;
        if (a.b(this)) {
            return;
        }
        try {
            if (!this.isTracking.getAndSet(true) && (rootView = AppEventUtility.getRootView(this.activityWeakReference.get())) != null) {
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalFocusChangeListener(this);
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void startTrackingActivity(Activity activity) {
        if (a.b(MetadataViewObserver.class)) {
            return;
        }
        try {
            Companion.startTrackingActivity(activity);
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
        }
    }

    private final void stopTracking() {
        View rootView;
        if (a.b(this)) {
            return;
        }
        try {
            if (this.isTracking.getAndSet(false) && (rootView = AppEventUtility.getRootView(this.activityWeakReference.get())) != null) {
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalFocusChangeListener(this);
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void stopTrackingActivity(Activity activity) {
        if (a.b(MetadataViewObserver.class)) {
            return;
        }
        try {
            Companion.stopTrackingActivity(activity);
        } catch (Throwable th) {
            a.a(MetadataViewObserver.class, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (a.b(this)) {
            return;
        }
        if (view != null) {
            try {
                process(view);
            } catch (Throwable th) {
                a.a(this, th);
                return;
            }
        }
        if (view2 != null) {
            process(view2);
        }
    }

    private MetadataViewObserver(Activity activity) {
        this.processedText = new LinkedHashSet();
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        this.activityWeakReference = new WeakReference<>(activity);
        this.isTracking = new AtomicBoolean(false);
    }
}
