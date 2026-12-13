package com.google.android.gms.internal.p002firebaseauthapi;

import G0.u;
import U4.e;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C0581p;
import com.google.android.gms.common.internal.D;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public final class zzaeu {
    private final int zza;

    private zzaeu(String str) {
        this.zza = zza(str);
    }

    private static int zza(String str) {
        try {
            List<String> zza = zzv.zza("[.-]").zza((CharSequence) str);
            if (zza.size() == 1) {
                return Integer.parseInt(str);
            }
            if (zza.size() < 3) {
                return -1;
            }
            return (Integer.parseInt(zza.get(1)) * PipesIterator.DEFAULT_QUEUE_SIZE) + (Integer.parseInt(zza.get(0)) * 1000000) + Integer.parseInt(zza.get(2));
        } catch (IllegalArgumentException e9) {
            if (!Log.isLoggable("LibraryVersionContainer", 3)) {
                return -1;
            }
            Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", str, e9));
            return -1;
        }
    }

    public final String zzb() {
        return e.h("X", Integer.toString(this.zza));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzaeu zza() {
        String str;
        InputStream inputStream;
        String str2;
        C0581p c0581p = C0581p.f10181c;
        c0581p.getClass();
        u uVar = C0581p.f10180b;
        D.e("firebase-auth", "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = c0581p.f10182a;
        if (concurrentHashMap.containsKey("firebase-auth")) {
            str2 = (String) concurrentHashMap.get("firebase-auth");
        } else {
            Properties properties = new Properties();
            InputStream inputStream2 = null;
            r10 = null;
            String str3 = null;
            inputStream2 = null;
            try {
                try {
                    inputStream = C0581p.class.getResourceAsStream("/firebase-auth.properties");
                } catch (IOException e9) {
                    e = e9;
                    str = null;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (inputStream != null) {
                    properties.load(inputStream);
                    str3 = properties.getProperty("version", null);
                    StringBuilder sb = new StringBuilder(25 + String.valueOf(str3).length());
                    sb.append("firebase-auth version is ");
                    sb.append(str3);
                    String sb2 = sb.toString();
                    if (Log.isLoggable(uVar.f2378b, 2)) {
                        String str4 = uVar.f2379c;
                        if (str4 != null) {
                            sb2 = str4.concat(sb2);
                        }
                        Log.v("LibraryVersion", sb2);
                    }
                } else {
                    StringBuilder sb3 = new StringBuilder(56);
                    sb3.append("Failed to get app version for libraryName: firebase-auth");
                    String sb4 = sb3.toString();
                    if (Log.isLoggable(uVar.f2378b, 5)) {
                        String str5 = uVar.f2379c;
                        if (str5 != null) {
                            sb4 = str5.concat(sb4);
                        }
                        Log.w("LibraryVersion", sb4);
                    }
                }
            } catch (IOException e10) {
                e = e10;
                str = null;
                inputStream2 = inputStream;
                StringBuilder sb5 = new StringBuilder(56);
                sb5.append("Failed to get app version for libraryName: firebase-auth");
                String sb6 = sb5.toString();
                if (Log.isLoggable(uVar.f2378b, 6)) {
                    String str6 = uVar.f2379c;
                    if (str6 != null) {
                        sb6 = str6.concat(sb6);
                    }
                    Log.e("LibraryVersion", sb6, e);
                }
                inputStream = inputStream2;
                str3 = str;
                if (inputStream != null) {
                }
                if (str3 != null) {
                }
                concurrentHashMap.put("firebase-auth", str2);
                if (!TextUtils.isEmpty(str2)) {
                }
                str2 = "-1";
                return new zzaeu(str2);
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            if (str3 != null) {
                if (Log.isLoggable(uVar.f2378b, 3)) {
                    String str7 = uVar.f2379c;
                    Log.d("LibraryVersion", str7 != null ? str7.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used") : ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                }
                str2 = "UNKNOWN";
            } else {
                str2 = str3;
            }
            concurrentHashMap.put("firebase-auth", str2);
        }
        if (!TextUtils.isEmpty(str2) || str2.equals("UNKNOWN")) {
            str2 = "-1";
        }
        return new zzaeu(str2);
    }
}
