package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes2.dex */
public final class zzet implements Runnable {
    final /* synthetic */ zzeu zza;
    private final URL zzb;
    private final byte[] zzc;
    private final zzeq zzd;
    private final String zze;
    private final Map zzf;

    public zzet(zzeu zzeuVar, String str, URL url, byte[] bArr, Map map, zzeq zzeqVar) {
        this.zza = zzeuVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzeqVar);
        this.zzb = url;
        this.zzc = bArr;
        this.zzd = zzeqVar;
        this.zze = str;
        this.zzf = map;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00fe: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:83:0x00fc */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0104: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:81:0x0101 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException e;
        Map map2;
        int i;
        zzes zzesVar;
        zzfv zzfvVar;
        IOException iOException;
        int i2;
        zzeu zzeuVar;
        URLConnection openConnection;
        int responseCode;
        Map map3;
        Map map4;
        InputStream inputStream;
        this.zza.zzax();
        OutputStream outputStream = null;
        try {
            zzeuVar = this.zza;
            openConnection = this.zzb.openConnection();
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
            map = null;
        }
        if (!(openConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain HTTP connection");
        }
        httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setDefaultUseCaches(false);
        zzeuVar.zzs.zzf();
        httpURLConnection.setConnectTimeout(60000);
        zzeuVar.zzs.zzf();
        httpURLConnection.setReadTimeout(61000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setDoInput(true);
        try {
            Map map5 = this.zzf;
            if (map5 != null) {
                for (Map.Entry entry : map5.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (this.zzc != null) {
                byte[] zzy = this.zza.zzf.zzu().zzy(this.zzc);
                zzem zzj = this.zza.zzs.zzay().zzj();
                int length = zzy.length;
                zzj.zzb("Uploading data. size", Integer.valueOf(length));
                httpURLConnection.setDoOutput(true);
                httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                httpURLConnection.setFixedLengthStreamingMode(length);
                httpURLConnection.connect();
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                try {
                    outputStream2.write(zzy);
                    outputStream2.close();
                } catch (IOException e3) {
                    e = e3;
                    map2 = null;
                    outputStream = outputStream2;
                    iOException = e;
                    i2 = 0;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e4) {
                            this.zza.zzs.zzay().zzd().zzc("Error closing HTTP compressed POST connection output stream. appId", zzeo.zzn(this.zze), e4);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    zzfvVar = this.zza.zzs.zzaz();
                    zzesVar = new zzes(this.zze, this.zzd, i2, iOException, null, map2, null);
                    zzfvVar.zzp(zzesVar);
                } catch (Throwable th3) {
                    th = th3;
                    map = null;
                    outputStream = outputStream2;
                    i = 0;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e5) {
                            this.zza.zzs.zzay().zzd().zzc("Error closing HTTP compressed POST connection output stream. appId", zzeo.zzn(this.zze), e5);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.zza.zzs.zzaz().zzp(new zzes(this.zze, this.zzd, i, null, null, map, null));
                    throw th;
                }
            }
            responseCode = httpURLConnection.getResponseCode();
        } catch (IOException e6) {
            map2 = null;
            iOException = e6;
            i2 = 0;
            if (outputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            zzfvVar = this.zza.zzs.zzaz();
            zzesVar = new zzes(this.zze, this.zzd, i2, iOException, null, map2, null);
            zzfvVar.zzp(zzesVar);
        } catch (Throwable th4) {
            map = null;
            th = th4;
        }
        try {
            try {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        zzfvVar = this.zza.zzs.zzaz();
                        zzesVar = new zzes(this.zze, this.zzd, responseCode, null, byteArray, headerFields, null);
                    } catch (Throwable th5) {
                        th = th5;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                }
            } catch (IOException e7) {
                map2 = null;
                iOException = e7;
                i2 = responseCode;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                zzfvVar = this.zza.zzs.zzaz();
                zzesVar = new zzes(this.zze, this.zzd, i2, iOException, null, map2, null);
                zzfvVar.zzp(zzesVar);
            } catch (Throwable th7) {
                th = th7;
                map = null;
                i = responseCode;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                this.zza.zzs.zzaz().zzp(new zzes(this.zze, this.zzd, i, null, null, map, null));
                throw th;
            }
        } catch (IOException e8) {
            iOException = e8;
            i2 = responseCode;
            map2 = map4;
            if (outputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            zzfvVar = this.zza.zzs.zzaz();
            zzesVar = new zzes(this.zze, this.zzd, i2, iOException, null, map2, null);
            zzfvVar.zzp(zzesVar);
        } catch (Throwable th8) {
            th = th8;
            i = responseCode;
            map = map3;
            if (outputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            this.zza.zzs.zzaz().zzp(new zzes(this.zze, this.zzd, i, null, null, map, null));
            throw th;
        }
        zzfvVar.zzp(zzesVar);
    }
}
