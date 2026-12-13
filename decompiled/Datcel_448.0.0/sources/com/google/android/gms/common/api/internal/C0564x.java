package com.google.android.gms.common.api.internal;

import android.app.AlertDialog;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0564x {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10078a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10079b;

    public C0564x(T t5, AlertDialog alertDialog) {
        this.f10078a = alertDialog;
        this.f10079b = t5;
    }

    public void a(Status status, boolean z8) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.f10078a;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.f10079b;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z8 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z8 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new com.google.android.gms.common.api.j(status));
            }
        }
    }

    public C0564x() {
        this.f10078a = Collections.synchronizedMap(new WeakHashMap());
        this.f10079b = Collections.synchronizedMap(new WeakHashMap());
    }
}
