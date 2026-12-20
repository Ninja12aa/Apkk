package com.genexus.android.core.externalobjects.analytics.crashlytics;

import aa.g;
import aa.k;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import com.genexus.android.core.externalobjects.analytics.crashlytics.CrashlyticsAPI;
import ha.o;
import ha.p;
import ha.r;
import j2.d;
import java.util.List;
import r3.f;
import u3.g0;
import x2.m;
import x3.e;

/* loaded from: classes.dex */
public final class CrashlyticsAPI extends h {
    public static final a Companion = new a(null);
    private static final String METHOD_CRASHED_PREVIOUS_EXECUTION = "DidCrashOnPreviousExecution";
    private static final String METHOD_LOG = "Log";
    private static final String METHOD_REMOVE_CUSTOM_KEY = "RemoveCustomKey";
    private static final String METHOD_SET_CUSTOM_KEY = "SetCustomKey";
    private static final String METHOD_SET_CUSTOM_KEYS = "SetCustomKeys";
    private static final String METHOD_SET_USER_ID = "SetUserId";
    public static final String OBJECT_NAME = "GeneXus.Common.CrashAnalytics";
    private static final String PROPERTY_ENABLED = "Enabled";
    private final d crashlytics;
    private final boolean isCrashlyticsEnabled;
    private final h.d methodCrashedPreviousExecution;
    private final h.d methodLog;
    private final h.d methodRemoveCustomKey;
    private final h.d methodSetCustomKey;
    private final h.d methodSetCustomKeys;
    private final h.d methodSetUserId;
    private final h.d propertyEnabled;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public CrashlyticsAPI(m mVar) {
        super(mVar);
        this.crashlytics = g0.f34479x.m();
        this.isCrashlyticsEnabled = g0.f34479x.h();
        h.d dVar = new h.d() { // from class: q4.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m103propertyEnabled$lambda0;
                m103propertyEnabled$lambda0 = CrashlyticsAPI.m103propertyEnabled$lambda0(CrashlyticsAPI.this, list);
                return m103propertyEnabled$lambda0;
            }
        };
        this.propertyEnabled = dVar;
        h.d dVar2 = new h.d() { // from class: q4.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m97methodCrashedPreviousExecution$lambda1;
                m97methodCrashedPreviousExecution$lambda1 = CrashlyticsAPI.m97methodCrashedPreviousExecution$lambda1(CrashlyticsAPI.this, list);
                return m97methodCrashedPreviousExecution$lambda1;
            }
        };
        this.methodCrashedPreviousExecution = dVar2;
        h.d dVar3 = new h.d() { // from class: q4.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m99methodRemoveCustomKey$lambda2;
                m99methodRemoveCustomKey$lambda2 = CrashlyticsAPI.m99methodRemoveCustomKey$lambda2(CrashlyticsAPI.this, list);
                return m99methodRemoveCustomKey$lambda2;
            }
        };
        this.methodRemoveCustomKey = dVar3;
        h.d dVar4 = new h.d() { // from class: q4.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m101methodSetCustomKeys$lambda3;
                m101methodSetCustomKeys$lambda3 = CrashlyticsAPI.m101methodSetCustomKeys$lambda3(CrashlyticsAPI.this, list);
                return m101methodSetCustomKeys$lambda3;
            }
        };
        this.methodSetCustomKeys = dVar4;
        h.d dVar5 = new h.d() { // from class: q4.e
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m100methodSetCustomKey$lambda4;
                m100methodSetCustomKey$lambda4 = CrashlyticsAPI.m100methodSetCustomKey$lambda4(CrashlyticsAPI.this, list);
                return m100methodSetCustomKey$lambda4;
            }
        };
        this.methodSetCustomKey = dVar5;
        h.d dVar6 = new h.d() { // from class: q4.f
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m102methodSetUserId$lambda5;
                m102methodSetUserId$lambda5 = CrashlyticsAPI.m102methodSetUserId$lambda5(CrashlyticsAPI.this, list);
                return m102methodSetUserId$lambda5;
            }
        };
        this.methodSetUserId = dVar6;
        h.d dVar7 = new h.d() { // from class: q4.g
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m98methodLog$lambda6;
                m98methodLog$lambda6 = CrashlyticsAPI.m98methodLog$lambda6(CrashlyticsAPI.this, list);
                return m98methodLog$lambda6;
            }
        };
        this.methodLog = dVar7;
        addReadonlyPropertyHandler(PROPERTY_ENABLED, dVar);
        addMethodHandler(METHOD_CRASHED_PREVIOUS_EXECUTION, 0, dVar2);
        addMethodHandler(METHOD_REMOVE_CUSTOM_KEY, 1, dVar3);
        addMethodHandler(METHOD_SET_CUSTOM_KEYS, 1, dVar4);
        addMethodHandler(METHOD_SET_CUSTOM_KEY, 2, dVar5);
        addMethodHandler(METHOD_SET_USER_ID, 1, dVar6);
        addMethodHandler(METHOD_LOG, 1, dVar7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodCrashedPreviousExecution$lambda-1, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m97methodCrashedPreviousExecution$lambda1(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        m.a aVar = com.genexus.android.core.externalapi.m.f7135e;
        d dVar = crashlyticsAPI.crashlytics;
        return aVar.i(dVar != null ? Boolean.valueOf(dVar.t()) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodLog$lambda-6, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m98methodLog$lambda6(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        d dVar = crashlyticsAPI.crashlytics;
        if (dVar != null) {
            dVar.h(str);
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodRemoveCustomKey$lambda-2, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m99methodRemoveCustomKey$lambda2(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        d dVar = crashlyticsAPI.crashlytics;
        if (dVar != null) {
            dVar.s(str);
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetCustomKey$lambda-4, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m100methodSetCustomKey$lambda4(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        d dVar = crashlyticsAPI.crashlytics;
        if (dVar != null) {
            k.e(obj2, "value");
            crashlyticsAPI.setCustomKey(dVar, str, obj2);
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetCustomKeys$lambda-3, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m101methodSetCustomKeys$lambda3(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        e.b bVar = e.f36045b;
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.model.EntityList");
        e a10 = bVar.a((f) obj);
        d dVar = crashlyticsAPI.crashlytics;
        if (dVar != null) {
            dVar.r(a10);
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetUserId$lambda-5, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m102methodSetUserId$lambda5(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        if (!crashlyticsAPI.isCrashlyticsEnabled) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        d dVar = crashlyticsAPI.crashlytics;
        if (dVar != null) {
            dVar.a(str);
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: propertyEnabled$lambda-0, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m103propertyEnabled$lambda0(CrashlyticsAPI crashlyticsAPI, List list) {
        k.f(crashlyticsAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(Boolean.valueOf(crashlyticsAPI.isCrashlyticsEnabled));
    }

    private final void setCustomKey(d dVar, String str, Object obj) {
        Boolean F0;
        Double f10;
        Float g10;
        Long j10;
        Integer h10;
        boolean E0;
        String obj2 = obj.toString();
        F0 = r.F0(obj2);
        if (F0 != null) {
            E0 = r.E0(obj2);
            dVar.m(str, E0);
            return;
        }
        f10 = o.f(obj2);
        if (f10 != null) {
            dVar.q(str, Double.parseDouble(obj2));
            return;
        }
        g10 = o.g(obj2);
        if (g10 != null) {
            dVar.p(str, Float.parseFloat(obj2));
            return;
        }
        j10 = p.j(obj2);
        if (j10 != null) {
            dVar.o(str, Long.parseLong(obj2));
            return;
        }
        h10 = p.h(obj2);
        if (h10 != null) {
            dVar.n(str, Integer.parseInt(obj2));
        } else {
            dVar.l(str, obj2);
        }
    }
}
