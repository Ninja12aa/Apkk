package com.genexus.android.core.activities;

import android.content.Intent;
import android.util.Pair;
import com.google.android.gms.actions.SearchIntents;

/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static e3.b0 f6607a;

    /* renamed from: b, reason: collision with root package name */
    private static int f6608b;

    /* renamed from: c, reason: collision with root package name */
    private static String f6609c;

    static Pair a(b bVar) {
        d4.k o10;
        Pair pair = (f6608b == 0 || !u3.g0.f34473r.i(f6609c) || (o10 = bVar.o(f6608b)) == null) ? null : new Pair(o10, f6609c);
        f6609c = null;
        return pair;
    }

    public static e3.b0 b() {
        return f6607a;
    }

    static void c(Intent intent) {
        f6609c = intent.getStringExtra(SearchIntents.EXTRA_QUERY);
    }

    static void d(d4.k kVar) {
        f6607a = kVar.getDefinition();
        f6608b = kVar.getId();
    }
}
