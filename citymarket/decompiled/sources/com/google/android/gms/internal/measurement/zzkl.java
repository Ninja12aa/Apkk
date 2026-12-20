package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzkl {
    public static final zzkl zza;
    public static final zzkl zzb;
    public static final zzkl zzc;
    public static final zzkl zzd;
    public static final zzkl zze;
    public static final zzkl zzf;
    public static final zzkl zzg;
    public static final zzkl zzh;
    public static final zzkl zzi;
    public static final zzkl zzj;
    public static final zzkl zzk;
    public static final zzkl zzl;
    public static final zzkl zzm;
    public static final zzkl zzn;
    public static final zzkl zzo;
    public static final zzkl zzp;
    public static final zzkl zzq;
    public static final zzkl zzr;
    private static final /* synthetic */ zzkl[] zzt;
    private final zzkm zzs;

    static {
        zzkl zzklVar = new zzkl("DOUBLE", 0, zzkm.DOUBLE, 1);
        zza = zzklVar;
        zzkl zzklVar2 = new zzkl("FLOAT", 1, zzkm.FLOAT, 5);
        zzb = zzklVar2;
        zzkm zzkmVar = zzkm.LONG;
        zzkl zzklVar3 = new zzkl("INT64", 2, zzkmVar, 0);
        zzc = zzklVar3;
        zzkl zzklVar4 = new zzkl("UINT64", 3, zzkmVar, 0);
        zzd = zzklVar4;
        zzkm zzkmVar2 = zzkm.INT;
        zzkl zzklVar5 = new zzkl("INT32", 4, zzkmVar2, 0);
        zze = zzklVar5;
        zzkl zzklVar6 = new zzkl("FIXED64", 5, zzkmVar, 1);
        zzf = zzklVar6;
        zzkl zzklVar7 = new zzkl("FIXED32", 6, zzkmVar2, 5);
        zzg = zzklVar7;
        zzkl zzklVar8 = new zzkl("BOOL", 7, zzkm.BOOLEAN, 0);
        zzh = zzklVar8;
        zzkl zzklVar9 = new zzkl("STRING", 8, zzkm.STRING, 2);
        zzi = zzklVar9;
        zzkm zzkmVar3 = zzkm.MESSAGE;
        zzkl zzklVar10 = new zzkl("GROUP", 9, zzkmVar3, 3);
        zzj = zzklVar10;
        zzkl zzklVar11 = new zzkl("MESSAGE", 10, zzkmVar3, 2);
        zzk = zzklVar11;
        zzkl zzklVar12 = new zzkl("BYTES", 11, zzkm.BYTE_STRING, 2);
        zzl = zzklVar12;
        zzkl zzklVar13 = new zzkl("UINT32", 12, zzkmVar2, 0);
        zzm = zzklVar13;
        zzkl zzklVar14 = new zzkl("ENUM", 13, zzkm.ENUM, 0);
        zzn = zzklVar14;
        zzkl zzklVar15 = new zzkl("SFIXED32", 14, zzkmVar2, 5);
        zzo = zzklVar15;
        zzkl zzklVar16 = new zzkl("SFIXED64", 15, zzkmVar, 1);
        zzp = zzklVar16;
        zzkl zzklVar17 = new zzkl("SINT32", 16, zzkmVar2, 0);
        zzq = zzklVar17;
        zzkl zzklVar18 = new zzkl("SINT64", 17, zzkmVar, 0);
        zzr = zzklVar18;
        zzt = new zzkl[]{zzklVar, zzklVar2, zzklVar3, zzklVar4, zzklVar5, zzklVar6, zzklVar7, zzklVar8, zzklVar9, zzklVar10, zzklVar11, zzklVar12, zzklVar13, zzklVar14, zzklVar15, zzklVar16, zzklVar17, zzklVar18};
    }

    private zzkl(String str, int i10, zzkm zzkmVar, int i11) {
        this.zzs = zzkmVar;
    }

    public static zzkl[] values() {
        return (zzkl[]) zzt.clone();
    }

    public final zzkm zza() {
        return this.zzs;
    }
}
