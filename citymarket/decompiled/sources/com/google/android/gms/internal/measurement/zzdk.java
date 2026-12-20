package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;
import java.util.List;

/* loaded from: classes.dex */
public final class zzdk extends zzhr<zzdk, zzdj> implements zzix {
    public static final /* synthetic */ int zza = 0;
    private static final zzdk zzaa;
    private long zzB;
    private int zzC;
    private boolean zzF;
    private int zzI;
    private int zzJ;
    private int zzK;
    private long zzM;
    private long zzN;
    private int zzQ;
    private zzdp zzS;
    private long zzU;
    private long zzV;
    private int zzY;
    private boolean zzZ;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzs;
    private long zzw;
    private long zzx;
    private boolean zzz;
    private zzhy<zzdc> zzh = zzhr.zzbE();
    private zzhy<zzdv> zzi = zzhr.zzbE();
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzt = "";
    private String zzu = "";
    private String zzv = "";
    private String zzy = "";
    private String zzA = "";
    private String zzD = "";
    private String zzE = "";
    private zzhy<zzcy> zzG = zzhr.zzbE();
    private String zzH = "";
    private String zzL = "";
    private String zzO = "";
    private String zzP = "";
    private String zzR = "";
    private zzhw zzT = zzhr.zzbB();
    private String zzW = "";
    private String zzX = "";

    static {
        zzdk zzdkVar = new zzdk();
        zzaa = zzdkVar;
        zzhr.zzby(zzdk.class, zzdkVar);
    }

    private zzdk() {
    }

    static /* synthetic */ void zzaA(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 32;
        zzdkVar.zzn = j10;
    }

    static /* synthetic */ void zzaB(zzdk zzdkVar) {
        zzdkVar.zze &= -33;
        zzdkVar.zzn = 0L;
    }

    static /* synthetic */ void zzaC(zzdk zzdkVar, String str) {
        zzdkVar.zze |= 64;
        zzdkVar.zzo = "android";
    }

    static /* synthetic */ void zzaD(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 128;
        zzdkVar.zzp = str;
    }

    static /* synthetic */ void zzaE(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 256;
        zzdkVar.zzq = str;
    }

    static /* synthetic */ void zzaF(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 512;
        zzdkVar.zzr = str;
    }

    static /* synthetic */ void zzaG(zzdk zzdkVar, int i10) {
        zzdkVar.zze |= 1024;
        zzdkVar.zzs = i10;
    }

    static /* synthetic */ void zzaH(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 2048;
        zzdkVar.zzt = str;
    }

    static /* synthetic */ void zzaI(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 4096;
        zzdkVar.zzu = str;
    }

    static /* synthetic */ void zzaJ(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 8192;
        zzdkVar.zzv = str;
    }

    static /* synthetic */ void zzaK(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 16384;
        zzdkVar.zzw = j10;
    }

    static /* synthetic */ void zzaL(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 32768;
        zzdkVar.zzx = 39065L;
    }

    static /* synthetic */ void zzaM(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 65536;
        zzdkVar.zzy = str;
    }

    static /* synthetic */ void zzaN(zzdk zzdkVar) {
        zzdkVar.zze &= -65537;
        zzdkVar.zzy = zzaa.zzy;
    }

    static /* synthetic */ void zzaO(zzdk zzdkVar, boolean z10) {
        zzdkVar.zze |= 131072;
        zzdkVar.zzz = z10;
    }

    static /* synthetic */ void zzaP(zzdk zzdkVar) {
        zzdkVar.zze &= -131073;
        zzdkVar.zzz = false;
    }

    static /* synthetic */ void zzaQ(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 262144;
        zzdkVar.zzA = str;
    }

    static /* synthetic */ void zzaR(zzdk zzdkVar) {
        zzdkVar.zze &= -262145;
        zzdkVar.zzA = zzaa.zzA;
    }

    static /* synthetic */ void zzaS(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 524288;
        zzdkVar.zzB = j10;
    }

    static /* synthetic */ void zzaT(zzdk zzdkVar, int i10) {
        zzdkVar.zze |= 1048576;
        zzdkVar.zzC = i10;
    }

    static /* synthetic */ void zzaU(zzdk zzdkVar, String str) {
        zzdkVar.zze |= 2097152;
        zzdkVar.zzD = str;
    }

    static /* synthetic */ void zzaV(zzdk zzdkVar) {
        zzdkVar.zze &= -2097153;
        zzdkVar.zzD = zzaa.zzD;
    }

    static /* synthetic */ void zzaW(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 4194304;
        zzdkVar.zzE = str;
    }

    static /* synthetic */ void zzaX(zzdk zzdkVar, boolean z10) {
        zzdkVar.zze |= 8388608;
        zzdkVar.zzF = z10;
    }

    static /* synthetic */ void zzaY(zzdk zzdkVar, Iterable iterable) {
        zzhy<zzcy> zzhyVar = zzdkVar.zzG;
        if (!zzhyVar.zza()) {
            zzdkVar.zzG = zzhr.zzbF(zzhyVar);
        }
        zzgc.zzbs(iterable, zzdkVar.zzG);
    }

