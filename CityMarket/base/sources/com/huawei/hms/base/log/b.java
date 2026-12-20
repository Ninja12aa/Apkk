package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: LogAdaptor.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22670b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22669a = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f22671c = new c();

    public d a() {
        return this.f22671c;
    }

    public void a(int i10, String str, String str2) {
        try {
            try {
                if (a(i10)) {
                    e eVar = new e(8, this.f22670b, i10, str);
                    eVar.a(str2);
                    eVar.a((Throwable) null);
                    this.f22671c.a(eVar.c() + eVar.a(), i10, str, str2);
                }
            } catch (Throwable unused) {
            }
        } catch (OutOfMemoryError unused2) {
            Log.e("HMSSDK_LogAdaptor", "log happened OOM error.");
        }
    }

    public void a(Context context, int i10, String str) {
        this.f22669a = i10;
        this.f22670b = str;
        this.f22671c.a(context, "HMSCore");
    }

    public void a(d dVar) {
        this.f22671c = dVar;
    }

    public void a(String str, String str2) {
        try {
            try {
                e eVar = new e(8, this.f22670b, 4, str);
                eVar.a(str2);
                eVar.a((Throwable) null);
                this.f22671c.a(eVar.c() + '\n' + eVar.a(), 4, str, str2);
            } catch (Throwable unused) {
            }
        } catch (OutOfMemoryError unused2) {
            Log.e("HMSSDK_LogAdaptor", "log happened OOM error.");
        }
    }

    public boolean a(int i10) {
        return i10 >= this.f22669a;
    }

    public void b(int i10, String str, String str2, Throwable th) {
        try {
            try {
                if (a(i10)) {
                    e eVar = new e(8, this.f22670b, i10, str);
                    eVar.a(str2);
                    eVar.a(th);
                    String str3 = eVar.c() + eVar.a();
                    this.f22671c.a(str3, i10, str, str2 + '\n' + Log.getStackTraceString(th));
                }
            } catch (Throwable unused) {
            }
        } catch (OutOfMemoryError unused2) {
            Log.e("HMSSDK_LogAdaptor", "log happened OOM error.");
        }
    }
}
