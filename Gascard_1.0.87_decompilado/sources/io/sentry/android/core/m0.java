package io.sentry.android.core;

import io.sentry.ProfileLifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9325a;

    static {
        int[] iArr = new int[ProfileLifecycle.values().length];
        f9325a = iArr;
        try {
            iArr[ProfileLifecycle.TRACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9325a[ProfileLifecycle.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
