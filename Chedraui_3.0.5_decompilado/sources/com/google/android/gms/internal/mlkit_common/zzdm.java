package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
final class zzdm implements ObjectEncoder<zzgd> {
    static final zzdm zza = new zzdm();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("modelType");
        zzas zzasVar = new zzas();
        zzasVar.zza(1);
        zzb = builder.withProperty(zzasVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("isSuccessful");
        zzas zzasVar2 = new zzas();
        zzasVar2.zza(2);
        zzc = builder2.withProperty(zzasVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("modelName");
        zzas zzasVar3 = new zzas();
        zzasVar3.zza(3);
        zzd = builder3.withProperty(zzasVar3.zzb()).build();
    }

    private zzdm() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzgd zzgdVar = (zzgd) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzgdVar.zza());
        objectEncoderContext2.add(zzc, zzgdVar.zzb());
        objectEncoderContext2.add(zzd, (Object) null);
    }
}
