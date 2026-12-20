package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1603d2 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17955a;

    public C1603d2(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public C1603d2(String str) {
        super(str);
    }

    public C1603d2(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
