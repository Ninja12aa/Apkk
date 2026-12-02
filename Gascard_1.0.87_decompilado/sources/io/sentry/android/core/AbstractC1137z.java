package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1137z {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9461a;

    static {
        int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
        f9461a = iArr;
        try {
            iArr[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9461a[IConnectionStatusProvider.ConnectionStatus.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9461a[IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
