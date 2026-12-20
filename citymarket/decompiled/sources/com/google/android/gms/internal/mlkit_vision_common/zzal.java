package com.google.android.gms.internal.mlkit_vision_common;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.util.Map;

/* loaded from: classes.dex */
final /* synthetic */ class zzal implements ObjectEncoder {
    static final ObjectEncoder zza = new zzal();

    private zzal() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        zzam.zze((Map.Entry) obj, objectEncoderContext);
    }
}
