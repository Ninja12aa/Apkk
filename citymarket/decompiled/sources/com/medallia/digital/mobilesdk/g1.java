package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import com.genexus.android.websockets.WebSocketClient;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
abstract class g1<T> {
    g1() {
    }

    protected void a(boolean z10, String str) {
        if (z10) {
            z3.c(d() + " : Failed to " + str);
        }
    }

    protected abstract boolean a(Object... objArr);

    protected abstract long b();

    protected abstract ContentValues b(T t10);

    protected abstract T b(Object... objArr);

    protected abstract ArrayList<T> c(Object... objArr);

    protected abstract HashMap<String, String> c();

    protected boolean c(T t10) {
        boolean z10 = e1.a().getWritableDatabase().insert(d(), null, b((g1<T>) t10)) != -1;
        try {
            a(!z10, "insert - " + t10.getClass().getSimpleName());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return z10;
    }

    protected abstract String d();

    protected boolean d(T t10) {
        return true;
    }

    protected String e() {
        return null;
    }

    protected boolean a() {
        boolean z10 = e1.a().getWritableDatabase().delete(d(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, null) > 0;
        a(!z10, "delete all");
        return z10;
    }

    protected boolean a(T t10) {
        return true;
    }
}
