package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.D0;
import Q7.E;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzdg extends i implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzdt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzsp zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdg(zzdt zzdtVar, String str, long j9, zzsp zzspVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzc = zzdtVar;
        this.zzd = str;
        this.zze = j9;
        this.zzf = zzspVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzdg(this.zzc, this.zzd, this.zze, this.zzf, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdg) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzek zzu;
        zzen zzenVar;
        Exception e9;
        zzbd e10;
        D0 e11;
        zzbd zzs;
        zzbd zzs2;
        zzbd zzs3;
        a aVar = a.f168a;
        if (this.zzb != 0) {
            zzenVar = (zzen) this.zza;
            try {
                p8.a.B(obj);
            } catch (D0 e12) {
                e11 = e12;
                zzs3 = this.zzc.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                zzenVar.zzb(zzs3);
                throw zzs3;
            } catch (zzbd e13) {
                e10 = e13;
                zzs2 = this.zzc.zzs(e10, e10);
                zzenVar.zzb(zzs2);
                throw zzs2;
            } catch (Exception e14) {
                e9 = e14;
                zzs = this.zzc.zzs(e9, new zzbd(zzbb.zzc, zzba.zzZ, e9.getMessage()));
                zzenVar.zzb(zzs);
                throw zzs;
            }
        } else {
            p8.a.B(obj);
            zzu = this.zzc.zzu(this.zzd);
            zzen zzf = zzu.zzf(28);
            try {
                long j9 = this.zze;
                zzdf zzdfVar = new zzdf(this.zzc, this.zzf, zzf, null);
                this.zza = zzf;
                this.zzb = 1;
                Object y8 = E.y(j9, zzdfVar, this);
                if (y8 == aVar) {
                    return aVar;
                }
                zzenVar = zzf;
                obj = y8;
            } catch (D0 e15) {
                zzenVar = zzf;
                e11 = e15;
                zzs3 = this.zzc.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                zzenVar.zzb(zzs3);
                throw zzs3;
            } catch (zzbd e16) {
                zzenVar = zzf;
                e10 = e16;
                zzs2 = this.zzc.zzs(e10, e10);
                zzenVar.zzb(zzs2);
                throw zzs2;
            } catch (Exception e17) {
                zzenVar = zzf;
                e9 = e17;
                zzs = this.zzc.zzs(e9, new zzbd(zzbb.zzc, zzba.zzZ, e9.getMessage()));
                zzenVar.zzb(zzs);
                throw zzs;
            }
        }
        return (zzsr) obj;
    }
}
