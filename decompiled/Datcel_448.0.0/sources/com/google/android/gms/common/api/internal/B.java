package com.google.android.gms.common.api.internal;

import java.util.Arrays;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import u3.C1285d;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final C0542a f9997a;

    /* renamed from: b, reason: collision with root package name */
    public final C1285d f9998b;

    public /* synthetic */ B(C0542a c0542a, C1285d c1285d) {
        this.f9997a = c0542a;
        this.f9998b = c1285d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            B b9 = (B) obj;
            if (com.google.android.gms.common.internal.D.j(this.f9997a, b9.f9997a) && com.google.android.gms.common.internal.D.j(this.f9998b, b9.f9998b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9997a, this.f9998b});
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        mVar.s(this.f9997a, ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
        mVar.s(this.f9998b, "feature");
        return mVar.toString();
    }
}
