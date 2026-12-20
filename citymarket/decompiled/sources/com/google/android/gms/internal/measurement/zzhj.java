package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zza' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzhj {
    public static final zzhj zzA;
    public static final zzhj zzB;
    public static final zzhj zzC;
    public static final zzhj zzD;
    public static final zzhj zzE;
    public static final zzhj zzF;
    public static final zzhj zzG;
    public static final zzhj zzH;
    public static final zzhj zzI;
    public static final zzhj zzJ;
    public static final zzhj zzK;
    public static final zzhj zzL;
    public static final zzhj zzM;
    public static final zzhj zzN;
    public static final zzhj zzO;
    public static final zzhj zzP;
    public static final zzhj zzQ;
    public static final zzhj zzR;
    public static final zzhj zzS;
    public static final zzhj zzT;
    public static final zzhj zzU;
    public static final zzhj zzV;
    public static final zzhj zzW;
    public static final zzhj zzX;
    public static final zzhj zzY;
    public static final zzhj zza;
    private static final zzhj[] zzac;
    private static final /* synthetic */ zzhj[] zzad;
    public static final zzhj zzb;
    public static final zzhj zzc;
    public static final zzhj zzd;
    public static final zzhj zze;
    public static final zzhj zzf;
    public static final zzhj zzg;
    public static final zzhj zzh;
    public static final zzhj zzi;
    public static final zzhj zzj;
    public static final zzhj zzk;
    public static final zzhj zzl;
    public static final zzhj zzm;
    public static final zzhj zzn;
    public static final zzhj zzo;
    public static final zzhj zzp;
    public static final zzhj zzq;
    public static final zzhj zzr;
    public static final zzhj zzs;
    public static final zzhj zzt;
    public static final zzhj zzu;
    public static final zzhj zzv;
    public static final zzhj zzw;
    public static final zzhj zzx;
    public static final zzhj zzy;
    public static final zzhj zzz;
    private final zzic zzZ;
    private final int zzaa;
    private final Class<?> zzab;

    static {
        zzic zzicVar = zzic.zze;
        zzhj zzhjVar = new zzhj("DOUBLE", 0, 0, 1, zzicVar);
        zza = zzhjVar;
        zzic zzicVar2 = zzic.zzd;
        zzhj zzhjVar2 = new zzhj("FLOAT", 1, 1, 1, zzicVar2);
        zzb = zzhjVar2;
        zzic zzicVar3 = zzic.zzc;
        zzhj zzhjVar3 = new zzhj("INT64", 2, 2, 1, zzicVar3);
        zzc = zzhjVar3;
        zzhj zzhjVar4 = new zzhj("UINT64", 3, 3, 1, zzicVar3);
        zzd = zzhjVar4;
        zzic zzicVar4 = zzic.zzb;
        zzhj zzhjVar5 = new zzhj("INT32", 4, 4, 1, zzicVar4);
        zze = zzhjVar5;
        zzhj zzhjVar6 = new zzhj("FIXED64", 5, 5, 1, zzicVar3);
        zzf = zzhjVar6;
        zzhj zzhjVar7 = new zzhj("FIXED32", 6, 6, 1, zzicVar4);
        zzg = zzhjVar7;
        zzic zzicVar5 = zzic.zzf;
        zzhj zzhjVar8 = new zzhj("BOOL", 7, 7, 1, zzicVar5);
        zzh = zzhjVar8;
        zzic zzicVar6 = zzic.zzg;
        zzhj zzhjVar9 = new zzhj("STRING", 8, 8, 1, zzicVar6);
        zzi = zzhjVar9;
        zzic zzicVar7 = zzic.zzj;
        zzhj zzhjVar10 = new zzhj("MESSAGE", 9, 9, 1, zzicVar7);
        zzj = zzhjVar10;
        zzic zzicVar8 = zzic.zzh;
        zzhj zzhjVar11 = new zzhj("BYTES", 10, 10, 1, zzicVar8);
        zzk = zzhjVar11;
        zzhj zzhjVar12 = new zzhj("UINT32", 11, 11, 1, zzicVar4);
        zzl = zzhjVar12;
        zzic zzicVar9 = zzic.zzi;
        zzhj zzhjVar13 = new zzhj("ENUM", 12, 12, 1, zzicVar9);
        zzm = zzhjVar13;
        zzhj zzhjVar14 = new zzhj("SFIXED32", 13, 13, 1, zzicVar4);
        zzn = zzhjVar14;
        zzhj zzhjVar15 = new zzhj("SFIXED64", 14, 14, 1, zzicVar3);
        zzo = zzhjVar15;
        zzhj zzhjVar16 = new zzhj("SINT32", 15, 15, 1, zzicVar4);
        zzp = zzhjVar16;
        zzhj zzhjVar17 = new zzhj("SINT64", 16, 16, 1, zzicVar3);
        zzq = zzhjVar17;
        zzhj zzhjVar18 = new zzhj("GROUP", 17, 17, 1, zzicVar7);
        zzr = zzhjVar18;
        zzhj zzhjVar19 = new zzhj("DOUBLE_LIST", 18, 18, 2, zzicVar);
        zzs = zzhjVar19;
        zzhj zzhjVar20 = new zzhj("FLOAT_LIST", 19, 19, 2, zzicVar2);
        zzt = zzhjVar20;
        zzhj zzhjVar21 = new zzhj("INT64_LIST", 20, 20, 2, zzicVar3);
        zzu = zzhjVar21;
        zzhj zzhjVar22 = new zzhj("UINT64_LIST", 21, 21, 2, zzicVar3);
        zzv = zzhjVar22;
        zzhj zzhjVar23 = new zzhj("INT32_LIST", 22, 22, 2, zzicVar4);
        zzw = zzhjVar23;
        zzhj zzhjVar24 = new zzhj("FIXED64_LIST", 23, 23, 2, zzicVar3);
        zzx = zzhjVar24;
        zzhj zzhjVar25 = new zzhj("FIXED32_LIST", 24, 24, 2, zzicVar4);
        zzy = zzhjVar25;
        zzhj zzhjVar26 = new zzhj("BOOL_LIST", 25, 25, 2, zzicVar5);
        zzz = zzhjVar26;
        zzhj zzhjVar27 = new zzhj("STRING_LIST", 26, 26, 2, zzicVar6);
        zzA = zzhjVar27;
        zzhj zzhjVar28 = new zzhj("MESSAGE_LIST", 27, 27, 2, zzicVar7);
        zzB = zzhjVar28;
        zzhj zzhjVar29 = new zzhj("BYTES_LIST", 28, 28, 2, zzicVar8);
        zzC = zzhjVar29;
        zzhj zzhjVar30 = new zzhj("UINT32_LIST", 29, 29, 2, zzicVar4);
        zzD = zzhjVar30;
        zzhj zzhjVar31 = new zzhj("ENUM_LIST", 30, 30, 2, zzicVar9);
        zzE = zzhjVar31;
        zzhj zzhjVar32 = new zzhj("SFIXED32_LIST", 31, 31, 2, zzicVar4);
        zzF = zzhjVar32;
        zzhj zzhjVar33 = new zzhj("SFIXED64_LIST", 32, 32, 2, zzicVar3);
        zzG = zzhjVar33;
        zzhj zzhjVar34 = new zzhj("SINT32_LIST", 33, 33, 2, zzicVar4);
        zzH = zzhjVar34;
        zzhj zzhjVar35 = new zzhj("SINT64_LIST", 34, 34, 2, zzicVar3);
        zzI = zzhjVar35;
        zzhj zzhjVar36 = new zzhj("DOUBLE_LIST_PACKED", 35, 35, 3, zzicVar);
        zzJ = zzhjVar36;
        zzhj zzhjVar37 = new zzhj("FLOAT_LIST_PACKED", 36, 36, 3, zzicVar2);
        zzK = zzhjVar37;
        zzhj zzhjVar38 = new zzhj("INT64_LIST_PACKED", 37, 37, 3, zzicVar3);
        zzL = zzhjVar38;
        zzhj zzhjVar39 = new zzhj("UINT64_LIST_PACKED", 38, 38, 3, zzicVar3);
        zzM = zzhjVar39;
        zzhj zzhjVar40 = new zzhj("INT32_LIST_PACKED", 39, 39, 3, zzicVar4);
        zzN = zzhjVar40;
        zzhj zzhjVar41 = new zzhj("FIXED64_LIST_PACKED", 40, 40, 3, zzicVar3);
        zzO = zzhjVar41;
        zzhj zzhjVar42 = new zzhj("FIXED32_LIST_PACKED", 41, 41, 3, zzicVar4);
        zzP = zzhjVar42;
        zzhj zzhjVar43 = new zzhj("BOOL_LIST_PACKED", 42, 42, 3, zzicVar5);
        zzQ = zzhjVar43;
        zzhj zzhjVar44 = new zzhj("UINT32_LIST_PACKED", 43, 43, 3, zzicVar4);
        zzR = zzhjVar44;
        zzhj zzhjVar45 = new zzhj("ENUM_LIST_PACKED", 44, 44, 3, zzicVar9);
        zzS = zzhjVar45;
        zzhj zzhjVar46 = new zzhj("SFIXED32_LIST_PACKED", 45, 45, 3, zzicVar4);
        zzT = zzhjVar46;
        zzhj zzhjVar47 = new zzhj("SFIXED64_LIST_PACKED", 46, 46, 3, zzicVar3);
        zzU = zzhjVar47;
        zzhj zzhjVar48 = new zzhj("SINT32_LIST_PACKED", 47, 47, 3, zzicVar4);
        zzV = zzhjVar48;
        zzhj zzhjVar49 = new zzhj("SINT64_LIST_PACKED", 48, 48, 3, zzicVar3);
        zzW = zzhjVar49;
        zzhj zzhjVar50 = new zzhj("GROUP_LIST", 49, 49, 2, zzicVar7);
        zzX = zzhjVar50;
        zzhj zzhjVar51 = new zzhj("MAP", 50, 50, 4, zzic.zza);
        zzY = zzhjVar51;
        zzad = new zzhj[]{zzhjVar, zzhjVar2, zzhjVar3, zzhjVar4, zzhjVar5, zzhjVar6, zzhjVar7, zzhjVar8, zzhjVar9, zzhjVar10, zzhjVar11, zzhjVar12, zzhjVar13, zzhjVar14, zzhjVar15, zzhjVar16, zzhjVar17, zzhjVar18, zzhjVar19, zzhjVar20, zzhjVar21, zzhjVar22, zzhjVar23, zzhjVar24, zzhjVar25, zzhjVar26, zzhjVar27, zzhjVar28, zzhjVar29, zzhjVar30, zzhjVar31, zzhjVar32, zzhjVar33, zzhjVar34, zzhjVar35, zzhjVar36, zzhjVar37, zzhjVar38, zzhjVar39, zzhjVar40, zzhjVar41, zzhjVar42, zzhjVar43, zzhjVar44, zzhjVar45, zzhjVar46, zzhjVar47, zzhjVar48, zzhjVar49, zzhjVar50, zzhjVar51};
        zzhj[] values = values();
        zzac = new zzhj[values.length];
        for (zzhj zzhjVar52 : values) {
            zzac[zzhjVar52.zzaa] = zzhjVar52;
        }
    }

    private zzhj(String str, int i10, int i11, int i12, zzic zzicVar) {
        this.zzaa = i11;
        this.zzZ = zzicVar;
        zzic zzicVar2 = zzic.zza;
        int i13 = i12 - 1;
        this.zzab = (i13 == 1 || i13 == 3) ? zzicVar.zza() : null;
        if (i12 == 1) {
            zzicVar.ordinal();
        }
    }

    public static zzhj[] values() {
        return (zzhj[]) zzad.clone();
    }

    public final int zza() {
        return this.zzaa;
    }
}
