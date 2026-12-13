package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.InterfaceC0239s;
import android.webkit.WebView;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zziy extends i implements p {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzja zzf;
    final /* synthetic */ zzen zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziy(zzja zzjaVar, zzen zzenVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzf = zzjaVar;
        this.zzg = zzenVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zziy(this.zzf, this.zzg, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziy) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00d0, code lost:
    
        r8.zzg.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00d7, code lost:
    
        return x7.C1502k.f17666a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00bc, code lost:
    
        if (((Q7.C0240t) r9).i(r8) != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
    
        if (r9 != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r1 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x00be, code lost:
    
        r9 = r8.zzf.zzm();
        r1 = com.google.android.recaptcha.internal.zzje.zzc;
        r8.zze = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00cd, code lost:
    
        if (r9.zzc(r1, r8) != r0) goto L29;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzja zzjaVar;
        zzsc zzscVar;
        zzsc zzscVar2;
        zzsc zzscVar3;
        zzcg zzcgVar;
        zzja zzjaVar2;
        zzjh zzjhVar;
        zzjh zzjhVar2;
        zzsc zzscVar4;
        Object zzE;
        a aVar = a.f168a;
        int i9 = this.zze;
        if (i9 == 0) {
            p8.a.B(obj);
            zzjaVar = this.zzf;
            zzscVar = zzjaVar.zzf;
            if (zzscVar == null) {
                zzscVar = null;
            }
            zzscVar2 = this.zzf.zzf;
            if (zzscVar2 == null) {
                zzscVar2 = null;
            }
            zzcg zzcgVar2 = new zzcg(zzscVar2.zzf());
            zzja zzjaVar3 = this.zzf;
            this.zza = zzjaVar;
            this.zzb = zzjaVar;
            this.zzc = zzscVar;
            this.zzd = zzcgVar2;
            this.zze = 1;
            Object zzw = zzjaVar3.zzw(this);
            if (zzw != aVar) {
                zzscVar3 = zzscVar;
                obj = zzw;
                zzcgVar = zzcgVar2;
                zzjaVar2 = zzjaVar;
            }
            return aVar;
        }
        if (i9 != 1) {
            p8.a.B(obj);
            if (i9 != 2) {
            }
            new Integer(this.zzf.zzA().hashCode());
            InterfaceC0239s zzA = this.zzf.zzA();
            this.zze = 3;
        } else {
            zzcgVar = (zzcg) this.zzd;
            zzscVar3 = (zzsc) this.zzc;
            zzjaVar = (zzja) this.zzb;
            zzjaVar2 = (zzja) this.zza;
            p8.a.B(obj);
        }
        zzjaVar2.zzb = zzjaVar.zzC(zzscVar3, zzcgVar, (WebView) obj);
        new Integer(this.zzf.zzA().hashCode());
        zzjhVar = this.zzf.zzh;
        zzjhVar.zzd();
        zzjhVar2 = this.zzf.zzh;
        zzjhVar2.zze();
        zzja zzjaVar4 = this.zzf;
        zzscVar4 = zzjaVar4.zzf;
        if (zzscVar4 == null) {
            zzscVar4 = null;
        }
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = 2;
        zzE = zzjaVar4.zzE(zzscVar4, this);
    }
}
