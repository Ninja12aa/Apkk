package com.google.android.gms.internal.mlkit_vision_face;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
final class zzfs implements ObjectEncoder<zzix> {
    static final zzfs zza = new zzfs();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("options");
        zzch zzchVar = new zzch();
        zzchVar.zza(1);
        zzb = builder.withProperty(zzchVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("roughDownloadDurationMs");
        zzch zzchVar2 = new zzch();
        zzchVar2.zza(2);
        zzc = builder2.withProperty(zzchVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("errorCode");
        zzch zzchVar3 = new zzch();
        zzchVar3.zza(3);
        zzd = builder3.withProperty(zzchVar3.zzb()).build();
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("exactDownloadDurationMs");
        zzch zzchVar4 = new zzch();
        zzchVar4.zza(4);
        zze = builder4.withProperty(zzchVar4.zzb()).build();
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("downloadStatus");
        zzch zzchVar5 = new zzch();
        zzchVar5.zza(5);
        zzf = builder5.withProperty(zzchVar5.zzb()).build();
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("downloadFailureStatus");
        zzch zzchVar6 = new zzch();
        zzchVar6.zza(6);
        zzg = builder6.withProperty(zzchVar6.zzb()).build();
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("mddDownloadErrorCodes");
        zzch zzchVar7 = new zzch();
        zzchVar7.zza(7);
        zzh = builder7.withProperty(zzchVar7.zzb()).build();
    }

    private zzfs() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
