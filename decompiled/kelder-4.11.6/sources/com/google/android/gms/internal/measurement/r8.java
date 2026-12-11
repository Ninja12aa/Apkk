package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.util.Iterator;

/* loaded from: classes.dex */
public class r8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7537a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f7538b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7539c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7540d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7541e;

    public r8(String str, Class cls, boolean z2, boolean z6) {
        char charAt = str.charAt(0);
        if ((charAt < 'a' || charAt > 'z') && (charAt < 'A' || charAt > 'Z')) {
            throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(str));
        }
        for (int i5 = 1; i5 < str.length(); i5++) {
            char charAt2 = str.charAt(i5);
            if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && ((charAt2 < '0' || charAt2 > '9') && charAt2 != '_'))) {
                throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
            }
        }
        this.f7537a = str;
        this.f7538b = cls;
        this.f7539c = z2;
        this.f7540d = z6;
        int identityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i6 = 0; i6 < 5; i6++) {
            j |= 1 << (identityHashCode & 63);
            identityHashCode >>>= 6;
        }
        this.f7541e = j;
    }

    public void a(Iterator it, q8 q8Var) {
        while (it.hasNext()) {
            b(it.next(), q8Var);
        }
    }

    public void b(Object obj, q8 q8Var) {
        ((D8) q8Var).a(obj, this.f7537a);
    }

    public final String toString() {
        String name = getClass().getName();
        String name2 = this.f7538b.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.f7537a;
        StringBuilder sb = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        sb.append(name);
        sb.append("/");
        sb.append(str);
        sb.append("[");
        return AbstractC0020i.m(sb, name2, "]");
    }
}
