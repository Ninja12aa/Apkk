package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class zzhu implements Runnable {
    final /* synthetic */ zzhv zza;
    private final URL zzb;
    private final String zzc;
    private final zzfn zzd;

    public zzhu(zzhv zzhvVar, String str, URL url, byte[] bArr, Map map, zzfn zzfnVar, byte[] bArr2) {
        this.zza = zzhvVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzfnVar);
        this.zzb = url;
        this.zzd = zzfnVar;
        this.zzc = str;
    }

    private final void zzb(final int i10, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.zza.zzs.zzav().zzh(new Runnable(this, i10, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.zzht
            private final zzhu zza;
            private final int zzb;
            private final Exception zzc;
            private final byte[] zzd;
            private final Map zze;

            {
                this.zza = this;
                this.zzb = i10;
                this.zzc = exc;
                this.zzd = bArr;
                this.zze = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(this.zzb, this.zzc, this.zzd, this.zze);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0064  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Map<String, List<String>> map;
        Throwable th;
        int i10;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map2;
        IOException e10;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        this.zza.zzaw();
        try {
            httpURLConnection = this.zza.zzd(this.zzb);
            try {
                i10 = httpURLConnection.getResponseCode();
            } catch (IOException e11) {
                map2 = null;
                e10 = e11;
                i10 = 0;
            } catch (Throwable th2) {
                map = null;
                th = th2;
                i10 = 0;
            }
        } catch (IOException e12) {
            map2 = null;
            e10 = e12;
            i10 = 0;
            httpURLConnection = null;
        } catch (Throwable th3) {
            map = null;
            th = th3;
            i10 = 0;
            httpURLConnection = null;
        }
        try {
            try {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    inputStream = httpURLConnection.getInputStream();
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStream.close();
                            httpURLConnection.disconnect();
                            zzb(i10, null, byteArray, headerFields);
                            return;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e13) {
                e10 = e13;
                map2 = null;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                zzb(i10, e10, null, map2);
            } catch (Throwable th6) {
                th = th6;
                map = null;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                zzb(i10, null, null, map);
                throw th;
            }
        } catch (IOException e14) {
            e10 = e14;
            if (httpURLConnection != null) {
            }
            zzb(i10, e10, null, map2);
        } catch (Throwable th7) {
            th = th7;
            if (httpURLConnection != null) {
            }
            zzb(i10, null, null, map);
            throw th;
        }
    }

    final /* synthetic */ void zza(int i10, Exception exc, byte[] bArr, Map map) {
        this.zzd.zza(this.zzc, i10, exc, bArr, map);
    }
}
