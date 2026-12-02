package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class U {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9007a;

    static {
        int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
        f9007a = iArr;
        try {
            iArr[IConnectionStatusProvider.ConnectionStatus.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9007a[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
