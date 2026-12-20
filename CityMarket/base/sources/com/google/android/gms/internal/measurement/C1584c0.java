package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1584c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1618e0 f17928a;

    static {
        AbstractC1618e0 abstractC1618e0;
        String[] strArr = AbstractC1618e0.f17975a;
        try {
            abstractC1618e0 = C1753m0.f18151a;
        } catch (NoClassDefFoundError unused) {
            abstractC1618e0 = null;
        }
        if (abstractC1618e0 == null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 3; i10++) {
                String str = strArr[i10];
                try {
                    abstractC1618e0 = (AbstractC1618e0) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    th = th;
                    sb2.append('\n');
                    sb2.append(str);
                    sb2.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb2.append(th);
                }
            }
            throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
        }
        f17928a = abstractC1618e0;
    }
}
