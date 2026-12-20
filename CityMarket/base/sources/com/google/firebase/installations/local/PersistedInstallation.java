package com.google.firebase.installations.local;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.internal.http2.Http2;
import org.json.JSONException;
import org.json.JSONObject;
import p183l7.f;

/* JADX INFO: loaded from: classes.dex */
public class PersistedInstallation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f22169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final f f22170b;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(@NonNull f fVar) {
        this.f22170b = fVar;
    }

    public final File a() {
        if (this.f22169a == null) {
            synchronized (this) {
                try {
                    if (this.f22169a == null) {
                        String str = "PersistedInstallation." + this.f22170b.g() + ".json";
                        f fVar = this.f22170b;
                        fVar.a();
                        File file = new File(fVar.f33069a.getNoBackupFilesDir(), str);
                        this.f22169a = file;
                        if (file.exists()) {
                            return this.f22169a;
                        }
                        f fVar2 = this.f22170b;
                        fVar2.a();
                        File file2 = new File(fVar2.f33069a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo(this.f22169a)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f22169a;
    }

    @NonNull
    public final void b(@NonNull b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.c());
            jSONObject.put("Status", bVar.f().ordinal());
            jSONObject.put("AuthToken", bVar.a());
            jSONObject.put("RefreshToken", bVar.e());
            jSONObject.put("TokenCreationEpochInSecs", bVar.g());
            jSONObject.put("ExpiresInSecs", bVar.b());
            jSONObject.put("FisError", bVar.d());
            f fVar = this.f22170b;
            fVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", fVar.f33069a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(a())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @NonNull
    public final b c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                    if (i10 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        RegistrationStatus registrationStatus = RegistrationStatus.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", registrationStatus.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i11 = b.f22186a;
        a.b bVar = new a.b();
        bVar.d(0L);
        bVar.c(registrationStatus);
        bVar.b(0L);
        bVar.f22178a = strOptString;
        bVar.c(RegistrationStatus.values()[iOptInt]);
        bVar.f22180c = strOptString2;
        bVar.f22181d = strOptString3;
        bVar.d(jOptLong);
        bVar.b(jOptLong2);
        bVar.f22184g = strOptString4;
        return bVar.a();
    }
}
