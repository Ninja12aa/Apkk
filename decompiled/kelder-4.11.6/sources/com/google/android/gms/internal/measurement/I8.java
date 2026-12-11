package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class I8 {

    /* renamed from: e, reason: collision with root package name */
    public static final G8 f6895e = new G8(0);

    /* renamed from: f, reason: collision with root package name */
    public static final H8 f6896f = new H8(0);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6897a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6898b;

    /* renamed from: c, reason: collision with root package name */
    public final G8 f6899c;

    /* renamed from: d, reason: collision with root package name */
    public H8 f6900d;

    public I8(I8 i8) {
        HashMap hashMap = new HashMap();
        this.f6897a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f6898b = hashMap2;
        hashMap.putAll(i8.f6897a);
        hashMap2.putAll(i8.f6898b);
        this.f6899c = i8.f6899c;
        this.f6900d = i8.f6900d;
    }

    public void a(r8 r8Var, Object obj, D8 d8) {
        G8 g8 = (G8) this.f6897a.get(r8Var);
        if (g8 != null) {
            g8.a(r8Var, obj, d8);
        } else {
            this.f6899c.a(r8Var, obj, d8);
        }
    }

    public void b(r8 r8Var, Iterator it, D8 d8) {
        H8 h8 = (H8) this.f6898b.get(r8Var);
        if (h8 != null) {
            h8.a(r8Var, it, d8);
            return;
        }
        H8 h82 = this.f6900d;
        if (h82 != null && !this.f6897a.containsKey(r8Var)) {
            h82.a(r8Var, it, d8);
        } else {
            while (it.hasNext()) {
                a(r8Var, it.next(), d8);
            }
        }
    }

    public /* synthetic */ I8() {
        G8 g8 = AbstractC0801c8.f7283a;
        this.f6897a = new HashMap();
        this.f6898b = new HashMap();
        this.f6900d = null;
        this.f6899c = g8;
    }
}
