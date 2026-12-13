package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzac extends i implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzae zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzae zzaeVar, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzc = zzaeVar;
        this.zzd = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzac(this.zzc, this.zzd, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzac) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r7 != r0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzy zzyVar;
        zzan zzanVar;
        String str;
        a aVar = a.f168a;
        zzen zzenVar = this.zzb;
        try {
        } catch (Exception e9) {
            zzenVar.zzb(new zzbd(zzbb.zzb, zzba.zzaa, e9.getMessage()));
            zzae zzaeVar = this.zzc;
            this.zza = zzaeVar;
            int i9 = 2;
            this.zzb = 2;
            if (e9 instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) e9).getErrorCode();
                if (errorCode == -100) {
                    i9 = 44;
                } else if (errorCode == -12) {
                    i9 = 39;
                } else if (errorCode == -3) {
                    i9 = 30;
                } else if (errorCode == -2) {
                    i9 = 29;
                } else if (errorCode != -1) {
                    switch (errorCode) {
                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                            i9 = 54;
                            break;
                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                            i9 = 53;
                            break;
                        case -17:
                            i9 = 52;
                            break;
                        case -16:
                            i9 = 43;
                            break;
                        case -15:
                            i9 = 42;
                            break;
                        case -14:
                            i9 = 41;
                            break;
                        default:
                            switch (errorCode) {
                                case -9:
                                    i9 = 36;
                                    break;
                                case -8:
                                    i9 = 35;
                                    break;
                                case -7:
                                    i9 = 34;
                                    break;
                                case -6:
                                    i9 = 33;
                                    break;
                                case -5:
                                    i9 = 32;
                                    break;
                            }
                    }
                } else {
                    i9 = 28;
                }
            } else {
                i9 = 45;
            }
            zztd zzf = zzte.zzf();
            zzf.zzq(i9);
            zzf.zzr(15);
            obj = zzf.zzk();
            if (obj != aVar) {
                zzyVar = zzaeVar;
            }
            return aVar;
        }
        if (zzenVar == 0) {
            p8.a.B(obj);
            zzen zzb = zzz.zzb(this.zzc, this.zzd);
            zzae zzaeVar2 = this.zzc;
            zzanVar = zzaeVar2.zzc;
            str = zzaeVar2.zze;
            this.zza = zzb;
            this.zzb = 1;
            obj = zzanVar.zzc(str, this);
            zzenVar = zzb;
        } else {
            if (zzenVar != 1) {
                zzyVar = (zzy) this.zza;
                p8.a.B(obj);
                int zza = zzyVar.zza();
                zztd zztdVar = (zztd) ((zzte) obj).zzr();
                zztdVar.zzf(zzyVar.zza());
                return new zzw(zza, (zzte) zztdVar.zzk());
            }
            zzen zzenVar2 = (zzen) this.zza;
            p8.a.B(obj);
            zzenVar = zzenVar2;
        }
        zzenVar.zza();
        zzae zzaeVar3 = this.zzc;
        zztf zzf2 = zzti.zzf();
        zztg zzf3 = zzth.zzf();
        zzf3.zzw((String) obj);
        zzf2.zzf((zzth) zzf3.zzk());
        return zzz.zza(zzaeVar3, (zzti) zzf2.zzk());
    }
}
