package io.reactivex.internal.functions;

import Ic.d;

/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0351a f29212a = new C0351a();

    /* JADX INFO: renamed from: io.reactivex.internal.functions.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ObjectHelper.java */
    public static final class C0351a implements d<Object, Object> {
    }

    private a() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void c(int i10, String str) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }

    public static void d(long j10, String str) {
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j10);
    }
}
