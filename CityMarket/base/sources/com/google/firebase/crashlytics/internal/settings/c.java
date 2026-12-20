package com.google.firebase.crashlytics.internal.settings;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.C2435c;
import com.google.firebase.crashlytics.internal.common.M;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p404z7.b f22064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p293s7.f f22065c;

    public c(String str, p404z7.b bVar) {
        this(str, bVar, p293s7.f.f35828b);
    }

    public c(String str, p404z7.b bVar, p293s7.f fVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f22065c = fVar;
        this.f22064b = bVar;
        this.f22063a = str;
    }

    public static void a(p404z7.a aVar, j jVar) {
        b(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", jVar.f22091a);
        b(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        b(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "21.0.1");
        b(aVar, "Accept", "application/json");
        b(aVar, "X-CRASHLYTICS-DEVICE-MODEL", jVar.f22092b);
        b(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", jVar.f22093c);
        b(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", jVar.f22094d);
        b(aVar, "X-CRASHLYTICS-INSTALLATION-ID", ((C2435c) ((M) jVar.f22095e).c()).f21569a);
    }

    public static void b(p404z7.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.f38275c.put(str, str2);
        }
    }

    public static HashMap c(j jVar) {
        HashMap map = new HashMap();
        map.put("build_version", jVar.f22098h);
        map.put("display_version", jVar.f22097g);
        map.put("source", Integer.toString(jVar.f22099i));
        String str = jVar.f22096f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public final JSONObject d(p404z7.c cVar) {
        StringBuilder sb2 = new StringBuilder("Settings response code was: ");
        int i10 = cVar.f38276a;
        sb2.append(i10);
        String string = sb2.toString();
        p293s7.f fVar = this.f22065c;
        fVar.f(string);
        String str = this.f22063a;
        if (i10 != 200 && i10 != 201 && i10 != 202 && i10 != 203) {
            fVar.c("Settings request failed; (status: " + i10 + ") from " + str, null);
            return null;
        }
        String str2 = cVar.f38277b;
        try {
            return new JSONObject(str2);
        } catch (Exception e10) {
            fVar.g("Failed to parse settings JSON from " + str, e10);
            fVar.g("Settings response " + str2, null);
            return null;
        }
    }
}
