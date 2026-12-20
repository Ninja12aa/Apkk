package com.google.firebase.crashlytics.ndk;

import A7.i;
import E0.B;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.C2461c;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashpadController.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f22109d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f22111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f22112c;

    public b(Context context, e eVar, i iVar) {
        this.f22110a = context;
        this.f22111b = eVar;
        this.f22112c = iVar;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.finish();
                        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream2.toByteArray());
                        gZIPOutputStream.close();
                        byteArrayOutputStream2.close();
                        return strEncodeToString;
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
                        byteArrayOutputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static File c(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void g(i iVar, String str, String str2, String str3) throws Throwable {
        File file = new File(iVar.b(str), str3);
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f22109d));
            try {
                bufferedWriter2.write(str2);
                CommonUtils.b(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                CommonUtils.b(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                CommonUtils.b(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x013c  */
    @NonNull
    public final f b(String str) {
        C2461c c2461cA;
        String strA;
        i iVar = this.f22112c;
        File fileB = iVar.b(str);
        File file = new File(fileB, "pending");
        p293s7.f fVar = p293s7.f.f35828b;
        fVar.f("Minidump directory: " + file.getAbsolutePath());
        File fileC = c(file, ".dmp");
        fVar.f("Minidump file ".concat((fileC == null || !fileC.exists()) ? "does not exist" : "exists"));
        f.b bVar = new f.b();
        if (fileB.exists() && file.exists()) {
            File fileC2 = c(file, ".dmp");
            if (Build.VERSION.SDK_INT >= 31) {
                List historicalProcessExitReasons = ((ActivityManager) this.f22110a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = iVar.c(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                Iterator it = historicalProcessExitReasons.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoF = B.f(it.next());
                    if (applicationExitInfoF.getReason() == 5 && applicationExitInfoF.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfoF);
                    }
                }
                if (arrayList.isEmpty()) {
                    c2461cA = null;
                } else {
                    ApplicationExitInfo applicationExitInfoF2 = B.f(arrayList.get(0));
                    C2461c.b bVar2 = new C2461c.b();
                    bVar2.f21847d = applicationExitInfoF2.getImportance();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 4);
                    String processName = applicationExitInfoF2.getProcessName();
                    if (processName == null) {
                        throw new NullPointerException("Null processName");
                    }
                    bVar2.f21845b = processName;
                    bVar2.f21846c = applicationExitInfoF2.getReason();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 2);
                    bVar2.f21850g = applicationExitInfoF2.getTimestamp();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 32);
                    bVar2.f21844a = applicationExitInfoF2.getPid();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 1);
                    bVar2.f21848e = applicationExitInfoF2.getPss();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 8);
                    bVar2.f21849f = applicationExitInfoF2.getRss();
                    bVar2.f21853j = (byte) (bVar2.f21853j | 16);
                    try {
                        InputStream traceInputStream = applicationExitInfoF2.getTraceInputStream();
                        try {
                            strA = a(traceInputStream);
                            if (traceInputStream != null) {
                                traceInputStream.close();
                            }
                        } catch (Throwable th) {
                            if (traceInputStream != null) {
                                try {
                                    traceInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                        p293s7.f.f35828b.g("Failed to get input stream from ApplicationExitInfo", null);
                        strA = null;
                    }
                    bVar2.f21851h = strA;
                    c2461cA = bVar2.a();
                }
            } else {
                c2461cA = null;
            }
            bVar.f22124a = new f.c(fileC2, c2461cA);
            bVar.f22125b = c(fileB, ".device_info");
            bVar.f22126c = new File(fileB, "session.json");
            bVar.f22127d = new File(fileB, "app.json");
            bVar.f22128e = new File(fileB, "device.json");
            bVar.f22129f = new File(fileB, "os.json");
        }
        return new f(bVar);
    }

    public final void d(long j10, String str, String str2) throws Throwable {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", str2);
        map.put("started_at_seconds", Long.valueOf(j10));
        g(this.f22112c, str, new JSONObject(map).toString(), "session.json");
    }

    public final void e(String str, x7.e.a aVar) throws Throwable {
        String strA = aVar.a();
        String strE = aVar.e();
        String strF = aVar.f();
        String strD = aVar.d();
        int iB = aVar.b();
        String str2 = aVar.c().a().f35826a;
        String str3 = aVar.c().a().f35827b;
        HashMap map = new HashMap();
        map.put("app_identifier", strA);
        map.put("version_code", strE);
        map.put("version_name", strF);
        map.put("install_uuid", strD);
        map.put("delivery_mechanism", Integer.valueOf(iB));
        if (str2 == null) {
            str2 = "";
        }
        map.put("development_platform", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("development_platform_version", str3);
        g(this.f22112c, str, new JSONObject(map).toString(), "app.json");
    }

    public final void f(String str, x7.e.b bVar) throws Throwable {
        int iA = bVar.a();
        String strF = bVar.f();
        int iB = bVar.b();
        long jI = bVar.i();
        long jC = bVar.c();
        boolean zD = bVar.d();
        int iH = bVar.h();
        String strE = bVar.e();
        String strG = bVar.g();
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(iA));
        map.put("build_model", strF);
        map.put("available_processors", Integer.valueOf(iB));
        map.put("total_ram", Long.valueOf(jI));
        map.put("disk_space", Long.valueOf(jC));
        map.put("is_emulator", Boolean.valueOf(zD));
        map.put("state", Integer.valueOf(iH));
        map.put("build_manufacturer", strE);
        map.put("build_product", strG);
        g(this.f22112c, str, new JSONObject(map).toString(), "device.json");
    }

    public final void h(String str, x7.e.c cVar) throws Throwable {
        String strC = cVar.c();
        String strB = cVar.b();
        boolean zA = cVar.a();
        HashMap map = new HashMap();
        map.put("version", strC);
        map.put("build_version", strB);
        map.put("is_rooted", Boolean.valueOf(zA));
        g(this.f22112c, str, new JSONObject(map).toString(), "os.json");
    }
}
