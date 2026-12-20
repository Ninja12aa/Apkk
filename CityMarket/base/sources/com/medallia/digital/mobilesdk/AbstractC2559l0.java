package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2559l0<T> {
    public void a(boolean z10, String str) {
        if (z10) {
            J1.c(Dc.a.m(new StringBuilder(), d(), " : Failed to ", str));
        }
    }

    public boolean a() {
        boolean z10 = C2541i0.a().getWritableDatabase().delete(d(), "1", null) > 0;
        a(!z10, "delete all");
        return z10;
    }

    public boolean a(T t10) {
        return true;
    }

    public abstract boolean a(Object... objArr);

    public abstract long b();

    public abstract ContentValues b(T t10);

    public abstract T b(Object... objArr);

    public abstract ArrayList<T> c(Object... objArr);

    public abstract HashMap<String, String> c();

    public boolean c(T t10) {
        boolean z10 = C2541i0.a().getWritableDatabase().insert(d(), null, b(t10)) != -1;
        try {
            a(!z10, "insert - ".concat(t10.getClass().getSimpleName()));
            return z10;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return z10;
        }
    }

    public abstract String d();

    public boolean d(T t10) {
        return true;
    }

    public String e() {
        return null;
    }
}
