package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f21495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21496h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f21498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2433a f21499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C7.d f21500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.firebase.crashlytics.internal.settings.i f21501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p293s7.h f21502f = p293s7.h.f35830a;

    static {
        HashMap map = new HashMap();
        f21495g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f21496h = "Crashlytics Android SDK/21.0.1";
    }

    public D(Context context, M m10, C2433a c2433a, C7.d dVar, com.google.firebase.crashlytics.internal.settings.i iVar) {
        this.f21497a = context;
        this.f21498b = m10;
        this.f21499c = c2433a;
        this.f21500d = dVar;
        this.f21501e = iVar;
    }

    public static CrashlyticsReport.f.d.a.b.c c(C7.e eVar, int i10) {
        String str = eVar.f1001b;
        int i11 = 0;
        StackTraceElement[] stackTraceElementArr = eVar.f1002c;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C7.e eVar2 = eVar.f1003d;
        if (i10 >= 8) {
            for (C7.e eVar3 = eVar2; eVar3 != null; eVar3 = eVar3.f1003d) {
                i11++;
            }
        }
        com.google.firebase.crashlytics.internal.model.r.b bVar = new com.google.firebase.crashlytics.internal.model.r.b();
        if (str == null) {
            throw new NullPointerException("Null type");
        }
        bVar.f21994a = str;
        bVar.f21995b = eVar.f1000a;
        List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> listD = d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        bVar.f21996c = listD;
        bVar.f21998e = i11;
        bVar.f21999f = (byte) (bVar.f21999f | 1);
        if (eVar2 != null && i11 == 0) {
            bVar.f21997d = c(eVar2, i10 + 1);
        }
        return bVar.a();
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            com.google.firebase.crashlytics.internal.model.u.b bVar = new com.google.firebase.crashlytics.internal.model.u.b();
            bVar.f22023e = i10;
            bVar.f22024f = (byte) (bVar.f22024f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            bVar.f22019a = jMax;
            byte b10 = (byte) (bVar.f22024f | 1);
            bVar.f22024f = b10;
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            bVar.f22020b = str;
            bVar.f22021c = fileName;
            bVar.f22022d = lineNumber;
            bVar.f22024f = (byte) (b10 | 2);
            arrayList.add(bVar.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List<CrashlyticsReport.f.d.a.b.AbstractC0255a> a() {
        com.google.firebase.crashlytics.internal.model.q.b bVar = new com.google.firebase.crashlytics.internal.model.q.b();
        bVar.f21984a = 0L;
        byte b10 = (byte) (bVar.f21988e | 1);
        bVar.f21985b = 0L;
        bVar.f21988e = (byte) (b10 | 2);
        C2433a c2433a = this.f21499c;
        String str = c2433a.f21561e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        bVar.f21986c = str;
        bVar.f21987d = c2433a.f21558b;
        return Collections.singletonList(bVar.a());
    }

    public final CrashlyticsReport.f.d.c b(int i10) {
        int i11;
        Context context = this.f21497a;
        C2437e c2437eA = C2437e.a(context);
        Float f10 = c2437eA.f21572a;
        Double dValueOf = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        if (!c2437eA.f21573b || f10 == null) {
            i11 = 1;
        } else {
            i11 = ((double) f10.floatValue()) < 0.99d ? 2 : 3;
        }
        boolean z10 = false;
        if (!CommonUtils.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z10 = true;
        }
        long jA = CommonUtils.a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j10 = jA - memoryInfo.availMem;
        if (j10 <= 0) {
            j10 = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        com.google.firebase.crashlytics.internal.model.w.b bVar = new com.google.firebase.crashlytics.internal.model.w.b();
        bVar.f22040a = dValueOf;
        bVar.f22041b = i11;
        byte b10 = (byte) (bVar.f22046g | 1);
        bVar.f22042c = z10;
        bVar.f22043d = i10;
        bVar.f22044e = j10;
        bVar.f22045f = blockCount;
        bVar.f22046g = (byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16);
        return bVar.a();
    }
}
