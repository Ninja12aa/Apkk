package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.google.common.base.C2364a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.oa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1797oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile com.google.common.base.m f18209a;

    private C1797oa() {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0019, B:20:0x0036, B:75:0x0175, B:15:0x0025, B:17:0x002d, B:21:0x003a, B:25:0x0048, B:74:0x0172, B:76:0x0178, B:77:0x017b, B:24:0x0043, B:78:0x017c, B:26:0x004c, B:28:0x0050, B:29:0x005d, B:31:0x0063, B:37:0x0079, B:39:0x007f, B:40:0x008b, B:60:0x0154, B:61:0x0157, B:70:0x0169, B:69:0x0166, B:71:0x016a, B:72:0x016f, B:73:0x0170, B:32:0x0069, B:36:0x0070), top: B:83:0x0007, inners: #3 }] */
    public static com.google.common.base.m a(Context context) {
        com.google.common.base.m tVar;
        com.google.common.base.m tVar2 = f18209a;
        if (tVar2 == null) {
            synchronized (C1797oa.class) {
                try {
                    tVar2 = f18209a;
                    if (tVar2 == null) {
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        Boolean bool = C1814pa.f18230a;
                        if (!str.equals("eng") && !str.equals("userdebug")) {
                            tVar2 = C2364a.f20516a;
                        } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                            Context contextCreateDeviceProtectedStorageContext = context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                StrictMode.allowThreadDiskWrites();
                                char c10 = 0;
                                try {
                                    File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                    tVar = file.exists() ? new com.google.common.base.t(file) : C2364a.f20516a;
                                } catch (RuntimeException e10) {
                                    Log.e("HermeticFileOverrides", "no data dir", e10);
                                    tVar = C2364a.f20516a;
                                }
                                if (tVar.b()) {
                                    File file2 = (File) tVar.a();
                                    try {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                        try {
                                            p080f0.h hVar = new p080f0.h();
                                            HashMap map = new HashMap();
                                            while (true) {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                String[] strArrSplit = line.split(" ", 3);
                                                if (strArrSplit.length != 3) {
                                                    StringBuilder sb2 = new StringBuilder(line.length() + 9);
                                                    sb2.append("Invalid: ");
                                                    sb2.append(line);
                                                    Log.e("HermeticFileOverrides", sb2.toString());
                                                } else {
                                                    String str3 = new String(strArrSplit[c10]);
                                                    String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                    String strDecode2 = (String) map.get(strArrSplit[2]);
                                                    if (strDecode2 == null) {
                                                        String str4 = new String(strArrSplit[2]);
                                                        strDecode2 = Uri.decode(str4);
                                                        if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                            map.put(str4, strDecode2);
                                                        }
                                                    }
                                                    p080f0.h hVar2 = (p080f0.h) hVar.get(str3);
                                                    if (hVar2 == null) {
                                                        hVar2 = new p080f0.h();
                                                        hVar.put(str3, hVar2);
                                                    }
                                                    hVar2.put(strDecode, strDecode2);
                                                    c10 = 0;
                                                }
                                            }
                                            String string = file2.toString();
                                            String packageName = contextCreateDeviceProtectedStorageContext.getPackageName();
                                            StringBuilder sb3 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                            sb3.append("Parsed ");
                                            sb3.append(string);
                                            sb3.append(" for Android package ");
                                            sb3.append(packageName);
                                            Log.w("HermeticFileOverrides", sb3.toString());
                                            C1780na c1780na = new C1780na(hVar);
                                            bufferedReader.close();
                                            tVar2 = new com.google.common.base.t(c1780na);
                                        } catch (Throwable th) {
                                            try {
                                                bufferedReader.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    } catch (IOException e11) {
                                        throw new RuntimeException(e11);
                                    }
                                } else {
                                    tVar2 = C2364a.f20516a;
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            } catch (Throwable th3) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th3;
                            }
                        } else {
                            tVar2 = C2364a.f20516a;
                        }
                        f18209a = tVar2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return tVar2;
    }
}
