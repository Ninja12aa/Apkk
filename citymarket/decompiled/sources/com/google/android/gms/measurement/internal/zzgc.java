package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.android.gms.internal.measurement.zzmg;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zzgc implements Callable<byte[]> {
    final /* synthetic */ zzas zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzgh zzc;

    zzgc(zzgh zzghVar, zzas zzasVar, String str) {
        this.zzc = zzghVar;
        this.zza = zzasVar;
        this.zzb = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0166, code lost:
    
        if (android.text.TextUtils.isEmpty(r8) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01ba, code lost:
    
        if (android.text.TextUtils.isEmpty(null) == false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03bf A[Catch: all -> 0x00a7, LOOP:2: B:99:0x03b9->B:101:0x03bf, LOOP_END, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x045e A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0486 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x050c A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0578 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x058e A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0599 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04bc A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a0 A[Catch: all -> 0x00a7, SecurityException -> 0x0297, TRY_LEAVE, TryCatch #1 {SecurityException -> 0x0297, blocks: (B:63:0x0281, B:65:0x0290, B:145:0x029a, B:147:0x02a0), top: B:62:0x0281, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020b A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x022a A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018f A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b0 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c0 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01db A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f1 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0290 A[Catch: all -> 0x00a7, SecurityException -> 0x0297, TryCatch #1 {SecurityException -> 0x0297, blocks: (B:63:0x0281, B:65:0x0290, B:145:0x029a, B:147:0x02a0), top: B:62:0x0281, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c1 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e6 A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02fc A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x034a A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:14:0x007f, B:16:0x008b, B:17:0x009a, B:20:0x00aa, B:22:0x00b0, B:23:0x00c0, B:25:0x00d7, B:26:0x00de, B:28:0x00e8, B:29:0x00f5, B:31:0x00ff, B:32:0x010c, B:34:0x0117, B:35:0x011f, B:37:0x014a, B:39:0x0154, B:40:0x017a, B:42:0x018f, B:44:0x019f, B:46:0x01b0, B:48:0x01b6, B:50:0x01bc, B:51:0x01c0, B:54:0x01ca, B:56:0x01db, B:57:0x01e2, B:59:0x01f1, B:61:0x024a, B:63:0x0281, B:65:0x0290, B:68:0x02b7, B:70:0x02c1, B:71:0x02ce, B:72:0x02e0, B:74:0x02e6, B:80:0x02fc, B:82:0x0327, B:84:0x034a, B:86:0x0357, B:88:0x0363, B:89:0x0376, B:91:0x037c, B:95:0x038e, B:96:0x0394, B:98:0x03b2, B:99:0x03b9, B:101:0x03bf, B:103:0x03f7, B:105:0x045e, B:106:0x0478, B:108:0x0486, B:109:0x04d1, B:110:0x0506, B:112:0x050c, B:115:0x051f, B:120:0x052c, B:122:0x0578, B:123:0x0586, B:125:0x058e, B:126:0x0591, B:128:0x0599, B:129:0x05a2, B:139:0x059f, B:140:0x04bc, B:141:0x0300, B:145:0x029a, B:147:0x02a0, B:151:0x0629, B:152:0x01f7, B:154:0x020b, B:157:0x0215, B:158:0x0226, B:160:0x022a, B:163:0x0235, B:164:0x0158, B:166:0x015e, B:167:0x0162, B:169:0x0168, B:170:0x016c, B:173:0x0173), top: B:13:0x007f, inners: #0, #1 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ byte[] call() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzg zzs;
        zzaf zzt;
        zzae zzc;
        zzdz<Boolean> zzdzVar;
        Pair<String, Boolean> zzc2;
        Object obj;
        byte[] bArr;
        List<zzkn> zzl;
        Iterator<zzkn> it;
        zzkn zzknVar;
        zzkk zzm;
        int i10;
        zzao zzf;
        zzg zzgVar;
        com.google.android.gms.internal.measurement.zzdh zzdhVar;
        String str;
        Bundle bundle;
        com.google.android.gms.internal.measurement.zzdj zzdjVar;
        byte[] bArr2;
        zzao zza;
        long j10;
        com.google.android.gms.internal.measurement.zzdb zzk;
        zzap zzapVar;
        long zzr;
        long zzp;
        zzkiVar = this.zzc.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzc.zza;
        zzhw zzl2 = zzkiVar2.zzl();
        zzas zzasVar = this.zza;
        String str2 = this.zzb;
        zzl2.zzg();
        zzfp.zzP();
        Preconditions.checkNotNull(zzasVar);
        Preconditions.checkNotEmpty(str2);
        if (!zzl2.zzs.zzc().zzn(str2, zzea.zzU)) {
            zzl2.zzs.zzau().zzj().zzb("Generating ScionPayload disabled. packageName", str2);
            return new byte[0];
        }
        if (!"_iap".equals(zzasVar.zza) && !"_iapx".equals(zzasVar.zza)) {
            zzl2.zzs.zzau().zzj().zzc("Generating a payload for this event is not available. package_name, event_name", str2, zzasVar.zza);
            return null;
        }
        com.google.android.gms.internal.measurement.zzdh zzc3 = com.google.android.gms.internal.measurement.zzdi.zzc();
        zzl2.zzf.zzi().zzb();
        try {
            zzs = zzl2.zzf.zzi().zzs(str2);
        } finally {
        }
        if (zzs == null) {
            zzl2.zzs.zzau().zzj().zzb("Log and bundle not available. package_name", str2);
        } else if (zzs.zzF()) {
            com.google.android.gms.internal.measurement.zzdj zzaj = com.google.android.gms.internal.measurement.zzdk.zzaj();
            zzaj.zza(1);
            zzaj.zzA("android");
            if (!TextUtils.isEmpty(zzs.zzc())) {
                zzaj.zzH(zzs.zzc());
            }
            if (!TextUtils.isEmpty(zzs.zzx())) {
                zzaj.zzF((String) Preconditions.checkNotNull(zzs.zzx()));
            }
            if (!TextUtils.isEmpty(zzs.zzt())) {
                zzaj.zzI((String) Preconditions.checkNotNull(zzs.zzt()));
            }
            if (zzs.zzv() != -2147483648L) {
                zzaj.zzab((int) zzs.zzv());
            }
            zzaj.zzJ(zzs.zzz());
            zzaj.zzal(zzs.zzD());
            String zzf2 = zzs.zzf();
            String zzh = zzs.zzh();
            zzmg.zzb();
            if (!zzl2.zzs.zzc().zzn(zzs.zzc(), zzea.zzag)) {
                if (!TextUtils.isEmpty(zzf2)) {
                    zzaj.zzW(zzf2);
                    zzt = zzl2.zzf.zzt(str2);
                    zzaj.zzR(zzs.zzB());
                    if (zzl2.zzs.zzF()) {
                    }
                    zzlf.zzb();
                    zzc = zzl2.zzs.zzc();
                    zzdzVar = zzea.zzaw;
                    if (zzc.zzn(null, zzdzVar)) {
                    }
                    zzlf.zzb();
                    if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                    }
                    zzc2 = zzl2.zzf.zzn().zzc(zzs.zzc(), zzt);
                    if (zzs.zzaf()) {
                    }
                    zzl2.zzs.zzz().zzv();
                    zzaj.zzC(Build.MODEL);
                    zzl2.zzs.zzz().zzv();
                    zzaj.zzB(Build.VERSION.RELEASE);
                    zzaj.zzE((int) zzl2.zzs.zzz().zzb());
                    zzaj.zzD(zzl2.zzs.zzz().zzc());
                    zzlf.zzb();
                    if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                    }
                    if (zzs.zzd() != null) {
                    }
                    if (!TextUtils.isEmpty(zzs.zzn())) {
                    }
                    String zzc4 = zzs.zzc();
                    zzl = zzl2.zzf.zzi().zzl(zzc4);
                    it = zzl.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    if (zzknVar != null) {
                    }
                    zzkn zzknVar2 = new zzkn(zzc4, "auto", "_lte", zzl2.zzs.zzay().currentTimeMillis(), 0L);
                    zzl.add(zzknVar2);
                    zzl2.zzf.zzi().zzj(zzknVar2);
                    zzm = zzl2.zzf.zzm();
                    zzm.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                    if (zzm.zzs.zzz().zzf()) {
                    }
                    com.google.android.gms.internal.measurement.zzdv[] zzdvVarArr = new com.google.android.gms.internal.measurement.zzdv[zzl.size()];
                    while (i10 < zzl.size()) {
                    }
                    zzaj.zzp(Arrays.asList(zzdvVarArr));
                    zzen zza2 = zzen.zza(zzasVar);
                    zzl2.zzs.zzl().zzH(zza2.zzd, zzl2.zzf.zzi().zzK(str2));
                    zzl2.zzs.zzl().zzG(zza2, zzl2.zzs.zzc().zzd(str2));
                    Bundle bundle2 = zza2.zzd;
                    bundle2.putLong("_c", 1L);
                    zzl2.zzs.zzau().zzj().zza("Marking in-app purchase as real-time");
                    bundle2.putLong("_r", 1L);
                    bundle2.putString("_o", zzasVar.zzc);
                    if (zzl2.zzs.zzl().zzT(zzaj.zzG())) {
                    }
                    zzf = zzl2.zzf.zzi().zzf(str2, zzasVar.zza);
                    if (zzf == null) {
                    }
                    zzl2.zzf.zzi().zzh(zza);
                    zzan zzanVar = new zzan(zzl2.zzs, zzasVar.zzc, str, zzasVar.zza, zzasVar.zzd, j10, bundle);
                    zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
                    zzk.zzo(zzanVar.zzd);
                    zzk.zzl(zzanVar.zzb);
                    zzk.zzq(zzanVar.zze);
                    zzapVar = new zzap(zzanVar.zzf);
                    while (zzapVar.hasNext()) {
                    }
                    com.google.android.gms.internal.measurement.zzdj zzdjVar2 = zzdjVar;
                    zzdjVar2.zzf(zzk);
                    com.google.android.gms.internal.measurement.zzdl zza3 = com.google.android.gms.internal.measurement.zzdp.zza();
                    com.google.android.gms.internal.measurement.zzdd zza4 = com.google.android.gms.internal.measurement.zzde.zza();
                    zza4.zzb(zza.zzc);
                    zza4.zza(zzasVar.zza);
                    zza3.zza(zza4);
                    zzdjVar2.zzaj(zza3);
                    zzdjVar2.zzY(zzl2.zzf.zzk().zzb(zzgVar.zzc(), Collections.emptyList(), zzdjVar2.zzj(), Long.valueOf(zzk.zzn()), Long.valueOf(zzk.zzn())));
                    if (zzk.zzm()) {
                    }
                    zzr = zzgVar.zzr();
                    if (zzr != 0) {
                    }
                    zzp = zzgVar.zzp();
                    if (zzp != 0) {
                    }
                    zzgVar.zzN();
                    zzdjVar2.zzS((int) zzgVar.zzI());
                    zzl2.zzs.zzc().zzf();
                    zzdjVar2.zzK(39065L);
                    zzdjVar2.zzr(zzl2.zzs.zzay().currentTimeMillis());
                    zzdjVar2.zzX(true);
                    com.google.android.gms.internal.measurement.zzdh zzdhVar2 = zzdhVar;
                    zzdhVar2.zzb(zzdjVar2);
                    zzg zzgVar2 = zzgVar;
                    zzgVar2.zzq(zzdjVar2.zzs());
                    zzgVar2.zzs(zzdjVar2.zzu());
                    zzl2.zzf.zzi().zzt(zzgVar2);
                    zzl2.zzf.zzi().zzc();
                    return zzl2.zzf.zzm().zzs(zzdhVar2.zzaA().zzbp());
                }
                if (!TextUtils.isEmpty(zzh)) {
                    zzaj.zzai(zzh);
                }
                zzt = zzl2.zzf.zzt(str2);
                zzaj.zzR(zzs.zzB());
                if (zzl2.zzs.zzF()) {
                }
                zzlf.zzb();
                zzc = zzl2.zzs.zzc();
                zzdzVar = zzea.zzaw;
                if (zzc.zzn(null, zzdzVar)) {
                }
                zzlf.zzb();
                if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                }
                zzc2 = zzl2.zzf.zzn().zzc(zzs.zzc(), zzt);
                if (zzs.zzaf()) {
                }
                zzl2.zzs.zzz().zzv();
                zzaj.zzC(Build.MODEL);
                zzl2.zzs.zzz().zzv();
                zzaj.zzB(Build.VERSION.RELEASE);
                zzaj.zzE((int) zzl2.zzs.zzz().zzb());
                zzaj.zzD(zzl2.zzs.zzz().zzc());
                zzlf.zzb();
                if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                }
                if (zzs.zzd() != null) {
                }
                if (!TextUtils.isEmpty(zzs.zzn())) {
                }
                String zzc42 = zzs.zzc();
                zzl = zzl2.zzf.zzi().zzl(zzc42);
                it = zzl.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                if (zzknVar != null) {
                }
                zzkn zzknVar22 = new zzkn(zzc42, "auto", "_lte", zzl2.zzs.zzay().currentTimeMillis(), 0L);
                zzl.add(zzknVar22);
                zzl2.zzf.zzi().zzj(zzknVar22);
                zzm = zzl2.zzf.zzm();
                zzm.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                if (zzm.zzs.zzz().zzf()) {
                }
                com.google.android.gms.internal.measurement.zzdv[] zzdvVarArr2 = new com.google.android.gms.internal.measurement.zzdv[zzl.size()];
                while (i10 < zzl.size()) {
                }
                zzaj.zzp(Arrays.asList(zzdvVarArr2));
                zzen zza22 = zzen.zza(zzasVar);
                zzl2.zzs.zzl().zzH(zza22.zzd, zzl2.zzf.zzi().zzK(str2));
                zzl2.zzs.zzl().zzG(zza22, zzl2.zzs.zzc().zzd(str2));
                Bundle bundle22 = zza22.zzd;
                bundle22.putLong("_c", 1L);
                zzl2.zzs.zzau().zzj().zza("Marking in-app purchase as real-time");
                bundle22.putLong("_r", 1L);
                bundle22.putString("_o", zzasVar.zzc);
                if (zzl2.zzs.zzl().zzT(zzaj.zzG())) {
                }
                zzf = zzl2.zzf.zzi().zzf(str2, zzasVar.zza);
                if (zzf == null) {
                }
                zzl2.zzf.zzi().zzh(zza);
                zzan zzanVar2 = new zzan(zzl2.zzs, zzasVar.zzc, str, zzasVar.zza, zzasVar.zzd, j10, bundle);
                zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
                zzk.zzo(zzanVar2.zzd);
                zzk.zzl(zzanVar2.zzb);
                zzk.zzq(zzanVar2.zze);
                zzapVar = new zzap(zzanVar2.zzf);
                while (zzapVar.hasNext()) {
                }
                com.google.android.gms.internal.measurement.zzdj zzdjVar22 = zzdjVar;
                zzdjVar22.zzf(zzk);
                com.google.android.gms.internal.measurement.zzdl zza32 = com.google.android.gms.internal.measurement.zzdp.zza();
                com.google.android.gms.internal.measurement.zzdd zza42 = com.google.android.gms.internal.measurement.zzde.zza();
                zza42.zzb(zza.zzc);
                zza42.zza(zzasVar.zza);
                zza32.zza(zza42);
                zzdjVar22.zzaj(zza32);
                zzdjVar22.zzY(zzl2.zzf.zzk().zzb(zzgVar.zzc(), Collections.emptyList(), zzdjVar22.zzj(), Long.valueOf(zzk.zzn()), Long.valueOf(zzk.zzn())));
                if (zzk.zzm()) {
                }
                zzr = zzgVar.zzr();
                if (zzr != 0) {
                }
                zzp = zzgVar.zzp();
                if (zzp != 0) {
                }
                zzgVar.zzN();
                zzdjVar22.zzS((int) zzgVar.zzI());
                zzl2.zzs.zzc().zzf();
                zzdjVar22.zzK(39065L);
                zzdjVar22.zzr(zzl2.zzs.zzay().currentTimeMillis());
                zzdjVar22.zzX(true);
                com.google.android.gms.internal.measurement.zzdh zzdhVar22 = zzdhVar;
                zzdhVar22.zzb(zzdjVar22);
                zzg zzgVar22 = zzgVar;
                zzgVar22.zzq(zzdjVar22.zzs());
                zzgVar22.zzs(zzdjVar22.zzu());
                zzl2.zzf.zzi().zzt(zzgVar22);
                zzl2.zzf.zzi().zzc();
                return zzl2.zzf.zzm().zzs(zzdhVar22.zzaA().zzbp());
            }
            String zzj = zzs.zzj();
            try {
                try {
                    if (TextUtils.isEmpty(zzf2)) {
                        if (!TextUtils.isEmpty(zzj)) {
                            zzaj.zzao(zzj);
                        }
                        zzt = zzl2.zzf.zzt(str2);
                        zzaj.zzR(zzs.zzB());
                        if (zzl2.zzs.zzF() && zzl2.zzs.zzc().zzw(zzaj.zzG())) {
                            zzlf.zzb();
                            if (zzl2.zzs.zzc().zzn(null, zzea.zzaw)) {
                                zzaj.zzG();
                                if (!TextUtils.isEmpty(null)) {
                                    zzaj.zzaf(null);
                                }
                            } else if (zzt.zzf()) {
                            }
                            zzl2.zzf.zzi().zzd();
                        }
                        zzlf.zzb();
                        zzc = zzl2.zzs.zzc();
                        zzdzVar = zzea.zzaw;
                        if (zzc.zzn(null, zzdzVar)) {
                            zzaj.zzap(zzt.zzd());
                        }
                        zzlf.zzb();
                        if (zzl2.zzs.zzc().zzn(null, zzdzVar) || zzt.zzf()) {
                            zzc2 = zzl2.zzf.zzn().zzc(zzs.zzc(), zzt);
                            if (zzs.zzaf() && !TextUtils.isEmpty((CharSequence) zzc2.first)) {
                                try {
                                    zzaj.zzL(zzhw.zzc((String) zzc2.first, Long.toString(zzasVar.zzd)));
                                    obj = zzc2.second;
                                    if (obj != null) {
                                        zzaj.zzN(((Boolean) obj).booleanValue());
                                    }
                                } catch (SecurityException e10) {
                                    zzl2.zzs.zzau().zzj().zzb("Resettable device id encryption failed", e10.getMessage());
                                }
                            }
                        }
                        zzl2.zzs.zzz().zzv();
                        zzaj.zzC(Build.MODEL);
                        zzl2.zzs.zzz().zzv();
                        zzaj.zzB(Build.VERSION.RELEASE);
                        zzaj.zzE((int) zzl2.zzs.zzz().zzb());
                        zzaj.zzD(zzl2.zzs.zzz().zzc());
                        zzlf.zzb();
                        if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                            if (!zzt.zzh()) {
                            }
                            if (!TextUtils.isEmpty(zzs.zzn())) {
                                zzaj.zzaa((String) Preconditions.checkNotNull(zzs.zzn()));
                            }
                            String zzc422 = zzs.zzc();
                            zzl = zzl2.zzf.zzi().zzl(zzc422);
                            it = zzl.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zzknVar = null;
                                    break;
                                }
                                zzknVar = it.next();
                                if ("_lte".equals(zzknVar.zzc)) {
                                    break;
                                }
                            }
                            if (zzknVar != null || zzknVar.zze == null) {
                                zzkn zzknVar222 = new zzkn(zzc422, "auto", "_lte", zzl2.zzs.zzay().currentTimeMillis(), 0L);
                                zzl.add(zzknVar222);
                                zzl2.zzf.zzi().zzj(zzknVar222);
                            }
                            zzm = zzl2.zzf.zzm();
                            zzm.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                            if (zzm.zzs.zzz().zzf()) {
                                String zzc5 = zzs.zzc();
                                Preconditions.checkNotNull(zzc5);
                                if (zzs.zzaf() && zzm.zzf.zzf().zzf(zzc5)) {
                                    zzm.zzs.zzau().zzj().zza("Turning off ad personalization due to account type");
                                    Iterator<zzkn> it2 = zzl.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        if ("_npa".equals(it2.next().zzc)) {
                                            it2.remove();
                                            break;
                                        }
                                    }
                                    zzl.add(new zzkn(zzc5, "auto", "_npa", zzm.zzs.zzay().currentTimeMillis(), 1L));
                                }
                            }
                            com.google.android.gms.internal.measurement.zzdv[] zzdvVarArr22 = new com.google.android.gms.internal.measurement.zzdv[zzl.size()];
                            for (i10 = 0; i10 < zzl.size(); i10++) {
                                com.google.android.gms.internal.measurement.zzdu zzj2 = com.google.android.gms.internal.measurement.zzdv.zzj();
                                zzj2.zzb(zzl.get(i10).zzc);
                                zzj2.zza(zzl.get(i10).zzd);
                                zzl2.zzf.zzm().zzc(zzj2, zzl.get(i10).zze);
                                zzdvVarArr22[i10] = zzj2.zzaA();
                            }
                            zzaj.zzp(Arrays.asList(zzdvVarArr22));
                            zzen zza222 = zzen.zza(zzasVar);
                            zzl2.zzs.zzl().zzH(zza222.zzd, zzl2.zzf.zzi().zzK(str2));
                            zzl2.zzs.zzl().zzG(zza222, zzl2.zzs.zzc().zzd(str2));
                            Bundle bundle222 = zza222.zzd;
                            bundle222.putLong("_c", 1L);
                            zzl2.zzs.zzau().zzj().zza("Marking in-app purchase as real-time");
                            bundle222.putLong("_r", 1L);
                            bundle222.putString("_o", zzasVar.zzc);
                            if (zzl2.zzs.zzl().zzT(zzaj.zzG())) {
                                zzl2.zzs.zzl().zzL(bundle222, "_dbg", 1L);
                                zzl2.zzs.zzl().zzL(bundle222, "_r", 1L);
                            }
                            zzf = zzl2.zzf.zzi().zzf(str2, zzasVar.zza);
                            if (zzf == null) {
                                zzdjVar = zzaj;
                                zzgVar = zzs;
                                zzdhVar = zzc3;
                                str = str2;
                                bundle = bundle222;
                                bArr2 = null;
                                zza = new zzao(str2, zzasVar.zza, 0L, 0L, 0L, zzasVar.zzd, 0L, null, null, null, null);
                                j10 = 0;
                            } else {
                                zzgVar = zzs;
                                zzdhVar = zzc3;
                                str = str2;
                                bundle = bundle222;
                                zzdjVar = zzaj;
                                bArr2 = null;
                                long j11 = zzf.zzf;
                                zza = zzf.zza(zzasVar.zzd);
                                j10 = j11;
                            }
                            zzl2.zzf.zzi().zzh(zza);
                            zzan zzanVar22 = new zzan(zzl2.zzs, zzasVar.zzc, str, zzasVar.zza, zzasVar.zzd, j10, bundle);
                            zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
                            zzk.zzo(zzanVar22.zzd);
                            zzk.zzl(zzanVar22.zzb);
                            zzk.zzq(zzanVar22.zze);
                            zzapVar = new zzap(zzanVar22.zzf);
                            while (zzapVar.hasNext()) {
                                String next = zzapVar.next();
                                com.google.android.gms.internal.measurement.zzdf zzn = com.google.android.gms.internal.measurement.zzdg.zzn();
                                zzn.zza(next);
                                Object zza5 = zzanVar22.zzf.zza(next);
                                if (zza5 != null) {
                                    zzl2.zzf.zzm().zzd(zzn, zza5);
                                    zzk.zzg(zzn);
                                }
                            }
                            com.google.android.gms.internal.measurement.zzdj zzdjVar222 = zzdjVar;
                            zzdjVar222.zzf(zzk);
                            com.google.android.gms.internal.measurement.zzdl zza322 = com.google.android.gms.internal.measurement.zzdp.zza();
                            com.google.android.gms.internal.measurement.zzdd zza422 = com.google.android.gms.internal.measurement.zzde.zza();
                            zza422.zzb(zza.zzc);
                            zza422.zza(zzasVar.zza);
                            zza322.zza(zza422);
                            zzdjVar222.zzaj(zza322);
                            zzdjVar222.zzY(zzl2.zzf.zzk().zzb(zzgVar.zzc(), Collections.emptyList(), zzdjVar222.zzj(), Long.valueOf(zzk.zzn()), Long.valueOf(zzk.zzn())));
                            if (zzk.zzm()) {
                                zzdjVar222.zzt(zzk.zzn());
                                zzdjVar222.zzv(zzk.zzn());
                            }
                            zzr = zzgVar.zzr();
                            if (zzr != 0) {
                                zzdjVar222.zzy(zzr);
                            }
                            zzp = zzgVar.zzp();
                            if (zzp != 0) {
                                zzdjVar222.zzw(zzp);
                            } else if (zzr != 0) {
                                zzdjVar222.zzw(zzr);
                            }
                            zzgVar.zzN();
                            zzdjVar222.zzS((int) zzgVar.zzI());
                            zzl2.zzs.zzc().zzf();
                            zzdjVar222.zzK(39065L);
                            zzdjVar222.zzr(zzl2.zzs.zzay().currentTimeMillis());
                            zzdjVar222.zzX(true);
                            com.google.android.gms.internal.measurement.zzdh zzdhVar222 = zzdhVar;
                            zzdhVar222.zzb(zzdjVar222);
                            zzg zzgVar222 = zzgVar;
                            zzgVar222.zzq(zzdjVar222.zzs());
                            zzgVar222.zzs(zzdjVar222.zzu());
                            zzl2.zzf.zzi().zzt(zzgVar222);
                            zzl2.zzf.zzi().zzc();
                            return zzl2.zzf.zzm().zzs(zzdhVar222.zzaA().zzbp());
                        }
                        if (zzs.zzd() != null) {
                            zzaj.zzP(zzhw.zzc((String) Preconditions.checkNotNull(zzs.zzd()), Long.toString(zzasVar.zzd)));
                        }
                        if (!TextUtils.isEmpty(zzs.zzn())) {
                        }
                        String zzc4222 = zzs.zzc();
                        zzl = zzl2.zzf.zzi().zzl(zzc4222);
                        it = zzl.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                        if (zzknVar != null) {
                        }
                        zzkn zzknVar2222 = new zzkn(zzc4222, "auto", "_lte", zzl2.zzs.zzay().currentTimeMillis(), 0L);
                        zzl.add(zzknVar2222);
                        zzl2.zzf.zzi().zzj(zzknVar2222);
                        zzm = zzl2.zzf.zzm();
                        zzm.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                        if (zzm.zzs.zzz().zzf()) {
                        }
                        com.google.android.gms.internal.measurement.zzdv[] zzdvVarArr222 = new com.google.android.gms.internal.measurement.zzdv[zzl.size()];
                        while (i10 < zzl.size()) {
                        }
                        zzaj.zzp(Arrays.asList(zzdvVarArr222));
                        zzen zza2222 = zzen.zza(zzasVar);
                        zzl2.zzs.zzl().zzH(zza2222.zzd, zzl2.zzf.zzi().zzK(str2));
                        zzl2.zzs.zzl().zzG(zza2222, zzl2.zzs.zzc().zzd(str2));
                        Bundle bundle2222 = zza2222.zzd;
                        bundle2222.putLong("_c", 1L);
                        zzl2.zzs.zzau().zzj().zza("Marking in-app purchase as real-time");
                        bundle2222.putLong("_r", 1L);
                        bundle2222.putString("_o", zzasVar.zzc);
                        if (zzl2.zzs.zzl().zzT(zzaj.zzG())) {
                        }
                        zzf = zzl2.zzf.zzi().zzf(str2, zzasVar.zza);
                        if (zzf == null) {
                        }
                        zzl2.zzf.zzi().zzh(zza);
                        zzan zzanVar222 = new zzan(zzl2.zzs, zzasVar.zzc, str, zzasVar.zza, zzasVar.zzd, j10, bundle);
                        zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
                        zzk.zzo(zzanVar222.zzd);
                        zzk.zzl(zzanVar222.zzb);
                        zzk.zzq(zzanVar222.zze);
                        zzapVar = new zzap(zzanVar222.zzf);
                        while (zzapVar.hasNext()) {
                        }
                        com.google.android.gms.internal.measurement.zzdj zzdjVar2222 = zzdjVar;
                        zzdjVar2222.zzf(zzk);
                        com.google.android.gms.internal.measurement.zzdl zza3222 = com.google.android.gms.internal.measurement.zzdp.zza();
                        com.google.android.gms.internal.measurement.zzdd zza4222 = com.google.android.gms.internal.measurement.zzde.zza();
                        zza4222.zzb(zza.zzc);
                        zza4222.zza(zzasVar.zza);
                        zza3222.zza(zza4222);
                        zzdjVar2222.zzaj(zza3222);
                        zzdjVar2222.zzY(zzl2.zzf.zzk().zzb(zzgVar.zzc(), Collections.emptyList(), zzdjVar2222.zzj(), Long.valueOf(zzk.zzn()), Long.valueOf(zzk.zzn())));
                        if (zzk.zzm()) {
                        }
                        zzr = zzgVar.zzr();
                        if (zzr != 0) {
                        }
                        zzp = zzgVar.zzp();
                        if (zzp != 0) {
                        }
                        zzgVar.zzN();
                        zzdjVar2222.zzS((int) zzgVar.zzI());
                        zzl2.zzs.zzc().zzf();
                        zzdjVar2222.zzK(39065L);
                        zzdjVar2222.zzr(zzl2.zzs.zzay().currentTimeMillis());
                        zzdjVar2222.zzX(true);
                        com.google.android.gms.internal.measurement.zzdh zzdhVar2222 = zzdhVar;
                        zzdhVar2222.zzb(zzdjVar2222);
                        zzg zzgVar2222 = zzgVar;
                        zzgVar2222.zzq(zzdjVar2222.zzs());
                        zzgVar2222.zzs(zzdjVar2222.zzu());
                        zzl2.zzf.zzi().zzt(zzgVar2222);
                        zzl2.zzf.zzi().zzc();
                        return zzl2.zzf.zzm().zzs(zzdhVar2222.zzaA().zzbp());
                    }
                    return zzl2.zzf.zzm().zzs(zzdhVar2222.zzaA().zzbp());
                } catch (IOException e11) {
                    zzl2.zzs.zzau().zzb().zzc("Data loss. Failed to bundle and serialize. appId", zzem.zzl(str), e11);
                    return bArr2;
                }
                zzlf.zzb();
                if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
                }
                if (zzs.zzd() != null) {
                }
                if (!TextUtils.isEmpty(zzs.zzn())) {
                }
                String zzc42222 = zzs.zzc();
                zzl = zzl2.zzf.zzi().zzl(zzc42222);
                it = zzl.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                if (zzknVar != null) {
                }
                zzkn zzknVar22222 = new zzkn(zzc42222, "auto", "_lte", zzl2.zzs.zzay().currentTimeMillis(), 0L);
                zzl.add(zzknVar22222);
                zzl2.zzf.zzi().zzj(zzknVar22222);
                zzm = zzl2.zzf.zzm();
                zzm.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                if (zzm.zzs.zzz().zzf()) {
                }
                com.google.android.gms.internal.measurement.zzdv[] zzdvVarArr2222 = new com.google.android.gms.internal.measurement.zzdv[zzl.size()];
                while (i10 < zzl.size()) {
                }
                zzaj.zzp(Arrays.asList(zzdvVarArr2222));
                zzen zza22222 = zzen.zza(zzasVar);
                zzl2.zzs.zzl().zzH(zza22222.zzd, zzl2.zzf.zzi().zzK(str2));
                zzl2.zzs.zzl().zzG(zza22222, zzl2.zzs.zzc().zzd(str2));
                Bundle bundle22222 = zza22222.zzd;
                bundle22222.putLong("_c", 1L);
                zzl2.zzs.zzau().zzj().zza("Marking in-app purchase as real-time");
                bundle22222.putLong("_r", 1L);
                bundle22222.putString("_o", zzasVar.zzc);
                if (zzl2.zzs.zzl().zzT(zzaj.zzG())) {
                }
                zzf = zzl2.zzf.zzi().zzf(str2, zzasVar.zza);
                if (zzf == null) {
                }
                zzl2.zzf.zzi().zzh(zza);
                zzan zzanVar2222 = new zzan(zzl2.zzs, zzasVar.zzc, str, zzasVar.zza, zzasVar.zzd, j10, bundle);
                zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
                zzk.zzo(zzanVar2222.zzd);
                zzk.zzl(zzanVar2222.zzb);
                zzk.zzq(zzanVar2222.zze);
                zzapVar = new zzap(zzanVar2222.zzf);
                while (zzapVar.hasNext()) {
                }
                com.google.android.gms.internal.measurement.zzdj zzdjVar22222 = zzdjVar;
                zzdjVar22222.zzf(zzk);
                com.google.android.gms.internal.measurement.zzdl zza32222 = com.google.android.gms.internal.measurement.zzdp.zza();
                com.google.android.gms.internal.measurement.zzdd zza42222 = com.google.android.gms.internal.measurement.zzde.zza();
                zza42222.zzb(zza.zzc);
                zza42222.zza(zzasVar.zza);
                zza32222.zza(zza42222);
                zzdjVar22222.zzaj(zza32222);
                zzdjVar22222.zzY(zzl2.zzf.zzk().zzb(zzgVar.zzc(), Collections.emptyList(), zzdjVar22222.zzj(), Long.valueOf(zzk.zzn()), Long.valueOf(zzk.zzn())));
                if (zzk.zzm()) {
                }
                zzr = zzgVar.zzr();
                if (zzr != 0) {
                }
                zzp = zzgVar.zzp();
                if (zzp != 0) {
                }
                zzgVar.zzN();
                zzdjVar22222.zzS((int) zzgVar.zzI());
                zzl2.zzs.zzc().zzf();
                zzdjVar22222.zzK(39065L);
                zzdjVar22222.zzr(zzl2.zzs.zzay().currentTimeMillis());
                zzdjVar22222.zzX(true);
                com.google.android.gms.internal.measurement.zzdh zzdhVar22222 = zzdhVar;
                zzdhVar22222.zzb(zzdjVar22222);
                zzg zzgVar22222 = zzgVar;
                zzgVar22222.zzq(zzdjVar22222.zzs());
                zzgVar22222.zzs(zzdjVar22222.zzu());
                zzl2.zzf.zzi().zzt(zzgVar22222);
                zzl2.zzf.zzi().zzc();
            } catch (SecurityException e12) {
                zzl2.zzs.zzau().zzj().zzb("app instance id encryption failed", e12.getMessage());
                bArr = new byte[0];
            }
            zzaj.zzW(zzf2);
            zzt = zzl2.zzf.zzt(str2);
            zzaj.zzR(zzs.zzB());
            if (zzl2.zzs.zzF()) {
                zzlf.zzb();
                if (zzl2.zzs.zzc().zzn(null, zzea.zzaw)) {
                }
                zzl2.zzf.zzi().zzd();
            }
            zzlf.zzb();
            zzc = zzl2.zzs.zzc();
            zzdzVar = zzea.zzaw;
            if (zzc.zzn(null, zzdzVar)) {
            }
            zzlf.zzb();
            if (zzl2.zzs.zzc().zzn(null, zzdzVar)) {
            }
            zzc2 = zzl2.zzf.zzn().zzc(zzs.zzc(), zzt);
            if (zzs.zzaf()) {
                zzaj.zzL(zzhw.zzc((String) zzc2.first, Long.toString(zzasVar.zzd)));
                obj = zzc2.second;
                if (obj != null) {
                }
            }
            zzl2.zzs.zzz().zzv();
            zzaj.zzC(Build.MODEL);
            zzl2.zzs.zzz().zzv();
            zzaj.zzB(Build.VERSION.RELEASE);
            zzaj.zzE((int) zzl2.zzs.zzz().zzb());
            zzaj.zzD(zzl2.zzs.zzz().zzc());
        } else {
            zzl2.zzs.zzau().zzj().zzb("Log and bundle disabled. package_name", str2);
        }
        bArr = new byte[0];
        return bArr;
    }
}
