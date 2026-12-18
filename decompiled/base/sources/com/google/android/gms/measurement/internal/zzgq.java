package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqu;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@21.3.0 */
/* loaded from: classes.dex */
final class zzgq implements Callable {
    final /* synthetic */ zzau zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzgv zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgq(zzgv zzgvVar, zzau zzauVar, String str) {
        this.zzc = zzgvVar;
        this.zza = zzauVar;
        this.zzb = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x038a A[Catch: all -> 0x00a9, LOOP:2: B:108:0x0384->B:110:0x038a, LOOP_END, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0427 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0449 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04b8 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0520 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0536 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0541 A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x059c A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x046c A[Catch: all -> 0x00a9, TryCatch #3 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x0166, B:42:0x016d, B:44:0x0182, B:46:0x0192, B:48:0x019a, B:50:0x01a0, B:51:0x01a3, B:53:0x01b2, B:55:0x01b8, B:57:0x01cc, B:60:0x01d6, B:61:0x01e7, B:63:0x01eb, B:66:0x01f6, B:70:0x0216, B:72:0x024d, B:74:0x0255, B:76:0x025b, B:78:0x0276, B:80:0x0280, B:81:0x028d, B:82:0x029f, B:84:0x02a5, B:91:0x02bd, B:93:0x02e8, B:95:0x0309, B:97:0x0317, B:99:0x0323, B:100:0x0336, B:102:0x033c, B:105:0x034c, B:106:0x034f, B:107:0x037e, B:108:0x0384, B:110:0x038a, B:112:0x03c0, B:114:0x0427, B:115:0x043b, B:117:0x0449, B:119:0x047a, B:120:0x04b2, B:122:0x04b8, B:125:0x04cb, B:130:0x04d8, B:132:0x0520, B:133:0x052e, B:135:0x0536, B:136:0x0539, B:138:0x0541, B:139:0x054a, B:142:0x0561, B:143:0x0564, B:145:0x059c, B:146:0x05a5, B:156:0x0547, B:157:0x046c, B:163:0x02c1, B:167:0x0600, B:169:0x014c, B:171:0x0152), top: B:13:0x0082, inners: #1, #2 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object call() {
        zzlh zzlhVar;
        zzlh zzlhVar2;
        byte[] bArr;
        zzlh zzlhVar3;
        zzlm zzlmVar;
        com.google.android.gms.internal.measurement.zzga zzgaVar;
        zzh zzhVar;
        com.google.android.gms.internal.measurement.zzgc zzgcVar;
        boolean z;
        zzaq zzn;
        String str;
        String str2;
        zzaq zzc;
        long j;
        String str3;
        com.google.android.gms.internal.measurement.zzfs zze;
        zzar zzarVar;
        long zzn2;
        long zzp;
        String zzD;
        zzlhVar = this.zzc.zza;
        zzlhVar.zzA();
        zzlhVar2 = this.zzc.zza;
        zzip zzr = zzlhVar2.zzr();
        zzau zzauVar = this.zza;
        String str4 = this.zzb;
        zzr.zzg();
        zzgd.zzO();
        Preconditions.checkNotNull(zzauVar);
        Preconditions.checkNotEmpty(str4);
        if (!zzr.zzt.zzf().zzs(str4, zzeg.zzU)) {
            zzr.zzt.zzaA().zzc().zzb("Generating ScionPayload disabled. packageName", str4);
            return new byte[0];
        }
        if (!"_iap".equals(zzauVar.zza) && !"_iapx".equals(zzauVar.zza)) {
            zzr.zzt.zzaA().zzc().zzc("Generating a payload for this event is not available. package_name, event_name", str4, zzauVar.zza);
            return null;
        }
        com.google.android.gms.internal.measurement.zzga zza = com.google.android.gms.internal.measurement.zzgb.zza();
        zzr.zzf.zzh().zzw();
        try {
            zzh zzj = zzr.zzf.zzh().zzj(str4);
            if (zzj == null) {
                zzr.zzt.zzaA().zzc().zzb("Log and bundle not available. package_name", str4);
                return new byte[0];
            }
            if (!zzj.zzan()) {
                zzr.zzt.zzaA().zzc().zzb("Log and bundle disabled. package_name", str4);
                return new byte[0];
            }
            com.google.android.gms.internal.measurement.zzgc zzu = com.google.android.gms.internal.measurement.zzgd.zzu();
            zzu.zzad(1);
            zzu.zzZ("android");
            if (!TextUtils.isEmpty(zzj.zzv())) {
                zzu.zzD(zzj.zzv());
            }
            if (!TextUtils.isEmpty(zzj.zzx())) {
                zzu.zzF((String) Preconditions.checkNotNull(zzj.zzx()));
            }
            if (!TextUtils.isEmpty(zzj.zzy())) {
                zzu.zzG((String) Preconditions.checkNotNull(zzj.zzy()));
            }
            if (zzj.zzb() != -2147483648L) {
                zzu.zzH((int) zzj.zzb());
            }
            zzu.zzV(zzj.zzm());
            zzu.zzP(zzj.zzk());
            String zzA = zzj.zzA();
            String zzt = zzj.zzt();
            if (!TextUtils.isEmpty(zzA)) {
                zzu.zzU(zzA);
            } else if (!TextUtils.isEmpty(zzt)) {
                zzu.zzC(zzt);
            }
            zzpz.zzc();
            if (zzr.zzt.zzf().zzs(null, zzeg.zzaE)) {
                zzu.zzaj(zzj.zzr());
            }
            zzhb zzq = zzr.zzf.zzq(str4);
            zzu.zzM(zzj.zzj());
            if (zzr.zzt.zzJ() && zzr.zzt.zzf().zzt(zzu.zzaq()) && zzq.zzj(zzha.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                zzu.zzO(null);
            }
            zzu.zzL(zzq.zzi());
            if (zzq.zzj(zzha.AD_STORAGE) && zzj.zzam()) {
                Pair zzd = zzr.zzf.zzs().zzd(zzj.zzv(), zzq);
                if (zzj.zzam() && !TextUtils.isEmpty((CharSequence) zzd.first)) {
                    try {
                        zzu.zzae(zzip.zza((String) zzd.first, Long.toString(zzauVar.zzd)));
                        Object obj = zzd.second;
                        if (obj != null) {
                            zzu.zzX(((Boolean) obj).booleanValue());
                        }
                    } catch (SecurityException e) {
                        zzr.zzt.zzaA().zzc().zzb("Resettable device id encryption failed", e.getMessage());
                        bArr = new byte[0];
                        zzlhVar3 = zzr.zzf;
                        zzlhVar3.zzh().zzx();
                        return bArr;
                    }
                }
            }
            zzr.zzt.zzg().zzv();
            zzu.zzN(Build.MODEL);
            zzr.zzt.zzg().zzv();
            zzu.zzY(Build.VERSION.RELEASE);
            zzu.zzak((int) zzr.zzt.zzg().zzb());
            zzu.zzao(zzr.zzt.zzg().zzc());
            try {
                if (zzq.zzj(zzha.ANALYTICS_STORAGE) && zzj.zzw() != null) {
                    zzu.zzE(zzip.zza((String) Preconditions.checkNotNull(zzj.zzw()), Long.toString(zzauVar.zzd)));
                }
                if (!TextUtils.isEmpty(zzj.zzz())) {
                    zzu.zzT((String) Preconditions.checkNotNull(zzj.zzz()));
                }
                String zzv = zzj.zzv();
                List zzu2 = zzr.zzf.zzh().zzu(zzv);
                Iterator it = zzu2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzlmVar = null;
                        break;
                    }
                    zzlmVar = (zzlm) it.next();
                    if ("_lte".equals(zzlmVar.zzc)) {
                        break;
                    }
                }
                if (zzlmVar == null || zzlmVar.zze == null) {
                    zzlm zzlmVar2 = new zzlm(zzv, "auto", "_lte", zzr.zzt.zzax().currentTimeMillis(), 0L);
                    zzu2.add(zzlmVar2);
                    zzr.zzf.zzh().zzL(zzlmVar2);
                }
                zzlj zzu3 = zzr.zzf.zzu();
                zzu3.zzt.zzaA().zzj().zza("Checking account type status for ad personalization signals");
                try {
                    if (zzu3.zzt.zzg().zze()) {
                        String zzv2 = zzj.zzv();
                        Preconditions.checkNotNull(zzv2);
                        if (zzj.zzam() && zzu3.zzf.zzm().zzn(zzv2)) {
                            zzu3.zzt.zzaA().zzc().zza("Turning off ad personalization due to account type");
                            Iterator it2 = zzu2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                if ("_npa".equals(((zzlm) it2.next()).zzc)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            long currentTimeMillis = zzu3.zzt.zzax().currentTimeMillis();
                            zzgaVar = zza;
                            zzgcVar = zzu;
                            zzhVar = zzj;
                            z = true;
                            zzu2.add(new zzlm(zzv2, "auto", "_npa", currentTimeMillis, 1L));
                            com.google.android.gms.internal.measurement.zzgm[] zzgmVarArr = new com.google.android.gms.internal.measurement.zzgm[zzu2.size()];
                            for (int i = 0; i < zzu2.size(); i++) {
                                com.google.android.gms.internal.measurement.zzgl zzd2 = com.google.android.gms.internal.measurement.zzgm.zzd();
                                zzd2.zzf(((zzlm) zzu2.get(i)).zzc);
                                zzd2.zzg(((zzlm) zzu2.get(i)).zzd);
                                zzr.zzf.zzu().zzv(zzd2, ((zzlm) zzu2.get(i)).zze);
                                zzgmVarArr[i] = (com.google.android.gms.internal.measurement.zzgm) zzd2.zzaD();
                            }
                            zzgcVar.zzj(Arrays.asList(zzgmVarArr));
                            zzeu zzb = zzeu.zzb(zzauVar);
                            zzr.zzt.zzv().zzL(zzb.zzd, zzr.zzf.zzh().zzi(str4));
                            zzr.zzt.zzv().zzN(zzb, zzr.zzt.zzf().zzd(str4));
                            Bundle bundle = zzb.zzd;
                            bundle.putLong("_c", 1L);
                            zzr.zzt.zzaA().zzc().zza("Marking in-app purchase as real-time");
                            bundle.putLong("_r", 1L);
                            bundle.putString("_o", zzauVar.zzc);
                            if (zzr.zzt.zzv().zzaf(zzgcVar.zzaq())) {
                                zzr.zzt.zzv().zzP(bundle, "_dbg", 1L);
                                zzr.zzt.zzv().zzP(bundle, "_r", 1L);
                            }
                            zzn = zzr.zzf.zzh().zzn(str4, zzauVar.zza);
                            if (zzn != null) {
                                str2 = null;
                                zzc = new zzaq(str4, zzauVar.zza, 0L, 0L, 0L, zzauVar.zzd, 0L, null, null, null, null);
                                str = str4;
                                j = 0;
                            } else {
                                str = str4;
                                str2 = null;
                                long j2 = zzn.zzf;
                                zzc = zzn.zzc(zzauVar.zzd);
                                j = j2;
                            }
                            zzaq zzaqVar = zzc;
                            zzr.zzf.zzh().zzE(zzaqVar);
                            zzap zzapVar = new zzap(zzr.zzt, zzauVar.zzc, str, zzauVar.zza, zzauVar.zzd, j, bundle);
                            str3 = str;
                            zze = com.google.android.gms.internal.measurement.zzft.zze();
                            zze.zzm(zzapVar.zzd);
                            zze.zzi(zzapVar.zzb);
                            zze.zzl(zzapVar.zze);
                            zzarVar = new zzar(zzapVar.zzf);
                            while (zzarVar.hasNext()) {
                                String next = zzarVar.next();
                                zzfw zze2 = com.google.android.gms.internal.measurement.zzfx.zze();
                                zze2.zzj(next);
                                Object zzf = zzapVar.zzf.zzf(next);
                                if (zzf != null) {
                                    zzr.zzf.zzu().zzu(zze2, zzf);
                                    zze.zze(zze2);
                                }
                            }
                            zzgcVar.zzk(zze);
                            com.google.android.gms.internal.measurement.zzge zza2 = com.google.android.gms.internal.measurement.zzgg.zza();
                            com.google.android.gms.internal.measurement.zzfu zza3 = com.google.android.gms.internal.measurement.zzfv.zza();
                            zza3.zza(zzaqVar.zzc);
                            zza3.zzb(zzauVar.zza);
                            zza2.zza(zza3);
                            zzgcVar.zzaa(zza2);
                            zzgcVar.zzf(zzr.zzf.zzf().zza(zzhVar.zzv(), Collections.EMPTY_LIST, zzgcVar.zzau(), Long.valueOf(zze.zzc()), Long.valueOf(zze.zzc())));
                            if (zze.zzq()) {
                                zzgcVar.zzai(zze.zzc());
                                zzgcVar.zzQ(zze.zzc());
                            }
                            zzn2 = zzhVar.zzn();
                            if (zzn2 != 0) {
                                zzgcVar.zzab(zzn2);
                            }
                            zzp = zzhVar.zzp();
                            if (zzp == 0) {
                                zzgcVar.zzac(zzp);
                            } else if (zzn2 != 0) {
                                zzgcVar.zzac(zzn2);
                            }
                            zzD = zzhVar.zzD();
                            zzqu.zzc();
                            if (zzr.zzt.zzf().zzs(str3, zzeg.zzao) && zzD != null) {
                                zzgcVar.zzah(zzD);
                            }
                            zzhVar.zzG();
                            zzgcVar.zzI((int) zzhVar.zzo());
                            zzr.zzt.zzf().zzh();
                            zzgcVar.zzam(79000L);
                            zzgcVar.zzal(zzr.zzt.zzax().currentTimeMillis());
                            zzgcVar.zzag(z);
                            if (zzr.zzt.zzf().zzs(str2, zzeg.zzas)) {
                                zzr.zzf.zzC(zzgcVar.zzaq(), zzgcVar);
                            }
                            com.google.android.gms.internal.measurement.zzga zzgaVar2 = zzgaVar;
                            zzgaVar2.zza(zzgcVar);
                            zzh zzhVar2 = zzhVar;
                            zzhVar2.zzad(zzgcVar.zzd());
                            zzhVar2.zzab(zzgcVar.zzc());
                            zzr.zzf.zzh().zzD(zzhVar2);
                            zzr.zzf.zzh().zzC();
                            return zzr.zzf.zzu().zzz(((com.google.android.gms.internal.measurement.zzgb) zzgaVar2.zzaD()).zzbx());
                        }
                        zzgaVar = zza;
                        zzhVar = zzj;
                        zzgcVar = zzu;
                    } else {
                        zzgaVar = zza;
                        zzhVar = zzj;
                        zzgcVar = zzu;
                    }
                    return zzr.zzf.zzu().zzz(((com.google.android.gms.internal.measurement.zzgb) zzgaVar2.zzaD()).zzbx());
                } catch (IOException e2) {
                    zzr.zzt.zzaA().zzd().zzc("Data loss. Failed to bundle and serialize. appId", zzet.zzn(str3), e2);
                    return str2;
                }
                z = true;
                com.google.android.gms.internal.measurement.zzgm[] zzgmVarArr2 = new com.google.android.gms.internal.measurement.zzgm[zzu2.size()];
                while (i < zzu2.size()) {
                }
                zzgcVar.zzj(Arrays.asList(zzgmVarArr2));
                zzeu zzb2 = zzeu.zzb(zzauVar);
                zzr.zzt.zzv().zzL(zzb2.zzd, zzr.zzf.zzh().zzi(str4));
                zzr.zzt.zzv().zzN(zzb2, zzr.zzt.zzf().zzd(str4));
                Bundle bundle2 = zzb2.zzd;
                bundle2.putLong("_c", 1L);
                zzr.zzt.zzaA().zzc().zza("Marking in-app purchase as real-time");
                bundle2.putLong("_r", 1L);
                bundle2.putString("_o", zzauVar.zzc);
                if (zzr.zzt.zzv().zzaf(zzgcVar.zzaq())) {
                }
                zzn = zzr.zzf.zzh().zzn(str4, zzauVar.zza);
                if (zzn != null) {
                }
                zzaq zzaqVar2 = zzc;
                zzr.zzf.zzh().zzE(zzaqVar2);
                zzap zzapVar2 = new zzap(zzr.zzt, zzauVar.zzc, str, zzauVar.zza, zzauVar.zzd, j, bundle2);
                str3 = str;
                zze = com.google.android.gms.internal.measurement.zzft.zze();
                zze.zzm(zzapVar2.zzd);
                zze.zzi(zzapVar2.zzb);
                zze.zzl(zzapVar2.zze);
                zzarVar = new zzar(zzapVar2.zzf);
                while (zzarVar.hasNext()) {
                }
                zzgcVar.zzk(zze);
                com.google.android.gms.internal.measurement.zzge zza22 = com.google.android.gms.internal.measurement.zzgg.zza();
                com.google.android.gms.internal.measurement.zzfu zza32 = com.google.android.gms.internal.measurement.zzfv.zza();
                zza32.zza(zzaqVar2.zzc);
                zza32.zzb(zzauVar.zza);
                zza22.zza(zza32);
                zzgcVar.zzaa(zza22);
                zzgcVar.zzf(zzr.zzf.zzf().zza(zzhVar.zzv(), Collections.EMPTY_LIST, zzgcVar.zzau(), Long.valueOf(zze.zzc()), Long.valueOf(zze.zzc())));
                if (zze.zzq()) {
                }
                zzn2 = zzhVar.zzn();
                if (zzn2 != 0) {
                }
                zzp = zzhVar.zzp();
                if (zzp == 0) {
                }
                zzD = zzhVar.zzD();
                zzqu.zzc();
                if (zzr.zzt.zzf().zzs(str3, zzeg.zzao)) {
                    zzgcVar.zzah(zzD);
                }
                zzhVar.zzG();
                zzgcVar.zzI((int) zzhVar.zzo());
                zzr.zzt.zzf().zzh();
                zzgcVar.zzam(79000L);
                zzgcVar.zzal(zzr.zzt.zzax().currentTimeMillis());
                zzgcVar.zzag(z);
                if (zzr.zzt.zzf().zzs(str2, zzeg.zzas)) {
                }
                com.google.android.gms.internal.measurement.zzga zzgaVar22 = zzgaVar;
                zzgaVar22.zza(zzgcVar);
                zzh zzhVar22 = zzhVar;
                zzhVar22.zzad(zzgcVar.zzd());
                zzhVar22.zzab(zzgcVar.zzc());
                zzr.zzf.zzh().zzD(zzhVar22);
                zzr.zzf.zzh().zzC();
            } catch (SecurityException e3) {
                zzr.zzt.zzaA().zzc().zzb("app instance id encryption failed", e3.getMessage());
                bArr = new byte[0];
                zzlhVar3 = zzr.zzf;
                zzlhVar3.zzh().zzx();
                return bArr;
            }
        } finally {
            zzr.zzf.zzh().zzx();
        }
    }
}
