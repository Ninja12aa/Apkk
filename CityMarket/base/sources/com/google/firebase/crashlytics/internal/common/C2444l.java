package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsSubscriber.java */
/* JADX INFO: loaded from: classes.dex */
public class C2444l implements SessionSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f21589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2443k f21590b;

    public C2444l(H h10, A7.i iVar) {
        this.f21589a = h10;
        this.f21590b = new C2443k(iVar);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public final boolean a() {
        return this.f21589a.b();
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    @NonNull
    public final SessionSubscriber.Name b() {
        return SessionSubscriber.Name.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public final void c(@NonNull SessionSubscriber.a aVar) {
        p293s7.f.f35828b.b("App Quality Sessions session changed: " + aVar, null);
        C2443k c2443k = this.f21590b;
        String str = aVar.f22442a;
        synchronized (c2443k) {
            if (!Objects.equals(c2443k.f21588c, str)) {
                C2443k.a(c2443k.f21586a, c2443k.f21587b, str);
                c2443k.f21588c = str;
            }
        }
    }

    public final String d(@NonNull String str) {
        String strSubstring;
        C2443k c2443k = this.f21590b;
        synchronized (c2443k) {
            if (Objects.equals(c2443k.f21587b, str)) {
                strSubstring = c2443k.f21588c;
            } else {
                A7.i iVar = c2443k.f21586a;
                C2441i c2441i = C2443k.f21584d;
                iVar.getClass();
                File file = new File(iVar.f165d, str);
                file.mkdirs();
                List listF = A7.i.f(file.listFiles(c2441i));
                if (listF.isEmpty()) {
                    p293s7.f.f35828b.g("Unable to read App Quality Sessions session id.", null);
                    strSubstring = null;
                } else {
                    strSubstring = ((File) Collections.min(listF, C2443k.f21585e)).getName().substring(4);
                }
            }
        }
        return strSubstring;
    }

    public final void e(String str) {
        C2443k c2443k = this.f21590b;
        synchronized (c2443k) {
            if (!Objects.equals(c2443k.f21587b, str)) {
                C2443k.a(c2443k.f21586a, str, c2443k.f21588c);
                c2443k.f21587b = str;
            }
        }
    }
}