    public static zzdj zzaj() {
        return zzaa.zzbt();
    }

    static /* synthetic */ void zzal(zzdk zzdkVar, int i10) {
        zzdkVar.zze |= 1;
        zzdkVar.zzg = 1;
    }

    static /* synthetic */ void zzam(zzdk zzdkVar, int i10, zzdc zzdcVar) {
        zzdcVar.getClass();
        zzdkVar.zzbI();
        zzdkVar.zzh.set(i10, zzdcVar);
    }

    static /* synthetic */ void zzan(zzdk zzdkVar, zzdc zzdcVar) {
        zzdcVar.getClass();
        zzdkVar.zzbI();
        zzdkVar.zzh.add(zzdcVar);
    }

    static /* synthetic */ void zzao(zzdk zzdkVar, Iterable iterable) {
        zzdkVar.zzbI();
        zzgc.zzbs(iterable, zzdkVar.zzh);
    }

    static /* synthetic */ void zzaq(zzdk zzdkVar, int i10) {
        zzdkVar.zzbI();
        zzdkVar.zzh.remove(i10);
    }

    static /* synthetic */ void zzar(zzdk zzdkVar, int i10, zzdv zzdvVar) {
        zzdvVar.getClass();
        zzdkVar.zzbJ();
        zzdkVar.zzi.set(i10, zzdvVar);
    }

    static /* synthetic */ void zzas(zzdk zzdkVar, zzdv zzdvVar) {
        zzdvVar.getClass();
        zzdkVar.zzbJ();
        zzdkVar.zzi.add(zzdvVar);
    }

    static /* synthetic */ void zzat(zzdk zzdkVar, Iterable iterable) {
        zzdkVar.zzbJ();
        zzgc.zzbs(iterable, zzdkVar.zzi);
    }

    static /* synthetic */ void zzau(zzdk zzdkVar, int i10) {
        zzdkVar.zzbJ();
        zzdkVar.zzi.remove(i10);
    }

    static /* synthetic */ void zzav(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 2;
        zzdkVar.zzj = j10;
    }

    static /* synthetic */ void zzaw(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 4;
        zzdkVar.zzk = j10;
    }

    static /* synthetic */ void zzax(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 8;
        zzdkVar.zzl = j10;
    }

    static /* synthetic */ void zzay(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 16;
        zzdkVar.zzm = j10;
    }

    static /* synthetic */ void zzaz(zzdk zzdkVar) {
        zzdkVar.zze &= -17;
        zzdkVar.zzm = 0L;
    }

    private final void zzbI() {
        zzhy<zzdc> zzhyVar = this.zzh;
        if (zzhyVar.zza()) {
            return;
        }
        this.zzh = zzhr.zzbF(zzhyVar);
    }

    private final void zzbJ() {
        zzhy<zzdv> zzhyVar = this.zzi;
        if (zzhyVar.zza()) {
            return;
        }
        this.zzi = zzhr.zzbF(zzhyVar);
    }

    static /* synthetic */ void zzba(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zze |= 16777216;
        zzdkVar.zzH = str;
    }

    static /* synthetic */ void zzbb(zzdk zzdkVar, int i10) {
        zzdkVar.zze |= 33554432;
        zzdkVar.zzI = i10;
    }

    static /* synthetic */ void zzbc(zzdk zzdkVar) {
        zzdkVar.zze &= -268435457;
        zzdkVar.zzL = zzaa.zzL;
    }

    static /* synthetic */ void zzbd(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= 536870912;
        zzdkVar.zzM = j10;
    }

    static /* synthetic */ void zzbe(zzdk zzdkVar, long j10) {
        zzdkVar.zze |= Ints.MAX_POWER_OF_TWO;
        zzdkVar.zzN = j10;
    }

    static /* synthetic */ void zzbf(zzdk zzdkVar) {
        zzdkVar.zze &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
        zzdkVar.zzO = zzaa.zzO;
    }

    static /* synthetic */ void zzbg(zzdk zzdkVar, int i10) {
        zzdkVar.zzf |= 2;
        zzdkVar.zzQ = i10;
    }

    static /* synthetic */ void zzbh(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zzf |= 4;
        zzdkVar.zzR = str;
    }

    static /* synthetic */ void zzbi(zzdk zzdkVar, zzdp zzdpVar) {
        zzdpVar.getClass();
        zzdkVar.zzS = zzdpVar;
        zzdkVar.zzf |= 8;
    }

    static /* synthetic */ void zzbj(zzdk zzdkVar, Iterable iterable) {
        zzhw zzhwVar = zzdkVar.zzT;
        if (!zzhwVar.zza()) {
            int size = zzhwVar.size();
            zzdkVar.zzT = zzhwVar.zze(size == 0 ? 10 : size + size);
        }
        zzgc.zzbs(iterable, zzdkVar.zzT);
    }

