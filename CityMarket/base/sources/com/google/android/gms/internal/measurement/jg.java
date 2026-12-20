package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.InterfaceC1735l;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class jg<API extends InterfaceC1735l<API>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f18108a;

    public jg(F f10) {
        this.f18108a = f10;
    }

    public static void a(String str, AbstractC1583c abstractC1583c) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(abstractC1583c.f17922b))));
        sb2.append(": logging error [");
        AbstractC1634f abstractC1634f = abstractC1583c.f17924d;
        if (abstractC1634f == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        B8.h.A(1, abstractC1634f, sb2);
        sb2.append("]: ");
        sb2.append(str);
        PrintStream printStream = System.err;
        printStream.println(sb2);
        printStream.flush();
    }
}
