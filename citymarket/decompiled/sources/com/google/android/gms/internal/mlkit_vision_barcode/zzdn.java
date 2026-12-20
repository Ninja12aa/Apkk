package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.util.Map;

/* loaded from: classes.dex */
final /* synthetic */ class zzdn implements ObjectEncoder {
    static final ObjectEncoder zza = new zzdn();

    private zzdn() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        zzdo.zze((Map.Entry) obj, objectEncoderContext);
    }
}
