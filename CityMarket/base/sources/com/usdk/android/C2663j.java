package com.usdk.android;

import android.util.Log;

/* JADX INFO: renamed from: com.usdk.android.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2663j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26216a;

    public C2663j(Class cls) {
        this.f26216a = cls.getSimpleName();
    }

    public final void a(String str) {
        Log.d(this.f26216a, str);
    }

    public final void b(String str, Throwable th) {
        Log.e(this.f26216a, str, th);
    }
}
