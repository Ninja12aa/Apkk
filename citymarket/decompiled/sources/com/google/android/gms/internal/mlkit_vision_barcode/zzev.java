package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
final class zzev implements ObjectEncoder<zzeb> {
    static final zzev zza = new zzev();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("logEventKey");
        zzdi zzdiVar = new zzdi();
        zzdiVar.zza(1);
        zzb = builder.withProperty(zzdiVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("eventCount");
        zzdi zzdiVar2 = new zzdi();
        zzdiVar2.zza(2);
        zzc = builder2.withProperty(zzdiVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("inferenceDurationStats");
        zzdi zzdiVar3 = new zzdi();
        zzdiVar3.zza(3);
        zzd = builder3.withProperty(zzdiVar3.zzb()).build();
    }

    private zzev() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        zzeb zzebVar = (zzeb) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzebVar.zza());
        objectEncoderContext2.add(zzc, zzebVar.zzb());
        objectEncoderContext2.add(zzd, zzebVar.zzc());
    }
}
