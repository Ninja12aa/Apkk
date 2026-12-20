package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
final class zzew implements ObjectEncoder<zzea> {
    static final zzew zza = new zzew();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("errorCode");
        zzdi zzdiVar = new zzdi();
        zzdiVar.zza(1);
        zzb = builder.withProperty(zzdiVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("hasResult");
        zzdi zzdiVar2 = new zzdi();
        zzdiVar2.zza(2);
        zzc = builder2.withProperty(zzdiVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzdi zzdiVar3 = new zzdi();
        zzdiVar3.zza(3);
        zzd = builder3.withProperty(zzdiVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("imageInfo");
        zzdi zzdiVar4 = new zzdi();
        zzdiVar4.zza(4);
        zze = builder4.withProperty(zzdiVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("options");
        zzdi zzdiVar5 = new zzdi();
        zzdiVar5.zza(5);
        zzf = builder5.withProperty(zzdiVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("detectedBarcodeFormats");
        zzdi zzdiVar6 = new zzdi();
        zzdiVar6.zza(6);
        zzg = builder6.withProperty(zzdiVar6.zzb()).build();
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("detectedBarcodeValueTypes");
        zzdi zzdiVar7 = new zzdi();
        zzdiVar7.zza(7);
        zzh = builder7.withProperty(zzdiVar7.zzb()).build();
    }

    private zzew() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        zzea zzeaVar = (zzea) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzeaVar.zza());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, zzeaVar.zzb());
        objectEncoderContext2.add(zze, zzeaVar.zzc());
        objectEncoderContext2.add(zzf, zzeaVar.zzd());
        objectEncoderContext2.add(zzg, zzeaVar.zze());
        objectEncoderContext2.add(zzh, zzeaVar.zzf());
    }
}
