package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class w {

    /* renamed from: b, reason: collision with root package name */
    private static final Charset f10531b = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final File f10532a;

    public w(File file) {
        this.f10532a = file;
    }

    private static Map d(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, g(jSONObject, next));
        }
        return hashMap;
    }

    private static String g(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public File a(String str) {
        return new File(this.f10532a, str + "internal-keys.meta");
    }

    public File b(String str) {
        return new File(this.f10532a, str + "keys.meta");
    }

    public File c(String str) {
        return new File(this.f10532a, str + "user.meta");
    }

    public Map e(String str) {
        return f(str, false);
    }

    Map f(String str, boolean z6) {
        File b7;
        FileInputStream fileInputStream;
        if (z6) {
            b7 = a(str);
        } else {
            b7 = b(str);
        }
        if (!b7.exists()) {
            return Collections.EMPTY_MAP;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(b7);
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Map d6 = d(g.B(fileInputStream));
            g.e(fileInputStream, "Failed to close user metadata file.");
            return d6;
        } catch (Exception e7) {
            e = e7;
            fileInputStream2 = fileInputStream;
            n3.e.f().e("Error deserializing user metadata.", e);
            g.e(fileInputStream2, "Failed to close user metadata file.");
            return Collections.EMPTY_MAP;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            g.e(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }
}
