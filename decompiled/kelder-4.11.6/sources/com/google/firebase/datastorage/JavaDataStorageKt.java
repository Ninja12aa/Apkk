package com.google.firebase.datastorage;

import G0.e;
import G0.g;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(g gVar, e key, T t3) {
        l.f(gVar, "<this>");
        l.f(key, "key");
        T t6 = (T) gVar.b(key);
        return t6 == null ? t3 : t6;
    }
}
