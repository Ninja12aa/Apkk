package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.common.collect.AbstractC2395t;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Yf {
    public abstract AbstractC2395t a();

    public abstract AbstractC2395t b();

    public abstract UUID c();

    public abstract long d();

    public final String toString() {
        return TextUtils.join(" -> ", a());
    }
}
