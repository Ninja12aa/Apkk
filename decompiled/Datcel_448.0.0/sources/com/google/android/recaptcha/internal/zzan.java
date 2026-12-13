package com.google.android.recaptcha.internal;

import Q7.C;
import Q7.C0240t;
import Q7.E;
import Q7.H;
import Q7.InterfaceC0239s;
import Z7.a;
import Z7.d;
import android.content.Context;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.Timer;
import kotlin.jvm.internal.k;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzan {
    public InterfaceC0239s zza;
    private final C zzb;
    private final zzek zzc;
    private final StandardIntegrityManager zzd;
    private long zzf;
    private boolean zzh;
    private zzao zze = zzao.zza;
    private final a zzg = new d();

    public zzan(Context context, C c3, zzek zzekVar, StandardIntegrityManager standardIntegrityManager, long j9) {
        this.zzb = c3;
        this.zzc = zzekVar;
        this.zzd = standardIntegrityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(InterfaceC1572f interfaceC1572f) {
        zzag zzagVar;
        int i9;
        if (interfaceC1572f instanceof zzag) {
            zzagVar = (zzag) interfaceC1572f;
            int i10 = zzagVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzagVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzagVar.zza;
                A7.a aVar = A7.a.f168a;
                i9 = zzagVar.zzc;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return obj;
                }
                p8.a.B(obj);
                H zza = zzbx.zza(this.zzd.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build()));
                zzagVar.zzc = 1;
                Object await = zza.await(zzagVar);
                return await == aVar ? aVar : await;
            }
        }
        zzagVar = new zzag(this, interfaceC1572f);
        Object obj2 = zzagVar.zza;
        A7.a aVar2 = A7.a.f168a;
        i9 = zzagVar.zzc;
        if (i9 == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        if (r7 != r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, InterfaceC1572f interfaceC1572f) {
        zzah zzahVar;
        int i9;
        if (interfaceC1572f instanceof zzah) {
            zzahVar = (zzah) interfaceC1572f;
            int i10 = zzahVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzahVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzahVar.zza;
                A7.a aVar = A7.a.f168a;
                i9 = zzahVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    InterfaceC0239s zzf = zzf();
                    zzahVar.zzd = str;
                    zzahVar.zzc = 1;
                    obj = ((C0240t) zzf).i(zzahVar);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj);
                        return ((StandardIntegrityManager.StandardIntegrityToken) obj).token();
                    }
                    str = zzahVar.zzd;
                    p8.a.B(obj);
                }
                H zza = zzbx.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
                zzahVar.zzd = null;
                zzahVar.zzc = 2;
                obj = zza.await(zzahVar);
            }
        }
        zzahVar = new zzah(this, interfaceC1572f);
        Object obj2 = zzahVar.zza;
        A7.a aVar2 = A7.a.f168a;
        i9 = zzahVar.zzc;
        if (i9 != 0) {
        }
        H zza2 = zzbx.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj2).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzahVar.zzd = null;
        zzahVar.zzc = 2;
        obj2 = zza2.await(zzahVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        if (r8 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        if (r2.zze(r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, InterfaceC1572f interfaceC1572f) {
        zzaf zzafVar;
        int i9;
        zzan zzanVar;
        if (interfaceC1572f instanceof zzaf) {
            zzafVar = (zzaf) interfaceC1572f;
            int i10 = zzafVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzafVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzafVar.zza;
                A7.a aVar = A7.a.f168a;
                i9 = zzafVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    try {
                        zzafVar.zzd = this;
                        zzafVar.zze = str;
                        zzafVar.zzc = 1;
                        obj = zzj(str, zzafVar);
                        if (obj != aVar) {
                            zzanVar = this;
                        }
                    } catch (Exception unused) {
                        zzanVar = this;
                        zzafVar.zzd = zzanVar;
                        zzafVar.zze = str;
                        zzafVar.zzc = 2;
                    }
                    return aVar;
                }
                if (i9 == 1) {
                    str = zzafVar.zze;
                    zzanVar = zzafVar.zzd;
                    try {
                        p8.a.B(obj);
                    } catch (Exception unused2) {
                        zzafVar.zzd = zzanVar;
                        zzafVar.zze = str;
                        zzafVar.zzc = 2;
                    }
                } else {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj);
                        return (String) obj;
                    }
                    str = zzafVar.zze;
                    zzanVar = zzafVar.zzd;
                    p8.a.B(obj);
                    zzafVar.zzd = null;
                    zzafVar.zze = null;
                    zzafVar.zzc = 3;
                    obj = zzanVar.zzj(str, zzafVar);
                }
                return (String) obj;
            }
        }
        zzafVar = new zzaf(this, interfaceC1572f);
        Object obj2 = zzafVar.zza;
        A7.a aVar2 = A7.a.f168a;
        i9 = zzafVar.zzc;
        if (i9 != 0) {
        }
        return (String) obj2;
    }

    public final Object zzd(long j9, InterfaceC1572f interfaceC1572f) {
        this.zzf = j9;
        return C1502k.f17666a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:18:0x0054, B:22:0x0064), top: B:17:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(InterfaceC1572f interfaceC1572f) {
        zzak zzakVar;
        int i9;
        zzan zzanVar;
        Object obj;
        try {
            if (interfaceC1572f instanceof zzak) {
                zzakVar = (zzak) interfaceC1572f;
                int i10 = zzakVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzakVar.zzd = i10 - Integer.MIN_VALUE;
                    Object obj2 = zzakVar.zzb;
                    A7.a aVar = A7.a.f168a;
                    i9 = zzakVar.zzd;
                    C1502k c1502k = C1502k.f17666a;
                    if (i9 != 0) {
                        p8.a.B(obj2);
                        a aVar2 = this.zzg;
                        zzakVar.zze = this;
                        zzakVar.zza = aVar2;
                        zzakVar.zzd = 1;
                        d dVar = (d) aVar2;
                        if (dVar.c(zzakVar) != aVar) {
                            zzanVar = this;
                            obj = dVar;
                        }
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj2);
                        return c1502k;
                    }
                    Object obj3 = (a) zzakVar.zza;
                    zzanVar = zzakVar.zze;
                    p8.a.B(obj2);
                    obj = obj3;
                    if (k.a(zzanVar.zze, zzao.zza)) {
                        return c1502k;
                    }
                    zzanVar.zze = zzao.zzb;
                    ((d) obj).e(null);
                    zzek zzekVar = zzanVar.zzc;
                    zzekVar.zzc(zzekVar.zzd());
                    zzekVar.zzb(2);
                    zzen zzf = zzekVar.zzf(38);
                    zzanVar.zza = E.a();
                    E.p(zzanVar.zzb, new zzam(zzanVar, zzf, null));
                    zzakVar.zze = null;
                    zzakVar.zza = null;
                    zzakVar.zzd = 2;
                    if (!zzanVar.zzh) {
                        new Timer().schedule(new zzai(zzanVar), 28800000L, 28800000L);
                        zzanVar.zzh = true;
                    }
                    return c1502k == aVar ? aVar : c1502k;
                }
            }
            if (k.a(zzanVar.zze, zzao.zza)) {
            }
        } finally {
            ((d) obj).e(null);
        }
        zzakVar = new zzak(this, interfaceC1572f);
        Object obj22 = zzakVar.zzb;
        A7.a aVar3 = A7.a.f168a;
        i9 = zzakVar.zzd;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
    }

    public final InterfaceC0239s zzf() {
        InterfaceC0239s interfaceC0239s = this.zza;
        if (interfaceC0239s != null) {
            return interfaceC0239s;
        }
        return null;
    }
}
