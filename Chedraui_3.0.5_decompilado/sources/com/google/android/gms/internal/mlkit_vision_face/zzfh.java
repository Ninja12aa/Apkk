package com.google.android.gms.internal.mlkit_vision_face;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
final class zzfh implements ObjectEncoder<zzie> {
    static final zzfh zza = new zzfh();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("landmarkMode");
        zzch zzchVar = new zzch();
        zzchVar.zza(1);
        zzb = builder.withProperty(zzchVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("classificationMode");
        zzch zzchVar2 = new zzch();
        zzchVar2.zza(2);
        zzc = builder2.withProperty(zzchVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("performanceMode");
        zzch zzchVar3 = new zzch();
        zzchVar3.zza(3);
        zzd = builder3.withProperty(zzchVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("contourMode");
        zzch zzchVar4 = new zzch();
        zzchVar4.zza(4);
        zze = builder4.withProperty(zzchVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("isTrackingEnabled");
        zzch zzchVar5 = new zzch();
        zzchVar5.zza(5);
        zzf = builder5.withProperty(zzchVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("minFaceSize");
        zzch zzchVar6 = new zzch();
        zzchVar6.zza(6);
        zzg = builder6.withProperty(zzchVar6.zzb()).build();
    }

    private zzfh() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzie zzieVar = (zzie) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzieVar.zzc());
        objectEncoderContext2.add(zzc, zzieVar.zza());
        objectEncoderContext2.add(zzd, zzieVar.zzd());
        objectEncoderContext2.add(zze, zzieVar.zzb());
        objectEncoderContext2.add(zzf, zzieVar.zze());
        objectEncoderContext2.add(zzg, zzieVar.zzf());
    }
}
