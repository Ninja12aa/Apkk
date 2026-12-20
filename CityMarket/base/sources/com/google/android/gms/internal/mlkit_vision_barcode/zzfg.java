package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.b;
import G7.c;
import G7.d;
import G7.e;
import G7.f;
import androidx.annotation.NonNull;
import androidx.camera.camera2.pipe.internal.j;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzfg implements e {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final c zzb = j.g(1, new c.b(Constants.KEY));
    private static final c zzc = j.g(2, new c.b("value"));
    private static final d zzd = new d() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzff
        @Override // G7.a
        public final void encode(Object obj, e eVar) {
            zzfg.zzg((Map.Entry) obj, eVar);
        }
    };
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final d zzh;
    private final zzfk zzi = new zzfk(this);

    public zzfg(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.zze = outputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = dVar;
    }

    public static /* synthetic */ void zzg(Map.Entry entry, e eVar) {
        eVar.add(zzb, entry.getKey());
        eVar.add(zzc, entry.getValue());
    }

    private static int zzh(c cVar) {
        zzfe zzfeVar = (zzfe) cVar.b(zzfe.class);
        if (zzfeVar != null) {
            return zzfeVar.zza();
        }
        throw new b("Field has no @Protobuf config");
    }

    private final long zzi(d dVar, Object obj) throws IOException {
        zzfb zzfbVar = new zzfb();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzfbVar;
            try {
                dVar.encode(obj, this);
                this.zze = outputStream;
                long jZza = zzfbVar.zza();
                zzfbVar.close();
                return jZza;
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzfbVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static zzfe zzj(c cVar) {
        zzfe zzfeVar = (zzfe) cVar.b(zzfe.class);
        if (zzfeVar != null) {
            return zzfeVar;
        }
        throw new b("Field has no @Protobuf config");
    }

    private final zzfg zzk(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jZzi = zzi(dVar, obj);
        if (z10 && jZzi == 0) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 2);
        zzo(jZzi);
        dVar.encode(obj, this);
        return this;
    }

    private final zzfg zzl(f fVar, c cVar, Object obj, boolean z10) {
        this.zzi.zza(cVar, z10);
        fVar.encode(obj, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int i10) throws IOException {
        while (true) {
            int i11 = i10 & 127;
            if ((i10 & (-128)) == 0) {
                this.zze.write(i11);
                return;
            } else {
                this.zze.write(i11 | 128);
                i10 >>>= 7;
            }
        }
    }

    private final void zzo(long j10) throws IOException {
        while (true) {
            int i10 = ((int) j10) & 127;
            if (((-128) & j10) == 0) {
                this.zze.write(i10);
                return;
            } else {
                this.zze.write(i10 | 128);
                j10 >>>= 7;
            }
        }
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, double d10) throws IOException {
        zza(cVar, d10, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull c cVar, float f10) throws IOException {
        zzb(cVar, f10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ e add(@NonNull c cVar, int i10) throws IOException {
        zzd(cVar, i10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ e add(@NonNull c cVar, long j10) throws IOException {
        zze(cVar, j10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, Object obj) throws IOException {
        zzc(cVar, obj, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ e add(@NonNull c cVar, boolean z10) throws IOException {
        zzd(cVar, z10 ? 1 : 0, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull String str, double d10) throws IOException {
        zza(c.c(str), d10, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull String str, int i10) throws IOException {
        zzd(c.c(str), i10, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull String str, long j10) throws IOException {
        zze(c.c(str), j10, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull String str, Object obj) throws IOException {
        zzc(c.c(str), obj, true);
        return this;
    }

    @NonNull
    public final e add(@NonNull String str, boolean z10) throws IOException {
        zzd(c.c(str), z10 ? 1 : 0, true);
        return this;
    }

    @NonNull
    public final e inline(Object obj) {
        zzf(obj);
        return this;
    }

    @NonNull
    public final e nested(@NonNull c cVar) {
        throw new b("nested() is not implemented for protobuf encoding.");
    }

    @NonNull
    public final e nested(@NonNull String str) {
        return nested(c.c(str));
    }

    public final e zza(@NonNull c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 1);
        this.zze.write(zzm(8).putDouble(d10).array());
        return this;
    }

    public final e zzb(@NonNull c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 5);
        this.zze.write(zzm(4).putFloat(f10).array());
        return this;
    }

    public final e zzc(@NonNull c cVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    zzn((zzh(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(zza);
                    zzn(bytes.length);
                    this.zze.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    zzc(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    zzk(zzd, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    zza(cVar, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    zzb(cVar, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    zze(cVar, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    zzd(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    d dVar = (d) this.zzf.get(obj.getClass());
                    if (dVar != null) {
                        zzk(dVar, cVar, obj, z10);
                        return this;
                    }
                    f fVar = (f) this.zzg.get(obj.getClass());
                    if (fVar != null) {
                        zzl(fVar, cVar, obj, z10);
                        return this;
                    }
                    if (obj instanceof zzfc) {
                        zzd(cVar, ((zzfc) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        zzd(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    zzk(this.zzh, cVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    zzn((zzh(cVar) << 3) | 2);
                    zzn(bArr.length);
                    this.zze.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final zzfg zzd(@NonNull c cVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            zzfe zzfeVarZzj = zzj(cVar);
            int iOrdinal = zzfeVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzfeVarZzj.zza() << 3);
                zzn(i10);
            } else if (iOrdinal == 1) {
                zzn(zzfeVarZzj.zza() << 3);
                zzn((i10 + i10) ^ (i10 >> 31));
            } else if (iOrdinal == 2) {
                zzn((zzfeVarZzj.zza() << 3) | 5);
                this.zze.write(zzm(4).putInt(i10).array());
            }
        }
        return this;
    }

    public final zzfg zze(@NonNull c cVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            zzfe zzfeVarZzj = zzj(cVar);
            int iOrdinal = zzfeVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzfeVarZzj.zza() << 3);
                zzo(j10);
            } else if (iOrdinal == 1) {
                zzn(zzfeVarZzj.zza() << 3);
                zzo((j10 >> 63) ^ (j10 + j10));
            } else if (iOrdinal == 2) {
                zzn((zzfeVarZzj.zza() << 3) | 1);
                this.zze.write(zzm(8).putLong(j10).array());
            }
        }
        return this;
    }

    public final zzfg zzf(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.zzf.get(obj.getClass());
        if (dVar == null) {
            throw new b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.encode(obj, this);
        return this;
    }
}
