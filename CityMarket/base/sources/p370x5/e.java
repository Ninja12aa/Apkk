package p370x5;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f37348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f37349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f37350c;

    private e() {
    }

    public static String a() throws Throwable {
        BufferedReader bufferedReader;
        if (f37348a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f37348a = Application.getProcessName();
            } else {
                int iMyPid = f37349b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f37349b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                strTrim = null;
                try {
                    if (iMyPid > 0) {
                        try {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                            sb2.append("/proc/");
                            sb2.append(iMyPid);
                            sb2.append("/cmdline");
                            String string = sb2.toString();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(string));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    C3247p.h(line);
                                    strTrim = line.trim();
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    f37348a = strTrim;
                                    return f37348a;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th2;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException unused4) {
                }
                f37348a = strTrim;
            }
        }
        return f37348a;
    }
}
