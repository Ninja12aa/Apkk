package com.google.common.base;

import java.util.logging.Logger;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f20535a = 0;

    /* JADX INFO: compiled from: Platform.java */
    public static final class b {
        private b() {
        }
    }

    static {
        Logger.getLogger(n.class.getName());
        new b();
    }

    private n() {
    }

    public static boolean a(String str) {
        return str == null || str.isEmpty();
    }
}