    static /* synthetic */ void zzbk(zzdk zzdkVar, long j10) {
        zzdkVar.zzf |= 16;
        zzdkVar.zzU = j10;
    }

    static /* synthetic */ void zzbl(zzdk zzdkVar, long j10) {
        zzdkVar.zzf |= 32;
        zzdkVar.zzV = j10;
    }

    static /* synthetic */ void zzbm(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zzf |= 64;
        zzdkVar.zzW = str;
    }

    static /* synthetic */ void zzbn(zzdk zzdkVar, String str) {
        str.getClass();
        zzdkVar.zzf |= 128;
        zzdkVar.zzX = str;
    }

    public final String zzA() {
        return this.zzu;
    }

    public final String zzB() {
        return this.zzv;
    }

    public final boolean zzC() {
        return (this.zze & 16384) != 0;
    }

    public final long zzD() {
        return this.zzw;
    }

    public final boolean zzE() {
        return (this.zze & 32768) != 0;
    }

    public final long zzF() {
        return this.zzx;
    }

    public final String zzG() {
        return this.zzy;
    }

    public final boolean zzH() {
        return (this.zze & 131072) != 0;
    }

    public final boolean zzI() {
        return this.zzz;
    }

    public final String zzJ() {
        return this.zzA;
    }

    public final boolean zzK() {
        return (this.zze & 524288) != 0;
    }

    public final long zzL() {
        return this.zzB;
    }

    public final boolean zzM() {
        return (this.zze & 1048576) != 0;
    }

    public final int zzN() {
        return this.zzC;
    }

    public final String zzO() {
        return this.zzD;
    }

    public final String zzP() {
        return this.zzE;
    }

    public final boolean zzQ() {
        return (this.zze & 8388608) != 0;
    }

    public final boolean zzR() {
        return this.zzF;
    }

    public final List<zzcy> zzS() {
        return this.zzG;
    }

    public final String zzT() {
        return this.zzH;
    }

    public final boolean zzU() {
        return (this.zze & 33554432) != 0;
    }

    public final int zzV() {
        return this.zzI;
    }

    public final boolean zzW() {
        return (this.zze & 536870912) != 0;
    }

    public final long zzX() {
        return this.zzM;
    }

    public final boolean zzY() {
        return (this.zze & Ints.MAX_POWER_OF_TWO) != 0;
    }

    public final long zzZ() {
        return this.zzN;
    }

    public final boolean zza() {
        return (this.zze & 1) != 0;
    }

    public final String zzaa() {
        return this.zzO;
    }

    public final boolean zzab() {
        return (this.zzf & 2) != 0;
    }

    public final int zzac() {
        return this.zzQ;
    }

    public final String zzad() {
        return this.zzR;
    }

    public final boolean zzae() {
        return (this.zzf & 16) != 0;
    }

    public final long zzaf() {
        return this.zzU;
    }

    public final String zzag() {
        return this.zzW;
    }

    public final boolean zzah() {
        return (this.zzf & 128) != 0;
    }

    public final String zzai() {
        return this.zzX;
    }

    public final int zzb() {
        return this.zzg;
    }

    public final List<zzdc> zzc() {
        return this.zzh;
    }

    public final int zzd() {
        return this.zzh.size();
    }

    public final zzdc zze(int i10) {
        return this.zzh.get(i10);
    }

    public final List<zzdv> zzf() {
        return this.zzi;
    }

    public final int zzg() {
        return this.zzi.size();
    }

    public final zzdv zzh(int i10) {
        return this.zzi.get(i10);
    }

    public final boolean zzi() {
        return (this.zze & 2) != 0;
    }

    public final long zzj() {
        return this.zzj;
    }

    public final boolean zzk() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzaa, "\u0001.\u0000\u0002\u00017.\u0000\u0004\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)", new Object[]{"zze", "zzf", "zzg", "zzh", zzdc.class, "zzi", zzdv.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzm", "zzF", "zzG", zzcy.class, "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", zzcw.zzb(), "zzZ"});
        }
        if (i11 == 3) {
            return new zzdk();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdj(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzaa;
    }

    public final long zzm() {
        return this.zzk;
    }

    public final boolean zzn() {
        return (this.zze & 8) != 0;
    }

    public final long zzo() {
        return this.zzl;
    }

    public final boolean zzp() {
        return (this.zze & 16) != 0;
    }

    public final long zzq() {
        return this.zzm;
    }

    public final boolean zzr() {
        return (this.zze & 32) != 0;
    }

    public final long zzs() {
        return this.zzn;
    }

    public final String zzt() {
        return this.zzo;
    }

    public final String zzu() {
        return this.zzp;
    }

    public final String zzv() {
        return this.zzq;
    }

    public final String zzw() {
        return this.zzr;
    }

    public final boolean zzx() {
        return (this.zze & 1024) != 0;
    }

    public final int zzy() {
        return this.zzs;
    }

    public final String zzz() {
        return this.zzt;
    }
}
