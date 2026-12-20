package com.google.android.gms.internal.mlkit_vision_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
final class zzdc implements ObjectEncoder<zzfh> {
    static final zzdc zza = new zzdc();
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
        zzag zzagVar = new zzag();
        zzagVar.zza(1);
        zzb = builder.withProperty(zzagVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzag zzagVar2 = new zzag();
        zzagVar2.zza(2);
        zzc = builder2.withProperty(zzagVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzag zzagVar3 = new zzag();
        zzagVar3.zza(3);
        zzd = builder3.withProperty(zzagVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("autoManageModelOnBackground");
        zzag zzagVar4 = new zzag();
        zzagVar4.zza(4);
        zze = builder4.withProperty(zzagVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("autoManageModelOnLowMemory");
        zzag zzagVar5 = new zzag();
        zzagVar5.zza(5);
        zzf = builder5.withProperty(zzagVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("isNnApiEnabled");
        zzag zzagVar6 = new zzag();
        zzagVar6.zza(6);
        zzg = builder6.withProperty(zzagVar6.zzb()).build();
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("eventsCount");
        zzag zzagVar7 = new zzag();
        zzagVar7.zza(7);
        zzh = builder7.withProperty(zzagVar7.zzb()).build();
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("otherErrors");
        zzag zzagVar8 = new zzag();
        zzagVar8.zza(8);
        zzi = builder8.withProperty(zzagVar8.zzb()).build();
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("remoteConfigValueForAcceleration");
        zzag zzagVar9 = new zzag();
        zzagVar9.zza(9);
        zzj = builder9.withProperty(zzagVar9.zzb()).build();
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("isAccelerated");
        zzag zzagVar10 = new zzag();
        zzagVar10.zza(10);
        zzk = builder10.withProperty(zzagVar10.zzb()).build();
    }

    private zzdc() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        throw null;
    }
}
