package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class S6 {

    /* renamed from: a, reason: collision with root package name */
    public static final R6 f7115a;

    static {
        R6 r6;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Iterator it = Arrays.asList(new R6[0]).iterator();
                if (it.hasNext()) {
                    r6 = (R6) it.next();
                    X2.E4.i(!it.hasNext(), "Expected at most one FlagsService");
                } else {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    r6 = new R6();
                }
                f7115a = r6;
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
