package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: LogRecord.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f22673a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f22677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22681i;

    public e(int i10, String str, int i11, String str2) {
        this.f22675c = "HMS";
        this.f22677e = 0L;
        this.f22678f = 0L;
        this.f22674b = str;
        this.f22676d = i11;
        if (str2 != null) {
            this.f22675c = str2;
        }
        this.f22677e = System.currentTimeMillis();
        Thread threadCurrentThread = Thread.currentThread();
        this.f22678f = threadCurrentThread.getId();
        this.f22680h = Process.myPid();
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        if (stackTrace.length > i10) {
            StackTraceElement stackTraceElement = stackTrace[i10];
            this.f22679g = stackTraceElement.getFileName();
            this.f22681i = stackTraceElement.getLineNumber();
        }
    }

    public static String a(int i10) {
        if (i10 == 3) {
            return "D";
        }
        if (i10 == 4) {
            return "I";
        }
        if (i10 != 5) {
            return i10 != 6 ? String.valueOf(i10) : "E";
        }
        return "W";
    }

    public <T> e a(T t10) {
        this.f22673a.append(t10);
        return this;
    }

    public e a(Throwable th) {
        a('\n').a(Log.getStackTraceString(th));
        return this;
    }

    public String a() {
        return " " + this.f22673a.toString();
    }

    public final void b(StringBuilder sb2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb2.append('[');
        sb2.append(simpleDateFormat.format(Long.valueOf(this.f22677e)));
        String strA = a(this.f22676d);
        sb2.append(' ');
        sb2.append(strA);
        sb2.append('/');
        sb2.append(this.f22675c);
        sb2.append('/');
        sb2.append(this.f22674b);
        sb2.append(' ');
        sb2.append(this.f22680h);
        sb2.append(':');
        sb2.append(this.f22678f);
        sb2.append(' ');
        sb2.append(this.f22679g);
        sb2.append(':');
        sb2.append(this.f22681i);
        sb2.append(']');
    }

    public String c() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        sb2.append(' ');
        sb2.append(this.f22673a.toString());
        return sb2.toString();
    }
}
