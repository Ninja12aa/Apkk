package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BytesBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes.dex */
public class C2439g implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f21578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f21579c;

    public C2439g(@NonNull String str, @NonNull String str2, byte[] bArr) {
        this.f21578b = str;
        this.f21579c = str2;
        this.f21577a = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    @NonNull
    public final String a() {
        return this.f21579c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    public final CrashlyticsReport.d.b b() {
        byte[] byteArray;
        byte[] bArr = this.f21577a;
        if (bArr == null || bArr.length == 0) {
            byteArray = null;
        } else {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException unused) {
            }
        }
        if (byteArray == null) {
            return null;
        }
        com.google.firebase.crashlytics.internal.model.g.b bVar = new com.google.firebase.crashlytics.internal.model.g.b();
        bVar.f21871b = byteArray;
        String str = this.f21578b;
        if (str == null) {
            throw new NullPointerException("Null filename");
        }
        bVar.f21870a = str;
        return bVar.a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.P
    public final InputStream h() {
        byte[] bArr = this.f21577a;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return new ByteArrayInputStream(bArr);
    }
}
