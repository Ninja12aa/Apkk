package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
final class zzgh implements ObjectEncoder<zzis> {
    static final zzgh zza = new zzgh();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;
    private static final FieldDescriptor zzk;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("durationMs");
        zzdi zzdiVar = new zzdi();
        zzdiVar.zza(1);
        zzb = builder.withProperty(zzdiVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzdi zzdiVar2 = new zzdi();
        zzdiVar2.zza(2);
        zzc = builder2.withProperty(zzdiVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzdi zzdiVar3 = new zzdi();
        zzdiVar3.zza(3);
        zzd = builder3.withProperty(zzdiVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("autoManageModelOnBackground");
        zzdi zzdiVar4 = new zzdi();
        zzdiVar4.zza(4);
        zze = builder4.withProperty(zzdiVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("autoManageModelOnLowMemory");
        zzdi zzdiVar5 = new zzdi();
        zzdiVar5.zza(5);
        zzf = builder5.withProperty(zzdiVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("isNnApiEnabled");
        zzdi zzdiVar6 = new zzdi();
        zzdiVar6.zza(6);
        zzg = builder6.withProperty(zzdiVar6.zzb()).build();
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("eventsCount");
        zzdi zzdiVar7 = new zzdi();
        zzdiVar7.zza(7);
        zzh = builder7.withProperty(zzdiVar7.zzb()).build();
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("otherErrors");
        zzdi zzdiVar8 = new zzdi();
        zzdiVar8.zza(8);
        zzi = builder8.withProperty(zzdiVar8.zzb()).build();
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("remoteConfigValueForAcceleration");
        zzdi zzdiVar9 = new zzdi();
        zzdiVar9.zza(9);
        zzj = builder9.withProperty(zzdiVar9.zzb()).build();
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("isAccelerated");
        zzdi zzdiVar10 = new zzdi();
        zzdiVar10.zza(10);
        zzk = builder10.withProperty(zzdiVar10.zzb()).build();
    }

    private zzgh() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        zzis zzisVar = (zzis) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzisVar.zza());
        objectEncoderContext2.add(zzc, zzisVar.zzb());
        objectEncoderContext2.add(zzd, zzisVar.zzc());
        objectEncoderContext2.add(zze, zzisVar.zzd());
        objectEncoderContext2.add(zzf, zzisVar.zze());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, (Object) null);
        objectEncoderContext2.add(zzj, (Object) null);
        objectEncoderContext2.add(zzk, (Object) null);
    }
}
