package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.medallia.digital.mobilesdk.j3;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzdo implements ObjectEncoderContext {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final ObjectEncoder<Map.Entry<Object, Object>> zzh;
    private OutputStream zzb;
    private final Map<Class<?>, ObjectEncoder<?>> zzc;
    private final Map<Class<?>, ValueEncoder<?>> zzd;
    private final ObjectEncoder<Object> zze;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("key");
        zzdi zzdiVar = new zzdi();
        zzdiVar.zza(1);
        zzf = builder.withProperty(zzdiVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("value");
        zzdi zzdiVar2 = new zzdi();
        zzdiVar2.zza(2);
        zzg = builder2.withProperty(zzdiVar2.zzb()).build();
        zzh = zzdn.zza;
    }

    zzdo(OutputStream outputStream, Map<Class<?>, ObjectEncoder<?>> map, Map<Class<?>, ValueEncoder<?>> map2, ObjectEncoder<Object> objectEncoder) {
        this.zzb = outputStream;
        this.zzc = map;
        this.zzd = map2;
        this.zze = objectEncoder;
    }

    static final /* synthetic */ void zze(Map.Entry entry, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(zzf, entry.getKey());
        objectEncoderContext.add(zzg, entry.getValue());
    }

    private final <T> zzdo zzf(ObjectEncoder<T> objectEncoder, FieldDescriptor fieldDescriptor, T t10) {
        long zzg2 = zzg(objectEncoder, t10);
        if (zzg2 == 0) {
            return this;
        }
        zzl((zzj(fieldDescriptor) << 3) | 2);
        zzm(zzg2);
        objectEncoder.encode(t10, this);
        return this;
    }

    private final <T> long zzg(ObjectEncoder<T> objectEncoder, T t10) {
        zzdj zzdjVar = new zzdj();
        try {
            OutputStream outputStream = this.zzb;
            this.zzb = zzdjVar;
            try {
                objectEncoder.encode(t10, this);
                this.zzb = outputStream;
                long zza2 = zzdjVar.zza();
                zzdjVar.close();
                return zza2;
            } catch (Throwable th) {
                this.zzb = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzdjVar.close();
            } catch (Throwable th3) {
                zzdg.zza(th2, th3);
            }
            throw th2;
        }
    }

    private final <T> zzdo zzh(ValueEncoder<T> valueEncoder, FieldDescriptor fieldDescriptor, T t10) {
        valueEncoder.encode(t10, new zzds(fieldDescriptor, this));
        return this;
    }

    private static ByteBuffer zzi(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static int zzj(FieldDescriptor fieldDescriptor) {
        zzdm zzdmVar = (zzdm) fieldDescriptor.getProperty(zzdm.class);
        if (zzdmVar != null) {
            return zzdmVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static zzdm zzk(FieldDescriptor fieldDescriptor) {
        zzdm zzdmVar = (zzdm) fieldDescriptor.getProperty(zzdm.class);
        if (zzdmVar != null) {
            return zzdmVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final void zzl(int i10) {
        while (true) {
            long j10 = i10 & (-128);
            OutputStream outputStream = this.zzb;
            if (j10 == 0) {
                outputStream.write(i10 & j3.f23712d);
                return;
            } else {
                outputStream.write((i10 & j3.f23712d) | 128);
                i10 >>>= 7;
            }
        }
    }

    private final void zzm(long j10) {
        while (true) {
            long j11 = (-128) & j10;
            OutputStream outputStream = this.zzb;
            if (j11 == 0) {
                outputStream.write(((int) j10) & j3.f23712d);
                return;
            } else {
                outputStream.write((((int) j10) & j3.f23712d) | 128);
                j10 >>>= 7;
            }
        }
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d10) {
        if (d10 == 0.0d) {
            return this;
        }
        zzl((zzj(fieldDescriptor) << 3) | 1);
        this.zzb.write(zzi(8).putDouble(d10).array());
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext inline(Object obj) {
        zzd(obj);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext nested(FieldDescriptor fieldDescriptor) {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    public final zzdo zza(FieldDescriptor fieldDescriptor, int i10) {
        if (i10 == 0) {
            return this;
        }
        zzdm zzk = zzk(fieldDescriptor);
        zzdl zzdlVar = zzdl.DEFAULT;
        int ordinal = zzk.zzb().ordinal();
        if (ordinal == 0) {
            zzl(zzk.zza() << 3);
            zzl(i10);
        } else if (ordinal == 1) {
            zzl(zzk.zza() << 3);
            zzl((i10 + i10) ^ (i10 >> 31));
        } else if (ordinal == 2) {
            zzl((zzk.zza() << 3) | 5);
            this.zzb.write(zzi(4).putInt(i10).array());
        }
        return this;
    }

    public final zzdo zzb(FieldDescriptor fieldDescriptor, long j10) {
        if (j10 == 0) {
            return this;
        }
        zzdm zzk = zzk(fieldDescriptor);
        zzdl zzdlVar = zzdl.DEFAULT;
        int ordinal = zzk.zzb().ordinal();
        if (ordinal == 0) {
            zzl(zzk.zza() << 3);
            zzm(j10);
        } else if (ordinal == 1) {
            zzl(zzk.zza() << 3);
            zzm((j10 >> 63) ^ (j10 + j10));
        } else if (ordinal == 2) {
            zzl((zzk.zza() << 3) | 1);
            this.zzb.write(zzi(8).putLong(j10).array());
        }
        return this;
    }

    public final zzdo zzc(FieldDescriptor fieldDescriptor, boolean z10) {
        if (!z10) {
            return this;
        }
        zza(fieldDescriptor, 1);
        return this;
    }

    final zzdo zzd(Object obj) {
        if (obj == null) {
            return this;
        }
        ObjectEncoder<?> objectEncoder = this.zzc.get(obj.getClass());
        if (objectEncoder != null) {
            objectEncoder.encode(obj, this);
            return this;
        }
        String valueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 15);
        sb2.append("No encoder for ");
        sb2.append(valueOf);
        throw new EncodingException(sb2.toString());
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        zzl((zzj(fieldDescriptor) << 3) | 5);
        this.zzb.write(zzi(4).putFloat(f10).array());
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext nested(String str) {
        return nested(FieldDescriptor.of(str));
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i10) {
        zza(fieldDescriptor, i10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j10) {
        zzb(fieldDescriptor, j10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == 0) {
                return this;
            }
            zzl((zzj(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(zza);
            zzl(bytes.length);
            this.zzb.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                add(fieldDescriptor, it.next());
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzf(zzh, fieldDescriptor, (Map.Entry) it2.next());
            }
            return this;
        }
        if (obj instanceof Double) {
            add(fieldDescriptor, ((Double) obj).doubleValue());
            return this;
        }
        if (obj instanceof Float) {
            add(fieldDescriptor, ((Float) obj).floatValue());
            return this;
        }
        if (obj instanceof Number) {
            zzb(fieldDescriptor, ((Number) obj).longValue());
            return this;
        }
        if (obj instanceof Boolean) {
            zzc(fieldDescriptor, ((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length == 0) {
                return this;
            }
            zzl((zzj(fieldDescriptor) << 3) | 2);
            zzl(length);
            this.zzb.write(bArr);
            return this;
        }
        ObjectEncoder<?> objectEncoder = this.zzc.get(obj.getClass());
        if (objectEncoder != null) {
            zzf(objectEncoder, fieldDescriptor, obj);
            return this;
        }
        ValueEncoder<?> valueEncoder = this.zzd.get(obj.getClass());
        if (valueEncoder != null) {
            zzh(valueEncoder, fieldDescriptor, obj);
            return this;
        }
        if (obj instanceof zzdk) {
            zza(fieldDescriptor, ((zzdk) obj).zza());
            return this;
        }
        if (obj instanceof Enum) {
            zza(fieldDescriptor, ((Enum) obj).ordinal());
            return this;
        }
        zzf(this.zze, fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z10) {
        zzc(fieldDescriptor, z10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, double d10) {
        add(FieldDescriptor.of(str), d10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, int i10) {
        zza(FieldDescriptor.of(str), i10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, long j10) {
        zzb(FieldDescriptor.of(str), j10);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, Object obj) {
        add(FieldDescriptor.of(str), obj);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, boolean z10) {
        zzc(FieldDescriptor.of(str), z10);
        return this;
    }
}
