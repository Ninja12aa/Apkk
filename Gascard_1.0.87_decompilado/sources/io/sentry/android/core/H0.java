package io.sentry.android.core;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f8923a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f8924b;

    public H0(Integer num, Boolean bool) {
        this.f8923a = num;
        this.f8924b = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h0 = (H0) obj;
        if (!io.sentry.util.a.h(this.f8923a, h0.f8923a) || !io.sentry.util.a.h(this.f8924b, h0.f8924b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8923a, this.f8924b});
    }
}
