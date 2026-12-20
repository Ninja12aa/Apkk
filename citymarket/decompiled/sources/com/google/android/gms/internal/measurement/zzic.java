package com.google.android.gms.internal.measurement;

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
public final class zzic {
    public static final zzic zza;
    public static final zzic zzb;
    public static final zzic zzc;
    public static final zzic zzd;
    public static final zzic zze;
    public static final zzic zzf;
    public static final zzic zzg;
    public static final zzic zzh;
    public static final zzic zzi;
    public static final zzic zzj;
    private static final /* synthetic */ zzic[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    static {
        zzic zzicVar = new zzic("VOID", 0, Void.class, Void.class, null);
        zza = zzicVar;
        Class cls = Integer.TYPE;
        zzic zzicVar2 = new zzic("INT", 1, cls, Integer.class, 0);
        zzb = zzicVar2;
        zzic zzicVar3 = new zzic("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzicVar3;
        zzic zzicVar4 = new zzic("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzicVar4;
        zzic zzicVar5 = new zzic("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzicVar5;
        zzic zzicVar6 = new zzic("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzicVar6;
        zzic zzicVar7 = new zzic("STRING", 6, String.class, String.class, "");
        zzg = zzicVar7;
        zzic zzicVar8 = new zzic("BYTE_STRING", 7, zzgr.class, zzgr.class, zzgr.zzb);
        zzh = zzicVar8;
        zzic zzicVar9 = new zzic("ENUM", 8, cls, Integer.class, null);
        zzi = zzicVar9;
        zzic zzicVar10 = new zzic("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzicVar10;
        zzn = new zzic[]{zzicVar, zzicVar2, zzicVar3, zzicVar4, zzicVar5, zzicVar6, zzicVar7, zzicVar8, zzicVar9, zzicVar10};
    }

    private zzic(String str, int i10, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzic[] values() {
        return (zzic[]) zzn.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
