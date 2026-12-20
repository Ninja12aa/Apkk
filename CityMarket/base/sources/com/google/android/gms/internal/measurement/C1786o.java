package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1786o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f18190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18193e;

    public C1786o(String str, Class cls, boolean z10) {
        this(str, cls, z10, true);
    }

    private C1786o(String str, Class cls, boolean z10, boolean z11) {
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
            throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(str));
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt2 = str.charAt(i10);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < '0' || cCharAt2 > '9') && cCharAt2 != '_'))) {
                throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
            }
        }
        this.f18189a = str;
        this.f18190b = cls;
        this.f18191c = z10;
        this.f18192d = z11;
        int iIdentityHashCode = System.identityHashCode(this);
        long j10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            j10 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.f18193e = j10;
    }

    public static C1786o c(Class cls, String str) {
        return new C1786o(str, cls, false, false);
    }

    public void a(Iterator it, InterfaceC1769n interfaceC1769n) {
        while (it.hasNext()) {
            b(it.next(), interfaceC1769n);
        }
    }

    public void b(Object obj, InterfaceC1769n interfaceC1769n) {
        interfaceC1769n.a(obj, this.f18189a);
    }

    public final String toString() {
        String name = getClass().getName();
        String name2 = this.f18190b.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.f18189a;
        StringBuilder sb2 = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        sb2.append(name);
        sb2.append('/');
        sb2.append(str);
        sb2.append('[');
        return p183l7.h.h(sb2, name2, ']');
    }
}
