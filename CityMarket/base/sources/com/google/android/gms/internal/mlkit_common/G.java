package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f18636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f18637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G7.d f18638c;

    public G(Map map, Map map2, G7.d dVar) {
        this.f18636a = map;
        this.f18637b = map2;
        this.f18638c = dVar;
    }

    @NonNull
    public final byte[] a(@NonNull F5 f10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            D d10 = new D(byteArrayOutputStream, this.f18636a, this.f18637b, this.f18638c);
            G7.d dVar = (G7.d) d10.f18588b.get(F5.class);
            if (dVar == null) {
                throw new G7.b("No encoder for ".concat(String.valueOf(F5.class)));
            }
            dVar.encode(f10, d10);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        }
    }
}
