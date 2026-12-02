package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W0 {
    public static final W0 zza;
    public static final W0 zzb;
    public static final W0 zzc;
    public static final W0 zzd;
    public static final W0 zze;
    public static final W0 zzf;
    public static final W0 zzg;
    public static final W0 zzh;
    public static final W0 zzi;
    public static final W0 zzj;
    public static final W0 zzk;
    public static final W0 zzl;
    public static final W0 zzm;
    public static final W0 zzn;
    public static final W0 zzo;
    public static final W0 zzp;
    public static final W0 zzq;
    public static final W0 zzr;
    private static final /* synthetic */ W0[] zzs;
    private final X0 zzt;

    static {
        W0 w02 = new W0("DOUBLE", 0, X0.zzd);
        zza = w02;
        W0 w03 = new W0("FLOAT", 1, X0.zzc);
        zzb = w03;
        X0 x02 = X0.zzb;
        W0 w04 = new W0("INT64", 2, x02);
        zzc = w04;
        W0 w05 = new W0("UINT64", 3, x02);
        zzd = w05;
        X0 x03 = X0.zza;
        W0 w06 = new W0("INT32", 4, x03);
        zze = w06;
        W0 w07 = new W0("FIXED64", 5, x02);
        zzf = w07;
        W0 w08 = new W0("FIXED32", 6, x03);
        zzg = w08;
        W0 w09 = new W0("BOOL", 7, X0.zze);
        zzh = w09;
        W0 w010 = new W0("STRING", 8, X0.zzf);
        zzi = w010;
        X0 x04 = X0.zzi;
        W0 w011 = new W0("GROUP", 9, x04);
        zzj = w011;
        W0 w012 = new W0("MESSAGE", 10, x04);
        zzk = w012;
        W0 w013 = new W0("BYTES", 11, X0.zzg);
        zzl = w013;
        W0 w014 = new W0("UINT32", 12, x03);
        zzm = w014;
        W0 w015 = new W0("ENUM", 13, X0.zzh);
        zzn = w015;
        W0 w016 = new W0("SFIXED32", 14, x03);
        zzo = w016;
        W0 w017 = new W0("SFIXED64", 15, x02);
        zzp = w017;
        W0 w018 = new W0("SINT32", 16, x03);
        zzq = w018;
        W0 w019 = new W0("SINT64", 17, x02);
        zzr = w019;
        zzs = new W0[]{w02, w03, w04, w05, w06, w07, w08, w09, w010, w011, w012, w013, w014, w015, w016, w017, w018, w019};
    }

    public W0(String str, int i6, X0 x02) {
        this.zzt = x02;
    }

    public static W0[] values() {
        return (W0[]) zzs.clone();
    }

    public final X0 a() {
        return this.zzt;
    }
}
