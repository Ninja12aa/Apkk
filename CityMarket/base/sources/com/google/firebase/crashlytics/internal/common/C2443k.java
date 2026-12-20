package com.google.firebase.crashlytics.internal.common;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsStore.java */
/* JADX INFO: loaded from: classes.dex */
public class C2443k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2441i f21584d = new C2441i(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2442j f21585e = new C2442j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A7.i f21586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21587b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21588c = null;

    public C2443k(A7.i iVar) {
        this.f21586a = iVar;
    }

    public static void a(A7.i iVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            iVar.c(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e10) {
            p293s7.f.f35828b.g("Failed to persist App Quality Sessions session id.", e10);
        }
    }
}
