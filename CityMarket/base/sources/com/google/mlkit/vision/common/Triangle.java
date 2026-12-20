package com.google.mlkit.vision.common;

import J5.A5;
import J5.C5;
import J5.F5;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.z8;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class Triangle<T> {
    private final C5 zza;

    public Triangle(@NonNull T t10, @NonNull T t11, @NonNull T t12) {
        A5 a10 = C5.f3426b;
        Object[] objArr = {t10, t11, t12};
        z8.k(3, objArr);
        this.zza = new F5(objArr, 3);
    }

    @NonNull
    public List<T> getAllPoints() {
        return this.zza;
    }
}
