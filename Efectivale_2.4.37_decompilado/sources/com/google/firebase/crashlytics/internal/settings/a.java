package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;
import s3.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10874a;

    public a(Context context) {
        this.f10874a = context;
    }

    private File a() {
        return new File(new h(this.f10874a).b(), "com.crashlytics.settings.json");
    }

    public JSONObject b() {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        n3.e.f().b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File a7 = a();
                if (a7.exists()) {
                    fileInputStream = new FileInputStream(a7);
                    try {
                        jSONObject = new JSONObject(g.B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e6) {
                        e = e6;
                        n3.e.f().e("Failed to fetch cached settings", e);
                        g.e(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    n3.e.f().i("Settings file does not exist.");
                    jSONObject = null;
                }
                g.e(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                g.e(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            g.e(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j6, JSONObject jSONObject) {
        FileWriter fileWriter;
        n3.e.f().i("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    jSONObject.put("expires_at", j6);
                    fileWriter = new FileWriter(a());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e6) {
                e = e6;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
                g.e(fileWriter, "Failed to close settings writer.");
            } catch (Exception e7) {
                e = e7;
                fileWriter2 = fileWriter;
                n3.e.f().e("Failed to cache settings", e);
                g.e(fileWriter2, "Failed to close settings writer.");
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                g.e(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
        }
    }
}
