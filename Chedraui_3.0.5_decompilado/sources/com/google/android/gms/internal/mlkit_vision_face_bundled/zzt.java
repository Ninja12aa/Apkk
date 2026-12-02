package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.net.Uri;
import androidx.collection.ArrayMap;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzt {
    private static final ArrayMap<String, Uri> zza = new ArrayMap<>();

    public static synchronized Uri zza(String str) {
        Uri uri;
        synchronized (zzt.class) {
            ArrayMap<String, Uri> arrayMap = zza;
            uri = arrayMap.get("com.google.android.gms.vision.sdk");
            if (uri == null) {
                String valueOf = String.valueOf(Uri.encode("com.google.android.gms.vision.sdk"));
                uri = Uri.parse(valueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(valueOf) : new String("content://com.google.android.gms.phenotype/"));
                arrayMap.put("com.google.android.gms.vision.sdk", uri);
            }
        }
        return uri;
    }
}
