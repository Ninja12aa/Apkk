package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.common.net.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class zzer implements Runnable {
    final /* synthetic */ zzes zza;
    private final URL zzb;
    private final byte[] zzc;
    private final zzep zzd;
    private final String zze;
    private final Map<String, String> zzf;

    public zzer(zzes zzesVar, String str, URL url, byte[] bArr, Map<String, String> map, zzep zzepVar) {
        this.zza = zzesVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzepVar);
        this.zzb = url;
        this.zzc = bArr;
        this.zzd = zzepVar;
        this.zze = str;
        this.zzf = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException e10;
        Map map2;
        IOException iOException;
        int i10;
        zzeq zzeqVar;
        zzfm zzfmVar;
        InputStream inputStream;
        this.zza.zzaw();
        OutputStream outputStream = null;
        try {
            httpURLConnection = this.zza.zzc(this.zzb);
        } catch (IOException e11) {
            e10 = e11;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
            map = null;
        }
        try {
            Map<String, String> map3 = this.zzf;
            if (map3 != null) {
                for (Map.Entry<String, String> entry : map3.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (this.zzc != null) {
                byte[] zzs = this.zza.zzf.zzm().zzs(this.zzc);
                zzek zzk = this.zza.zzs.zzau().zzk();
                int length = zzs.length;
                zzk.zzb("Uploading data. size", Integer.valueOf(length));
                httpURLConnection.setDoOutput(true);
                httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                httpURLConnection.setFixedLengthStreamingMode(length);
                httpURLConnection.connect();
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                try {
                    outputStream2.write(zzs);
                    outputStream2.close();
                } catch (IOException e12) {
                    map2 = null;
                    iOException = e12;
                    outputStream = outputStream2;
                    i10 = 0;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    zzfmVar = this.zza.zzs.zzav();
                    zzeqVar = new zzeq(this.zze, this.zzd, i10, iOException, null, map2, null);
                    zzfmVar.zzh(zzeqVar);
                } catch (Throwable th3) {
                    th = th3;
                    map = null;
                    outputStream = outputStream2;
                    i10 = 0;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    this.zza.zzs.zzav().zzh(new zzeq(this.zze, this.zzd, i10, null, null, map, null));
                    throw th;
                }
            }
            i10 = httpURLConnection.getResponseCode();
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
                            inputStream.close();
                            httpURLConnection.disconnect();
                            zzfmVar = this.zza.zzs.zzav();
                            zzeqVar = new zzeq(this.zze, this.zzd, i10, null, byteArray, headerFields, null);
                        } catch (Throwable th4) {
                            th = th4;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    iOException = e;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e14) {
                            this.zza.zzs.zzau().zzb().zzc("Error closing HTTP compressed POST connection output stream. appId", zzem.zzl(this.zze), e14);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    zzfmVar = this.zza.zzs.zzav();
                    zzeqVar = new zzeq(this.zze, this.zzd, i10, iOException, null, map2, null);
                    zzfmVar.zzh(zzeqVar);
                } catch (Throwable th6) {
                    th = th6;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e15) {
                            this.zza.zzs.zzau().zzb().zzc("Error closing HTTP compressed POST connection output stream. appId", zzem.zzl(this.zze), e15);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.zza.zzs.zzav().zzh(new zzeq(this.zze, this.zzd, i10, null, null, map, null));
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                map2 = null;
                iOException = e;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                zzfmVar = this.zza.zzs.zzav();
                zzeqVar = new zzeq(this.zze, this.zzd, i10, iOException, null, map2, null);
                zzfmVar.zzh(zzeqVar);
            } catch (Throwable th7) {
                th = th7;
                map = null;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                this.zza.zzs.zzav().zzh(new zzeq(this.zze, this.zzd, i10, null, null, map, null));
                throw th;
            }
        } catch (IOException e17) {
            e10 = e17;
            map2 = null;
            iOException = e10;
            i10 = 0;
            if (outputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            zzfmVar = this.zza.zzs.zzav();
            zzeqVar = new zzeq(this.zze, this.zzd, i10, iOException, null, map2, null);
            zzfmVar.zzh(zzeqVar);
        } catch (Throwable th8) {
            th = th8;
            map = null;
        }
        zzfmVar.zzh(zzeqVar);
    }
}
