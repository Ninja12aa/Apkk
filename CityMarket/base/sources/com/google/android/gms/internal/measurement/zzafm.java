package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zza' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzafm {
    public static final zzafm zzA;
    public static final zzafm zzB;
    public static final zzafm zzC;
    public static final zzafm zzD;
    public static final zzafm zzE;
    public static final zzafm zzF;
    public static final zzafm zzG;
    public static final zzafm zzH;
    public static final zzafm zzI;
    public static final zzafm zzJ;
    public static final zzafm zzK;
    public static final zzafm zzL;
    public static final zzafm zzM;
    public static final zzafm zzN;
    public static final zzafm zzO;
    public static final zzafm zzP;
    public static final zzafm zzQ;
    public static final zzafm zzR;
    public static final zzafm zzS;
    public static final zzafm zzT;
    public static final zzafm zzU;
    public static final zzafm zzV;
    public static final zzafm zzW;
    public static final zzafm zzX;
    public static final zzafm zzY;
    public static final zzafm zza;
    private static final zzafm[] zzaa;
    private static final /* synthetic */ zzafm[] zzab;
    public static final zzafm zzb;
    public static final zzafm zzc;
    public static final zzafm zzd;
    public static final zzafm zze;
    public static final zzafm zzf;
    public static final zzafm zzg;
    public static final zzafm zzh;
    public static final zzafm zzi;
    public static final zzafm zzj;
    public static final zzafm zzk;
    public static final zzafm zzl;
    public static final zzafm zzm;
    public static final zzafm zzn;
    public static final zzafm zzo;
    public static final zzafm zzp;
    public static final zzafm zzq;
    public static final zzafm zzr;
    public static final zzafm zzs;
    public static final zzafm zzt;
    public static final zzafm zzu;
    public static final zzafm zzv;
    public static final zzafm zzw;
    public static final zzafm zzx;
    public static final zzafm zzy;
    public static final zzafm zzz;
    private final int zzZ;

    static {
        zzagm zzagmVar = zzagm.zze;
        zzafm zzafmVar = new zzafm("DOUBLE", 0, 0, 1, zzagmVar);
        zza = zzafmVar;
        zzagm zzagmVar2 = zzagm.zzd;
        zzafm zzafmVar2 = new zzafm("FLOAT", 1, 1, 1, zzagmVar2);
        zzb = zzafmVar2;
        zzagm zzagmVar3 = zzagm.zzc;
        zzafm zzafmVar3 = new zzafm("INT64", 2, 2, 1, zzagmVar3);
        zzc = zzafmVar3;
        zzafm zzafmVar4 = new zzafm("UINT64", 3, 3, 1, zzagmVar3);
        zzd = zzafmVar4;
        zzagm zzagmVar4 = zzagm.zzb;
        zzafm zzafmVar5 = new zzafm("INT32", 4, 4, 1, zzagmVar4);
        zze = zzafmVar5;
        zzafm zzafmVar6 = new zzafm("FIXED64", 5, 5, 1, zzagmVar3);
        zzf = zzafmVar6;
        zzafm zzafmVar7 = new zzafm("FIXED32", 6, 6, 1, zzagmVar4);
        zzg = zzafmVar7;
        zzagm zzagmVar5 = zzagm.zzf;
        zzafm zzafmVar8 = new zzafm("BOOL", 7, 7, 1, zzagmVar5);
        zzh = zzafmVar8;
        zzagm zzagmVar6 = zzagm.zzg;
        zzafm zzafmVar9 = new zzafm("STRING", 8, 8, 1, zzagmVar6);
        zzi = zzafmVar9;
        zzagm zzagmVar7 = zzagm.zzj;
        zzafm zzafmVar10 = new zzafm("MESSAGE", 9, 9, 1, zzagmVar7);
        zzj = zzafmVar10;
        zzagm zzagmVar8 = zzagm.zzh;
        zzafm zzafmVar11 = new zzafm("BYTES", 10, 10, 1, zzagmVar8);
        zzk = zzafmVar11;
        zzafm zzafmVar12 = new zzafm("UINT32", 11, 11, 1, zzagmVar4);
        zzl = zzafmVar12;
        zzagm zzagmVar9 = zzagm.zzi;
        zzafm zzafmVar13 = new zzafm("ENUM", 12, 12, 1, zzagmVar9);
        zzm = zzafmVar13;
        zzafm zzafmVar14 = new zzafm("SFIXED32", 13, 13, 1, zzagmVar4);
        zzn = zzafmVar14;
        zzafm zzafmVar15 = new zzafm("SFIXED64", 14, 14, 1, zzagmVar3);
        zzo = zzafmVar15;
        zzafm zzafmVar16 = new zzafm("SINT32", 15, 15, 1, zzagmVar4);
        zzp = zzafmVar16;
        zzafm zzafmVar17 = new zzafm("SINT64", 16, 16, 1, zzagmVar3);
        zzq = zzafmVar17;
        zzafm zzafmVar18 = new zzafm("GROUP", 17, 17, 1, zzagmVar7);
        zzr = zzafmVar18;
        zzafm zzafmVar19 = new zzafm("DOUBLE_LIST", 18, 18, 2, zzagmVar);
        zzs = zzafmVar19;
        zzafm zzafmVar20 = new zzafm("FLOAT_LIST", 19, 19, 2, zzagmVar2);
        zzt = zzafmVar20;
        zzafm zzafmVar21 = new zzafm("INT64_LIST", 20, 20, 2, zzagmVar3);
        zzu = zzafmVar21;
        zzafm zzafmVar22 = new zzafm("UINT64_LIST", 21, 21, 2, zzagmVar3);
        zzv = zzafmVar22;
        zzafm zzafmVar23 = new zzafm("INT32_LIST", 22, 22, 2, zzagmVar4);
        zzw = zzafmVar23;
        zzafm zzafmVar24 = new zzafm("FIXED64_LIST", 23, 23, 2, zzagmVar3);
        zzx = zzafmVar24;
        zzafm zzafmVar25 = new zzafm("FIXED32_LIST", 24, 24, 2, zzagmVar4);
        zzy = zzafmVar25;
        zzafm zzafmVar26 = new zzafm("BOOL_LIST", 25, 25, 2, zzagmVar5);
        zzz = zzafmVar26;
        zzafm zzafmVar27 = new zzafm("STRING_LIST", 26, 26, 2, zzagmVar6);
        zzA = zzafmVar27;
        zzafm zzafmVar28 = new zzafm("MESSAGE_LIST", 27, 27, 2, zzagmVar7);
        zzB = zzafmVar28;
        zzafm zzafmVar29 = new zzafm("BYTES_LIST", 28, 28, 2, zzagmVar8);
        zzC = zzafmVar29;
        zzafm zzafmVar30 = new zzafm("UINT32_LIST", 29, 29, 2, zzagmVar4);
        zzD = zzafmVar30;
        zzafm zzafmVar31 = new zzafm("ENUM_LIST", 30, 30, 2, zzagmVar9);
        zzE = zzafmVar31;
        zzafm zzafmVar32 = new zzafm("SFIXED32_LIST", 31, 31, 2, zzagmVar4);
        zzF = zzafmVar32;
        zzafm zzafmVar33 = new zzafm("SFIXED64_LIST", 32, 32, 2, zzagmVar3);
        zzG = zzafmVar33;
        zzafm zzafmVar34 = new zzafm("SINT32_LIST", 33, 33, 2, zzagmVar4);
        zzH = zzafmVar34;
        zzafm zzafmVar35 = new zzafm("SINT64_LIST", 34, 34, 2, zzagmVar3);
        zzI = zzafmVar35;
        zzafm zzafmVar36 = new zzafm("DOUBLE_LIST_PACKED", 35, 35, 3, zzagmVar);
        zzJ = zzafmVar36;
        zzafm zzafmVar37 = new zzafm("FLOAT_LIST_PACKED", 36, 36, 3, zzagmVar2);
        zzK = zzafmVar37;
        zzafm zzafmVar38 = new zzafm("INT64_LIST_PACKED", 37, 37, 3, zzagmVar3);
        zzL = zzafmVar38;
        zzafm zzafmVar39 = new zzafm("UINT64_LIST_PACKED", 38, 38, 3, zzagmVar3);
        zzM = zzafmVar39;
        zzafm zzafmVar40 = new zzafm("INT32_LIST_PACKED", 39, 39, 3, zzagmVar4);
        zzN = zzafmVar40;
        zzafm zzafmVar41 = new zzafm("FIXED64_LIST_PACKED", 40, 40, 3, zzagmVar3);
        zzO = zzafmVar41;
        zzafm zzafmVar42 = new zzafm("FIXED32_LIST_PACKED", 41, 41, 3, zzagmVar4);
        zzP = zzafmVar42;
        zzafm zzafmVar43 = new zzafm("BOOL_LIST_PACKED", 42, 42, 3, zzagmVar5);
        zzQ = zzafmVar43;
        zzafm zzafmVar44 = new zzafm("UINT32_LIST_PACKED", 43, 43, 3, zzagmVar4);
        zzR = zzafmVar44;
        zzafm zzafmVar45 = new zzafm("ENUM_LIST_PACKED", 44, 44, 3, zzagmVar9);
        zzS = zzafmVar45;
        zzafm zzafmVar46 = new zzafm("SFIXED32_LIST_PACKED", 45, 45, 3, zzagmVar4);
        zzT = zzafmVar46;
        zzafm zzafmVar47 = new zzafm("SFIXED64_LIST_PACKED", 46, 46, 3, zzagmVar3);
        zzU = zzafmVar47;
        zzafm zzafmVar48 = new zzafm("SINT32_LIST_PACKED", 47, 47, 3, zzagmVar4);
        zzV = zzafmVar48;
        zzafm zzafmVar49 = new zzafm("SINT64_LIST_PACKED", 48, 48, 3, zzagmVar3);
        zzW = zzafmVar49;
        zzafm zzafmVar50 = new zzafm("GROUP_LIST", 49, 49, 2, zzagmVar7);
        zzX = zzafmVar50;
        zzafm zzafmVar51 = new zzafm("MAP", 50, 50, 4, zzagm.zza);
        zzY = zzafmVar51;
        zzab = new zzafm[]{zzafmVar, zzafmVar2, zzafmVar3, zzafmVar4, zzafmVar5, zzafmVar6, zzafmVar7, zzafmVar8, zzafmVar9, zzafmVar10, zzafmVar11, zzafmVar12, zzafmVar13, zzafmVar14, zzafmVar15, zzafmVar16, zzafmVar17, zzafmVar18, zzafmVar19, zzafmVar20, zzafmVar21, zzafmVar22, zzafmVar23, zzafmVar24, zzafmVar25, zzafmVar26, zzafmVar27, zzafmVar28, zzafmVar29, zzafmVar30, zzafmVar31, zzafmVar32, zzafmVar33, zzafmVar34, zzafmVar35, zzafmVar36, zzafmVar37, zzafmVar38, zzafmVar39, zzafmVar40, zzafmVar41, zzafmVar42, zzafmVar43, zzafmVar44, zzafmVar45, zzafmVar46, zzafmVar47, zzafmVar48, zzafmVar49, zzafmVar50, zzafmVar51};
        zzafm[] zzafmVarArrValues = values();
        zzaa = new zzafm[zzafmVarArrValues.length];
        for (zzafm zzafmVar52 : zzafmVarArrValues) {
            zzaa[zzafmVar52.zzZ] = zzafmVar52;
        }
    }

    private zzafm(String str, int i10, int i11, int i12, zzagm zzagmVar) {
        super(str, i10);
        this.zzZ = i11;
        int i13 = i12 - 1;
        if (i13 == 1 || i13 == 3) {
            zzagmVar.zza();
        }
        if (i12 == 1) {
            zzagm zzagmVar2 = zzagm.zza;
            zzagmVar.ordinal();
        }
    }

    public static zzafm[] values() {
        return (zzafm[]) zzab.clone();
    }

    public final int zza() {
        return this.zzZ;
    }
}
