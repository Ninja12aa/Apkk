package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes.dex */
public class K implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final File f21524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f21525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f21526c;

    public K(@NonNull String str, @NonNull String str2, @NonNull File file) {
        this.f21525b = str;
        this.f21526c = str2;
        this.f21524a = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    @NonNull
    public final String a() {
        return this.f21526c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    public final CrashlyticsReport.d.b b() {
        byte[] byteArray;
        byte[] bArr = new byte[Segment.SIZE];
        try {
            InputStream inputStreamH = h();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamH == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamH != null) {
                            inputStreamH.close();
                        }
                        byteArray = null;
                    } else {
                        while (true) {
                            try {
                                int i10 = inputStreamH.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                }
                                gZIPOutputStream.write(bArr, 0, i10);
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th;
                        }
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        inputStreamH.close();
                    }
                } catch (Throwable th4) {
                    byteArrayOutputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                if (inputStreamH != null) {
                    try {
                        inputStreamH.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (IOException unused) {
        }
        if (byteArray == null) {
            return null;
        }
        com.google.firebase.crashlytics.internal.model.g.b bVar = new com.google.firebase.crashlytics.internal.model.g.b();
        bVar.f21871b = byteArray;
        String str = this.f21525b;
        if (str == null) {
            throw new NullPointerException("Null filename");
        }
        bVar.f21870a = str;
        return bVar.a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    public final InputStream h() {
        File file = this.f21524a;
        if (file.exists() && file.isFile()) {
            try {
                return new FileInputStream(file);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
