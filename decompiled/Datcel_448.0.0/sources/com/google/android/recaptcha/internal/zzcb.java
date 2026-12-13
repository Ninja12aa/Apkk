package com.google.android.recaptcha.internal;

import Z7.a;
import Z7.d;
import kotlin.jvm.internal.k;
import x7.C1502k;
import y7.f;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzcb {
    private Object zza;
    private final a zzb = new d();

    public zzcb(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r5v7, types: [Z7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, InterfaceC1572f interfaceC1572f) {
        zzby zzbyVar;
        int i9;
        d dVar;
        zzcb zzcbVar;
        try {
            if (interfaceC1572f instanceof zzby) {
                zzbyVar = (zzby) interfaceC1572f;
                int i10 = zzbyVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzbyVar.zzd = i10 - Integer.MIN_VALUE;
                    Object obj2 = zzbyVar.zzb;
                    A7.a aVar = A7.a.f168a;
                    i9 = zzbyVar.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj2);
                        a aVar2 = this.zzb;
                        zzbyVar.zze = this;
                        zzbyVar.zzf = (zzje) obj;
                        zzbyVar.zza = aVar2;
                        zzbyVar.zzd = 1;
                        dVar = (d) aVar2;
                        if (dVar.c(zzbyVar) == aVar) {
                            return aVar;
                        }
                        zzcbVar = this;
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r52 = (a) zzbyVar.zza;
                        zzje zzjeVar = zzbyVar.zzf;
                        zzcbVar = zzbyVar.zze;
                        p8.a.B(obj2);
                        dVar = r52;
                        obj = zzjeVar;
                    }
                    return Boolean.valueOf(k.a(zzcbVar.zza, obj));
                }
            }
            return Boolean.valueOf(k.a(zzcbVar.zza, obj));
        } finally {
            dVar.e(null);
        }
        zzbyVar = new zzby(this, interfaceC1572f);
        Object obj22 = zzbyVar.zzb;
        A7.a aVar3 = A7.a.f168a;
        i9 = zzbyVar.zzd;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r5v7, types: [Z7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, InterfaceC1572f interfaceC1572f) {
        zzbz zzbzVar;
        int i9;
        d dVar;
        zzcb zzcbVar;
        try {
            if (interfaceC1572f instanceof zzbz) {
                zzbzVar = (zzbz) interfaceC1572f;
                int i10 = zzbzVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzbzVar.zzd = i10 - Integer.MIN_VALUE;
                    Object obj = zzbzVar.zzb;
                    A7.a aVar = A7.a.f168a;
                    i9 = zzbzVar.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        a aVar2 = this.zzb;
                        zzbzVar.zze = this;
                        zzbzVar.zzf = (zzje[]) objArr;
                        zzbzVar.zza = aVar2;
                        zzbzVar.zzd = 1;
                        dVar = (d) aVar2;
                        if (dVar.c(zzbzVar) == aVar) {
                            return aVar;
                        }
                        zzcbVar = this;
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r52 = (a) zzbzVar.zza;
                        zzje[] zzjeVarArr = zzbzVar.zzf;
                        zzcbVar = zzbzVar.zze;
                        p8.a.B(obj);
                        dVar = r52;
                        objArr = zzjeVarArr;
                    }
                    return Boolean.valueOf(f.z(objArr, zzcbVar.zza));
                }
            }
            return Boolean.valueOf(f.z(objArr, zzcbVar.zza));
        } finally {
            dVar.e(null);
        }
        zzbzVar = new zzbz(this, interfaceC1572f);
        Object obj2 = zzbzVar.zzb;
        A7.a aVar3 = A7.a.f168a;
        i9 = zzbzVar.zzd;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r5v6, types: [Z7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, InterfaceC1572f interfaceC1572f) {
        zzca zzcaVar;
        int i9;
        d dVar;
        zzcb zzcbVar;
        try {
            if (interfaceC1572f instanceof zzca) {
                zzcaVar = (zzca) interfaceC1572f;
                int i10 = zzcaVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzcaVar.zzd = i10 - Integer.MIN_VALUE;
                    Object obj2 = zzcaVar.zzb;
                    A7.a aVar = A7.a.f168a;
                    i9 = zzcaVar.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj2);
                        a aVar2 = this.zzb;
                        zzcaVar.zze = this;
                        zzcaVar.zzf = (zzje) obj;
                        zzcaVar.zza = aVar2;
                        zzcaVar.zzd = 1;
                        dVar = (d) aVar2;
                        if (dVar.c(zzcaVar) == aVar) {
                            return aVar;
                        }
                        zzcbVar = this;
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r52 = (a) zzcaVar.zza;
                        zzje zzjeVar = zzcaVar.zzf;
                        zzcbVar = zzcaVar.zze;
                        p8.a.B(obj2);
                        dVar = r52;
                        obj = zzjeVar;
                    }
                    zzcbVar.zza = obj;
                    dVar.e(null);
                    return C1502k.f17666a;
                }
            }
            zzcbVar.zza = obj;
            dVar.e(null);
            return C1502k.f17666a;
        } catch (Throwable th) {
            dVar.e(null);
            throw th;
        }
        zzcaVar = new zzca(this, interfaceC1572f);
        Object obj22 = zzcaVar.zzb;
        A7.a aVar3 = A7.a.f168a;
        i9 = zzcaVar.zzd;
        if (i9 != 0) {
        }
    }
}
