package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.AbstractC0545d;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.common.api.internal.AbstractC0554m;
import com.google.android.gms.common.api.internal.AbstractC0558q;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.AbstractC0563w;
import com.google.android.gms.common.api.internal.C;
import com.google.android.gms.common.api.internal.C0542a;
import com.google.android.gms.common.api.internal.C0548g;
import com.google.android.gms.common.api.internal.C0555n;
import com.google.android.gms.common.api.internal.DialogInterfaceOnCancelListenerC0565y;
import com.google.android.gms.common.api.internal.E;
import com.google.android.gms.common.api.internal.H;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC0553l;
import com.google.android.gms.common.api.internal.InterfaceC0560t;
import com.google.android.gms.common.api.internal.N;
import com.google.android.gms.common.api.internal.O;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.common.internal.AbstractC0571f;
import com.google.android.gms.common.internal.C0572g;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.common.internal.C0574i;
import com.google.android.gms.common.internal.C0583s;
import com.google.android.gms.common.internal.C0584t;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.common.zzg;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import u3.C1287f;
import x.C1428f;

/* loaded from: classes.dex */
public abstract class l {
    protected final C0548g zaa;
    private final Context zab;
    private final String zac;
    private final D3.a zad;
    private final i zae;
    private final e zaf;
    private final C0542a zag;
    private final Looper zah;
    private final int zai;
    private final o zaj;
    private final InterfaceC0560t zak;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(Activity activity, i iVar, e eVar, Y7.b bVar) {
        this(activity, activity, iVar, eVar, new k(bVar, r0));
        Looper mainLooper = activity.getMainLooper();
        D.h(mainLooper, "Looper must not be null.");
    }

    public final void a(int i9, AbstractC0545d abstractC0545d) {
        abstractC0545d.zak();
        C0548g c0548g = this.zaa;
        c0548g.getClass();
        H h9 = new H(new N(i9, abstractC0545d), c0548g.f10066v.get(), this);
        zao zaoVar = c0548g.f10056A;
        zaoVar.sendMessage(zaoVar.obtainMessage(4, h9));
    }

