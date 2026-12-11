package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.UUID;

/* loaded from: classes.dex */
public final class D7 {

    /* renamed from: a, reason: collision with root package name */
    public final n3.w f6790a;

    /* renamed from: b, reason: collision with root package name */
    public final n3.w f6791b;

    /* renamed from: c, reason: collision with root package name */
    public final UUID f6792c;

    public D7(n3.w wVar, n3.w wVar2, UUID uuid) {
        this.f6790a = wVar;
        this.f6791b = wVar2;
        this.f6792c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D7)) {
            return false;
        }
        D7 d7 = (D7) obj;
        return this.f6790a.equals(d7.f6790a) && this.f6791b.equals(d7.f6791b) && this.f6792c.equals(d7.f6792c);
    }

    public final int hashCode() {
        return ((((((this.f6790a.hashCode() ^ 1000003) * 1000003) ^ this.f6791b.hashCode()) * 1000003) ^ this.f6792c.hashCode()) * 1000003) ^ ((int) (-4294967296L));
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.f6790a);
    }
}
