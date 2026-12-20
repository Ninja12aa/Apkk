package com.google.android.gms.internal.mlkit_vision_barcode;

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
public final class zzrg {
    public static final zzrg zza;
    public static final zzrg zzb;
    public static final zzrg zzc;
    public static final zzrg zzd;
    public static final zzrg zze;
    public static final zzrg zzf;
    public static final zzrg zzg;
    public static final zzrg zzh;
    public static final zzrg zzi;
    public static final zzrg zzj;
    public static final zzrg zzk;
    public static final zzrg zzl;
    public static final zzrg zzm;
    public static final zzrg zzn;
    public static final zzrg zzo;
    public static final zzrg zzp;
    public static final zzrg zzq;
    public static final zzrg zzr;
    private static final /* synthetic */ zzrg[] zzt;
    private final zzrh zzs;

    static {
        zzrg zzrgVar = new zzrg("DOUBLE", 0, zzrh.DOUBLE, 1);
        zza = zzrgVar;
        zzrg zzrgVar2 = new zzrg("FLOAT", 1, zzrh.FLOAT, 5);
        zzb = zzrgVar2;
        zzrh zzrhVar = zzrh.LONG;
        zzrg zzrgVar3 = new zzrg("INT64", 2, zzrhVar, 0);
        zzc = zzrgVar3;
        zzrg zzrgVar4 = new zzrg("UINT64", 3, zzrhVar, 0);
        zzd = zzrgVar4;
        zzrh zzrhVar2 = zzrh.INT;
        zzrg zzrgVar5 = new zzrg("INT32", 4, zzrhVar2, 0);
        zze = zzrgVar5;
        zzrg zzrgVar6 = new zzrg("FIXED64", 5, zzrhVar, 1);
        zzf = zzrgVar6;
        zzrg zzrgVar7 = new zzrg("FIXED32", 6, zzrhVar2, 5);
        zzg = zzrgVar7;
        zzrg zzrgVar8 = new zzrg("BOOL", 7, zzrh.BOOLEAN, 0);
        zzh = zzrgVar8;
        zzrg zzrgVar9 = new zzrg("STRING", 8, zzrh.STRING, 2);
        zzi = zzrgVar9;
        zzrh zzrhVar3 = zzrh.MESSAGE;
        zzrg zzrgVar10 = new zzrg("GROUP", 9, zzrhVar3, 3);
        zzj = zzrgVar10;
        zzrg zzrgVar11 = new zzrg("MESSAGE", 10, zzrhVar3, 2);
        zzk = zzrgVar11;
        zzrg zzrgVar12 = new zzrg("BYTES", 11, zzrh.BYTE_STRING, 2);
        zzl = zzrgVar12;
        zzrg zzrgVar13 = new zzrg("UINT32", 12, zzrhVar2, 0);
        zzm = zzrgVar13;
        zzrg zzrgVar14 = new zzrg("ENUM", 13, zzrh.ENUM, 0);
        zzn = zzrgVar14;
        zzrg zzrgVar15 = new zzrg("SFIXED32", 14, zzrhVar2, 5);
        zzo = zzrgVar15;
        zzrg zzrgVar16 = new zzrg("SFIXED64", 15, zzrhVar, 1);
        zzp = zzrgVar16;
        zzrg zzrgVar17 = new zzrg("SINT32", 16, zzrhVar2, 0);
        zzq = zzrgVar17;
        zzrg zzrgVar18 = new zzrg("SINT64", 17, zzrhVar, 0);
        zzr = zzrgVar18;
        zzt = new zzrg[]{zzrgVar, zzrgVar2, zzrgVar3, zzrgVar4, zzrgVar5, zzrgVar6, zzrgVar7, zzrgVar8, zzrgVar9, zzrgVar10, zzrgVar11, zzrgVar12, zzrgVar13, zzrgVar14, zzrgVar15, zzrgVar16, zzrgVar17, zzrgVar18};
    }

    private zzrg(String str, int i10, zzrh zzrhVar, int i11) {
        this.zzs = zzrhVar;
    }

    public static zzrg[] values() {
        return (zzrg[]) zzt.clone();
    }

    public final zzrh zza() {
        return this.zzs;
    }
}
