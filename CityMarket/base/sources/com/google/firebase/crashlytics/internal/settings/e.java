package com.google.firebase.crashlytics.internal.settings;

import W5.InterfaceC1245j;
import W5.m;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC1245j<Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p341v7.f f22079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f22080b;

    public e(f fVar, p341v7.f fVar2) {
        this.f22080b = fVar;
        this.f22079a = fVar2;
    }

    @Override // W5.InterfaceC1245j
    @NonNull
    public final Task<Void> then(Void r10) throws Throwable {
        FileWriter fileWriter;
        JSONObject jSONObject = (JSONObject) this.f22079a.f36692c.f36686a.submit(new L7.d(this, 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            f fVar = this.f22080b;
            d dVarA = fVar.f22083c.a(jSONObject);
            long j10 = dVarA.f22068c;
            a aVar = fVar.f22085e;
            aVar.getClass();
            p293s7.f.f35828b.f("Writing settings to cache file...");
            try {
                jSONObject.put("expires_at", j10);
                fileWriter = new FileWriter(aVar.f22062a);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e10) {
                        e = e10;
                        p293s7.f.f35828b.c("Failed to cache settings", e);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    CommonUtils.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            CommonUtils.b(fileWriter, "Failed to close settings writer.");
            p293s7.f.f35828b.b("Loaded settings: " + jSONObject.toString(), null);
            String str = fVar.f22082b.f22096f;
            SharedPreferences.Editor editorEdit = fVar.f22081a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            fVar.f22088h.set(dVarA);
            fVar.f22089i.get().d(dVarA);
        }
        return m.e(null);
    }
}
