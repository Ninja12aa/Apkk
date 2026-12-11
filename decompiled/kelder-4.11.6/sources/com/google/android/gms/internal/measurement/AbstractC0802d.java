package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0802d {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0812e f7285a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.measurement.e] */
    static {
        C0852i c0852i;
        String[] strArr = AbstractC0812e.f7302a;
        try {
            c0852i = AbstractC0862j.f7389a;
        } catch (NoClassDefFoundError unused) {
            c0852i = null;
        }
        if (c0852i == null) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < 3; i5++) {
                String str = strArr[i5];
                try {
                    c0852i = (AbstractC0812e) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    th = th;
                    sb.append('\n');
                    sb.append(str);
                    sb.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb.append(th);
                }
            }
            throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
        }
        f7285a = c0852i;
    }
}
