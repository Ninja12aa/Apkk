package com.google.android.gms.internal.mlkit_vision_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
final class zzeh implements ObjectEncoder<zzgs> {
    static final zzeh zza = new zzeh();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("inferenceCommonLogEvent");
        zzag zzagVar = new zzag();
        zzagVar.zza(1);
        zzb = builder.withProperty(zzagVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("options");
        zzag zzagVar2 = new zzag();
        zzagVar2.zza(2);
        zzc = builder2.withProperty(zzagVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("inputLength");
        zzag zzagVar3 = new zzag();
        zzagVar3.zza(3);
        zzd = builder3.withProperty(zzagVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("outputLength");
        zzag zzagVar4 = new zzag();
        zzagVar4.zza(4);
        zze = builder4.withProperty(zzagVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("loadDictionaryErrorCode");
        zzag zzagVar5 = new zzag();
        zzagVar5.zza(5);
        zzf = builder5.withProperty(zzagVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("translateResultStatusCode");
        zzag zzagVar6 = new zzag();
        zzagVar6.zza(6);
        zzg = builder6.withProperty(zzagVar6.zzb()).build();
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("status");
        zzag zzagVar7 = new zzag();
        zzagVar7.zza(7);
        zzh = builder7.withProperty(zzagVar7.zzb()).build();
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("downloadHttpResponseCode");
        zzag zzagVar8 = new zzag();
        zzagVar8.zza(8);
        zzi = builder8.withProperty(zzagVar8.zzb()).build();
    }

    private zzeh() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        throw null;
    }
}