    public o asGoogleApiClient() {
        return this.zaj;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Task b(int i9, AbstractC0562v abstractC0562v) {
        E e9;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        InterfaceC0560t interfaceC0560t = this.zak;
        C0548g c0548g = this.zaa;
        c0548g.getClass();
        int i10 = abstractC0562v.f10077c;
        zao zaoVar = c0548g.f10056A;
        if (i10 != 0) {
            C0542a apiKey = getApiKey();
            if (c0548g.f()) {
                C0584t c0584t = (C0584t) C0583s.b().f10194a;
                boolean z8 = true;
                if (c0584t != null) {
                    if (c0584t.f10196b) {
                        A a2 = (A) c0548g.f10067w.get(apiKey);
                        if (a2 != null) {
                            Object obj = a2.f9987b;
                            if (obj instanceof AbstractC0571f) {
                                AbstractC0571f abstractC0571f = (AbstractC0571f) obj;
                                if (abstractC0571f.hasConnectionInfo() && !abstractC0571f.isConnecting()) {
                                    C0574i a4 = E.a(a2, abstractC0571f, i10);
                                    if (a4 != null) {
                                        a2.f9995p++;
                                        z8 = a4.f10157c;
                                    }
                                }
                            }
                        }
                        z8 = c0584t.f10197c;
                    }
                }
                e9 = new E(c0548g, i10, apiKey, z8 ? System.currentTimeMillis() : 0L, z8 ? SystemClock.elapsedRealtime() : 0L);
                if (e9 != null) {
                    Task task = taskCompletionSource.getTask();
                    Objects.requireNonNull(zaoVar);
                    task.addOnCompleteListener(new Y2.n(zaoVar, 1), e9);
                }
            }
            e9 = null;
            if (e9 != null) {
            }
        }
        zaoVar.sendMessage(zaoVar.obtainMessage(4, new H(new O(i9, abstractC0562v, taskCompletionSource, interfaceC0560t), c0548g.f10066v.get(), this)));
        return taskCompletionSource.getTask();
    }

    public C0572g createClientSettingsBuilder() {
        C0572g c0572g = new C0572g();
        Set set = Collections.EMPTY_SET;
        if (c0572g.f10145a == null) {
            c0572g.f10145a = new C1428f(0);
        }
        c0572g.f10145a.addAll(set);
        Context context = this.zab;
        c0572g.f10147c = context.getClass().getName();
        c0572g.f10146b = context.getPackageName();
        return c0572g;
    }

    public Task<Boolean> disconnectService() {
        C0548g c0548g = this.zaa;
        c0548g.getClass();
        z zVar = new z(getApiKey());
        zao zaoVar = c0548g.f10056A;
        zaoVar.sendMessage(zaoVar.obtainMessage(14, zVar));
        return zVar.f10087b.getTask();
    }

    public <A extends b, T extends AbstractC0545d> T doBestEffortWrite(T t5) {
        a(2, t5);
        return t5;
    }

    public <A extends b, T extends AbstractC0545d> T doRead(T t5) {
        a(0, t5);
        return t5;
    }

    @Deprecated
    public <A extends b, T extends AbstractC0558q, U extends AbstractC0563w> Task<Void> doRegisterEventListener(T t5, U u6) {
        D.g(t5);
        throw null;
    }

    public Task<Boolean> doUnregisterEventListener(AbstractC0554m abstractC0554m) {
        return doUnregisterEventListener(abstractC0554m, 0);
    }

    public <A extends b, T extends AbstractC0545d> T doWrite(T t5) {
        a(1, t5);
        return t5;
    }

    public String getApiFallbackAttributionTag(Context context) {
        return null;
    }

    public final C0542a getApiKey() {
        return this.zag;
    }

    public e getApiOptions() {
        return this.zaf;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zah;
    }

    public <L> C0555n registerListener(L l, String str) {
        Looper looper = this.zah;
        D.h(l, "Listener must not be null");
        D.h(looper, "Looper must not be null");
        D.h(str, "Listener type must not be null");
        C0555n c0555n = new C0555n();
        new zzg(looper);
        c0555n.f10072a = l;
        D.d(str);
        return c0555n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g zaa(Looper looper, A a2) {
        C0572g createClientSettingsBuilder = createClientSettingsBuilder();
        C0573h c0573h = new C0573h(createClientSettingsBuilder.f10145a, createClientSettingsBuilder.f10146b, createClientSettingsBuilder.f10147c);
        a aVar = this.zae.f9983a;
        D.g(aVar);
        g buildClient = aVar.buildClient(this.zab, looper, c0573h, (Object) this.zaf, (m) a2, (n) a2);
        D3.a aVar2 = this.zad;
        if (aVar2 != null && (buildClient instanceof AbstractC0571f)) {
            ((AbstractC0571f) buildClient).setAttributionSourceWrapper(aVar2);
            return buildClient;
        }
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (buildClient instanceof AbstractC0571f)) {
            ((AbstractC0571f) buildClient).setAttributionTag(contextAttributionTag);
        }
        return buildClient;
    }

    public final int zab() {
        return this.zai;
    }

    public final I zac(Context context, Handler handler) {
        C0572g createClientSettingsBuilder = createClientSettingsBuilder();
        return new I(context, handler, new C0573h(createClientSettingsBuilder.f10145a, createClientSettingsBuilder.f10146b, createClientSettingsBuilder.f10147c));
    }

    public <TResult, A extends b> Task<TResult> doBestEffortWrite(AbstractC0562v abstractC0562v) {
        return b(2, abstractC0562v);
    }

    public <TResult, A extends b> Task<TResult> doRead(AbstractC0562v abstractC0562v) {
        return b(0, abstractC0562v);
    }

    public <A extends b> Task<Void> doRegisterEventListener(com.google.android.gms.common.api.internal.r rVar) {
        D.g(rVar);
        throw null;
    }

    public Task<Boolean> doUnregisterEventListener(AbstractC0554m abstractC0554m, int i9) {
        D.h(abstractC0554m, "Listener key cannot be null.");
        throw null;
    }

    public <TResult, A extends b> Task<TResult> doWrite(AbstractC0562v abstractC0562v) {
        return b(1, abstractC0562v);
    }

    public l(Context context, Activity activity, i iVar, e eVar, k kVar) {
        String apiFallbackAttributionTag;
        AttributionSource attributionSource;
        D.h(context, "Null context is not permitted.");
        D.h(iVar, "Api must not be null.");
        D.h(kVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        D.h(applicationContext, "The provided context did not have an application context.");
        this.zab = applicationContext;
        int i9 = Build.VERSION.SDK_INT;
        D3.a aVar = null;
        if (i9 >= 30) {
            apiFallbackAttributionTag = i9 >= 30 ? J.c.a(context) : null;
        } else {
            apiFallbackAttributionTag = getApiFallbackAttributionTag(context);
        }
        this.zac = apiFallbackAttributionTag;
        if (i9 >= 31) {
            attributionSource = context.getAttributionSource();
            aVar = new D3.a(attributionSource);
        }
        this.zad = aVar;
        this.zae = iVar;
        this.zaf = eVar;
        this.zah = kVar.f10090b;
        C0542a c0542a = new C0542a(iVar, eVar, apiFallbackAttributionTag);
        this.zag = c0542a;
        this.zaj = new C(this);
        C0548g d4 = C0548g.d(applicationContext);
        this.zaa = d4;
        this.zai = d4.f10065u.getAndIncrement();
        this.zak = kVar.f10089a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            InterfaceC0553l fragment = AbstractC0552k.getFragment(activity);
            DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y = (DialogInterfaceOnCancelListenerC0565y) fragment.d(DialogInterfaceOnCancelListenerC0565y.class, "ConnectionlessLifecycleHelper");
            if (dialogInterfaceOnCancelListenerC0565y == null) {
                Object obj = C1287f.f16541c;
                dialogInterfaceOnCancelListenerC0565y = new DialogInterfaceOnCancelListenerC0565y(fragment, d4);
            }
            dialogInterfaceOnCancelListenerC0565y.f10084e.add(c0542a);
            d4.e(dialogInterfaceOnCancelListenerC0565y);
        }
        zao zaoVar = d4.f10056A;
        zaoVar.sendMessage(zaoVar.obtainMessage(7, this));
    }
}
