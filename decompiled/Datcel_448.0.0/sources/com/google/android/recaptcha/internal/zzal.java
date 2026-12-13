package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.C0240t;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.jvm.internal.r;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzal extends i implements p {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzan zzd;
    final /* synthetic */ zzen zze;
    final /* synthetic */ r zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzan zzanVar, zzen zzenVar, r rVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzd = zzanVar;
        this.zze = zzenVar;
        this.zzf = rVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzal(this.zzd, this.zze, this.zzf, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzal) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        if (Q7.E.f(r4, r7) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (r8 != r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024 A[Catch: Exception -> 0x001a, TRY_ENTER, TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0024, B:10:0x0030, B:38:0x0016), top: B:37:0x0016 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0049 -> B:7:0x0022). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007c -> B:5:0x0011). Please report as a decompilation issue!!! */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j9;
        boolean z8;
        boolean z9;
        int errorCode;
        a aVar = a.f168a;
        int i9 = this.zzc;
        if (i9 == 0) {
            p8.a.B(obj);
            j9 = 1000;
            z8 = true;
            if (!z8) {
            }
        } else if (i9 != 1) {
            z9 = this.zzb;
            j9 = this.zza;
            p8.a.B(obj);
            z8 = z9;
            j9 += j9;
            if (!z8) {
                return C1502k.f17666a;
            }
            zzan zzanVar = this.zzd;
            this.zza = j9;
            this.zzc = 1;
            obj = zzanVar.zzi(this);
        } else {
            j9 = this.zza;
            try {
                p8.a.B(obj);
            } catch (Exception e9) {
                this.zzf.f13730a = e9;
                z9 = (e9 instanceof StandardIntegrityException) && ((errorCode = ((StandardIntegrityException) e9).getErrorCode()) == -100 || errorCode == -18 || errorCode == -12 || errorCode == -8 || errorCode == -3);
                if (!z9) {
                    throw e9;
                }
                this.zza = j9;
                this.zzb = true;
                this.zzc = 2;
            }
            ((C0240t) this.zzd.zzf()).C((StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
            this.zzd.zze = zzao.zzc;
            this.zze.zza();
            z8 = false;
            if (!z8) {
            }
        }
    }
}
