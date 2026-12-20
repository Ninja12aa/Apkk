package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzox {
    public static final zzox zza;
    public static final zzox zzb;
    public static final zzox zzc;
    public static final zzox zzd;
    public static final zzox zze;
    public static final zzox zzf;
    public static final zzox zzg;
    public static final zzox zzh;
    public static final zzox zzi;
    public static final zzox zzj;
    private static final /* synthetic */ zzox[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    static {
        zzox zzoxVar = new zzox("VOID", 0, Void.class, Void.class, null);
        zza = zzoxVar;
        Class cls = Integer.TYPE;
        zzox zzoxVar2 = new zzox("INT", 1, cls, Integer.class, 0);
        zzb = zzoxVar2;
        zzox zzoxVar3 = new zzox("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzoxVar3;
        zzox zzoxVar4 = new zzox("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzoxVar4;
        zzox zzoxVar5 = new zzox("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzoxVar5;
        zzox zzoxVar6 = new zzox("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzoxVar6;
        zzox zzoxVar7 = new zzox("STRING", 6, String.class, String.class, "");
        zzg = zzoxVar7;
        zzox zzoxVar8 = new zzox("BYTE_STRING", 7, zzns.class, zzns.class, zzns.zzb);
        zzh = zzoxVar8;
        zzox zzoxVar9 = new zzox("ENUM", 8, cls, Integer.class, null);
        zzi = zzoxVar9;
        zzox zzoxVar10 = new zzox("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzoxVar10;
        zzn = new zzox[]{zzoxVar, zzoxVar2, zzoxVar3, zzoxVar4, zzoxVar5, zzoxVar6, zzoxVar7, zzoxVar8, zzoxVar9, zzoxVar10};
    }

    private zzox(String str, int i10, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzox[] values() {
        return (zzox[]) zzn.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
