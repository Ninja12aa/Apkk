package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfu;
import com.google.android.gms.internal.measurement.zzfv;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzfz;
import com.google.android.gms.internal.measurement.zzga;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzoz;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class j5 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaw f8355b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8356e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ o5 f8357f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j5(o5 o5Var, zzaw zzawVar, String str) {
        this.f8357f = o5Var;
        this.f8355b = zzawVar;
        this.f8356e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0374 A[Catch: all -> 0x00a9, LOOP:2: B:99:0x036e->B:101:0x0374, LOOP_END, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0411 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0433 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04a1 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0509 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x051f A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x052a A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0548 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0585 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0456 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026e A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0293 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f7 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:14:0x0082, B:16:0x008e, B:19:0x00ac, B:21:0x00b2, B:24:0x00cd, B:26:0x00e4, B:27:0x00eb, B:29:0x00f5, B:30:0x0102, B:32:0x010c, B:33:0x0119, B:35:0x0124, B:36:0x012c, B:38:0x0148, B:39:0x0155, B:41:0x016a, B:43:0x017a, B:45:0x0182, B:47:0x0188, B:48:0x018b, B:50:0x019a, B:52:0x01a0, B:54:0x01b4, B:57:0x01be, B:58:0x01d1, B:60:0x01d5, B:61:0x0202, B:63:0x0239, B:65:0x0243, B:67:0x0249, B:69:0x0264, B:71:0x026e, B:72:0x027b, B:73:0x028d, B:75:0x0293, B:82:0x02ab, B:84:0x02d6, B:86:0x02f7, B:88:0x0305, B:90:0x0311, B:91:0x0324, B:93:0x032a, B:96:0x033a, B:97:0x033d, B:98:0x0368, B:99:0x036e, B:101:0x0374, B:103:0x03aa, B:105:0x0411, B:106:0x0425, B:108:0x0433, B:110:0x0465, B:111:0x049b, B:113:0x04a1, B:116:0x04b4, B:121:0x04c1, B:123:0x0509, B:124:0x0517, B:126:0x051f, B:127:0x0522, B:129:0x052a, B:130:0x0533, B:133:0x054a, B:134:0x054d, B:136:0x0585, B:137:0x058e, B:147:0x0530, B:148:0x0456, B:154:0x02af, B:158:0x05e7, B:164:0x01e0, B:167:0x014c, B:169:0x0152), top: B:13:0x0082, inners: #0, #3 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object call() {
        u9 u9Var;
        u9 u9Var2;
        h hVar;
        byte[] bArr;
        u9 u9Var3;
        List c02;
        Iterator it;
        z9 z9Var;
        x9 g02;
        zzfz zzfzVar;
        v5 v5Var;
        zzgb zzgbVar;
        boolean z6;
        r V;
        String str;
        v5 v5Var2;
        String str2;
        r c7;
        long j6;
        zzfr zze;
        s sVar;
        long X;
        long Z;
        String b7;
        u9Var = this.f8357f.f8510b;
        u9Var.e();
        u9Var2 = this.f8357f.f8510b;
        d7 d02 = u9Var2.d0();
        zzaw zzawVar = this.f8355b;
        String str3 = this.f8356e;
        d02.h();
        v4.t();
        t1.e.m(zzawVar);
        t1.e.g(str3);
        if (!d02.f8546a.z().B(str3, b3.U)) {
            d02.f8546a.b().q().b("Generating ScionPayload disabled. packageName", str3);
            return new byte[0];
        }
        if (!"_iap".equals(zzawVar.f8900b) && !"_iapx".equals(zzawVar.f8900b)) {
            d02.f8546a.b().q().c("Generating a payload for this event is not available. package_name, event_name", str3, zzawVar.f8900b);
            return null;
        }
        zzfz zza = zzga.zza();
        d02.f8317b.W().e0();
        try {
            v5 R = d02.f8317b.W().R(str3);
            if (R == null) {
                d02.f8546a.b().q().b("Log and bundle not available. package_name", str3);
                return new byte[0];
            }
            if (!R.J()) {
                d02.f8546a.b().q().b("Log and bundle disabled. package_name", str3);
                return new byte[0];
            }
            zzgb zzt = zzgc.zzt();
            zzt.zzad(1);
            zzt.zzZ("android");
            if (!TextUtils.isEmpty(R.d0())) {
                zzt.zzD(R.d0());
            }
            if (!TextUtils.isEmpty(R.f0())) {
                zzt.zzF((String) t1.e.m(R.f0()));
            }
            if (!TextUtils.isEmpty(R.g0())) {
                zzt.zzG((String) t1.e.m(R.g0()));
            }
            if (R.L() != -2147483648L) {
                zzt.zzH((int) R.L());
            }
            zzt.zzV(R.W());
            zzt.zzP(R.U());
            String i02 = R.i0();
            String b02 = R.b0();
            if (!TextUtils.isEmpty(i02)) {
                zzt.zzU(i02);
            } else if (!TextUtils.isEmpty(b02)) {
                zzt.zzC(b02);
            }
            h V2 = d02.f8317b.V(str3);
            zzt.zzM(R.T());
            if (d02.f8546a.o() && d02.f8546a.z().C(zzt.zzap()) && V2.i(g.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                zzt.zzO(null);
            }
            zzt.zzL(V2.h());
            try {
                try {
                    if (V2.i(g.AD_STORAGE) && R.I()) {
                        Pair n6 = d02.f8317b.e0().n(R.d0(), V2);
                        if (R.I() && !TextUtils.isEmpty((CharSequence) n6.first)) {
                            try {
                                hVar = V2;
                                zzt.zzae(d7.e((String) n6.first, Long.toString(zzawVar.f8903g)));
                                Object obj = n6.second;
                                if (obj != null) {
                                    zzt.zzX(((Boolean) obj).booleanValue());
                                }
                                d02.f8546a.A().k();
                                zzt.zzN(Build.MODEL);
                                d02.f8546a.A().k();
                                zzt.zzY(Build.VERSION.RELEASE);
                                zzt.zzaj((int) d02.f8546a.A().p());
                                zzt.zzan(d02.f8546a.A().q());
                                if (hVar.i(g.ANALYTICS_STORAGE) && R.e0() != null) {
                                    zzt.zzE(d7.e((String) t1.e.m(R.e0()), Long.toString(zzawVar.f8903g)));
                                }
                                if (!TextUtils.isEmpty(R.h0())) {
                                    zzt.zzT((String) t1.e.m(R.h0()));
                                }
                                String d03 = R.d0();
                                c02 = d02.f8317b.W().c0(d03);
                                it = c02.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z9Var = (z9) it.next();
                                        if ("_lte".equals(z9Var.f8885c)) {
                                            break;
                                        }
                                    } else {
                                        z9Var = null;
                                        break;
                                    }
                                }
                                if (z9Var != null || z9Var.f8887e == null) {
                                    z9 z9Var2 = new z9(d03, "auto", "_lte", d02.f8546a.c().a(), 0L);
                                    c02.add(z9Var2);
                                    d02.f8317b.W().x(z9Var2);
                                }
                                g02 = d02.f8317b.g0();
                                g02.f8546a.b().v().a("Checking account type status for ad personalization signals");
                                if (!g02.f8546a.A().s()) {
                                    String d04 = R.d0();
                                    t1.e.m(d04);
                                    if (R.I() && g02.f8317b.a0().B(d04)) {
                                        g02.f8546a.b().q().a("Turning off ad personalization due to account type");
                                        Iterator it2 = c02.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            if ("_npa".equals(((z9) it2.next()).f8885c)) {
                                                it2.remove();
                                                break;
                                            }
                                        }
                                        v5Var = R;
                                        long a7 = g02.f8546a.c().a();
                                        zzfzVar = zza;
                                        zzgbVar = zzt;
                                        z6 = true;
                                        c02.add(new z9(d04, "auto", "_npa", a7, 1L));
                                        zzgl[] zzglVarArr = new zzgl[c02.size()];
                                        for (int i6 = 0; i6 < c02.size(); i6++) {
                                            zzgk zzd = zzgl.zzd();
                                            zzd.zzf(((z9) c02.get(i6)).f8885c);
                                            zzd.zzg(((z9) c02.get(i6)).f8886d);
                                            d02.f8317b.g0().K(zzd, ((z9) c02.get(i6)).f8887e);
                                            zzglVarArr[i6] = (zzgl) zzd.zzaE();
                                        }
                                        zzgbVar.zzj(Arrays.asList(zzglVarArr));
                                        n3 b8 = n3.b(zzawVar);
                                        d02.f8546a.N().z(b8.f8459d, d02.f8317b.W().Q(str3));
                                        d02.f8546a.N().A(b8, d02.f8546a.z().n(str3));
                                        Bundle bundle = b8.f8459d;
                                        bundle.putLong("_c", 1L);
                                        d02.f8546a.b().q().a("Marking in-app purchase as real-time");
                                        bundle.putLong("_r", 1L);
                                        bundle.putString("_o", zzawVar.f8902f);
                                        if (d02.f8546a.N().T(zzgbVar.zzap())) {
                                            d02.f8546a.N().C(bundle, "_dbg", 1L);
                                            d02.f8546a.N().C(bundle, "_r", 1L);
                                        }
                                        V = d02.f8317b.W().V(str3, zzawVar.f8900b);
                                        if (V == null) {
                                            v5Var2 = v5Var;
                                            str2 = null;
                                            c7 = new r(str3, zzawVar.f8900b, 0L, 0L, 0L, zzawVar.f8903g, 0L, null, null, null, null);
                                            str = str3;
                                            j6 = 0;
                                        } else {
                                            str = str3;
                                            v5Var2 = v5Var;
                                            str2 = null;
                                            long j7 = V.f8592f;
                                            c7 = V.c(zzawVar.f8903g);
                                            j6 = j7;
                                        }
                                        r rVar = c7;
                                        d02.f8317b.W().q(rVar);
                                        q qVar = new q(d02.f8546a, zzawVar.f8902f, str, zzawVar.f8900b, zzawVar.f8903g, j6, bundle);
                                        zze = zzfs.zze();
                                        zze.zzm(qVar.f8563d);
                                        zze.zzi(qVar.f8561b);
                                        zze.zzl(qVar.f8564e);
                                        sVar = new s(qVar.f8565f);
                                        while (sVar.hasNext()) {
                                            String next = sVar.next();
                                            zzfv zze2 = zzfw.zze();
                                            zze2.zzj(next);
                                            Object y02 = qVar.f8565f.y0(next);
                                            if (y02 != null) {
                                                d02.f8317b.g0().J(zze2, y02);
                                                zze.zze(zze2);
                                            }
                                        }
                                        zzgbVar.zzk(zze);
                                        zzgd zza2 = zzgf.zza();
                                        zzft zza3 = zzfu.zza();
                                        zza3.zza(rVar.f8589c);
                                        zza3.zzb(zzawVar.f8900b);
                                        zza2.zza(zza3);
                                        zzgbVar.zzaa(zza2);
                                        zzgbVar.zzf(d02.f8317b.T().m(v5Var2.d0(), Collections.EMPTY_LIST, zzgbVar.zzat(), Long.valueOf(zze.zzc()), Long.valueOf(zze.zzc())));
                                        if (zze.zzq()) {
                                            zzgbVar.zzai(zze.zzc());
                                            zzgbVar.zzQ(zze.zzc());
                                        }
                                        X = v5Var2.X();
                                        if (X != 0) {
                                            zzgbVar.zzab(X);
                                        }
                                        Z = v5Var2.Z();
                                        if (Z != 0) {
                                            zzgbVar.zzac(Z);
                                        } else if (X != 0) {
                                            zzgbVar.zzac(X);
                                        }
                                        b7 = v5Var2.b();
                                        zzoz.zzc();
                                        if (d02.f8546a.z().B(str2, b3.f8101t0) && b7 != null) {
                                            zzgbVar.zzah(b7);
                                        }
                                        v5Var2.e();
                                        zzgbVar.zzI((int) v5Var2.Y());
                                        d02.f8546a.z().q();
                                        zzgbVar.zzal(73000L);
                                        zzgbVar.zzak(d02.f8546a.c().a());
                                        zzgbVar.zzag(z6);
                                        if (d02.f8546a.z().B(str2, b3.B0)) {
                                            d02.f8317b.h(zzgbVar.zzap(), zzgbVar);
                                        }
                                        zzfz zzfzVar2 = zzfzVar;
                                        zzfzVar2.zza(zzgbVar);
                                        v5Var2.C(zzgbVar.zzd());
                                        v5Var2.z(zzgbVar.zzc());
                                        d02.f8317b.W().p(v5Var2);
                                        d02.f8317b.W().o();
                                        return d02.f8317b.g0().O(((zzga) zzfzVar2.zzaE()).zzbv());
                                    }
                                    zzfzVar = zza;
                                    zzgbVar = zzt;
                                    v5Var = R;
                                } else {
                                    zzfzVar = zza;
                                    v5Var = R;
                                    zzgbVar = zzt;
                                }
                                z6 = true;
                                zzgl[] zzglVarArr2 = new zzgl[c02.size()];
                                while (i6 < c02.size()) {
                                }
                                zzgbVar.zzj(Arrays.asList(zzglVarArr2));
                                n3 b82 = n3.b(zzawVar);
                                d02.f8546a.N().z(b82.f8459d, d02.f8317b.W().Q(str3));
                                d02.f8546a.N().A(b82, d02.f8546a.z().n(str3));
                                Bundle bundle2 = b82.f8459d;
                                bundle2.putLong("_c", 1L);
                                d02.f8546a.b().q().a("Marking in-app purchase as real-time");
                                bundle2.putLong("_r", 1L);
                                bundle2.putString("_o", zzawVar.f8902f);
                                if (d02.f8546a.N().T(zzgbVar.zzap())) {
                                }
                                V = d02.f8317b.W().V(str3, zzawVar.f8900b);
                                if (V == null) {
                                }
                                r rVar2 = c7;
                                d02.f8317b.W().q(rVar2);
                                q qVar2 = new q(d02.f8546a, zzawVar.f8902f, str, zzawVar.f8900b, zzawVar.f8903g, j6, bundle2);
                                zze = zzfs.zze();
                                zze.zzm(qVar2.f8563d);
                                zze.zzi(qVar2.f8561b);
                                zze.zzl(qVar2.f8564e);
                                sVar = new s(qVar2.f8565f);
                                while (sVar.hasNext()) {
                                }
                                zzgbVar.zzk(zze);
                                zzgd zza22 = zzgf.zza();
                                zzft zza32 = zzfu.zza();
                                zza32.zza(rVar2.f8589c);
                                zza32.zzb(zzawVar.f8900b);
                                zza22.zza(zza32);
                                zzgbVar.zzaa(zza22);
                                zzgbVar.zzf(d02.f8317b.T().m(v5Var2.d0(), Collections.EMPTY_LIST, zzgbVar.zzat(), Long.valueOf(zze.zzc()), Long.valueOf(zze.zzc())));
                                if (zze.zzq()) {
                                }
                                X = v5Var2.X();
                                if (X != 0) {
                                }
                                Z = v5Var2.Z();
                                if (Z != 0) {
                                }
                                b7 = v5Var2.b();
                                zzoz.zzc();
                                if (d02.f8546a.z().B(str2, b3.f8101t0)) {
                                    zzgbVar.zzah(b7);
                                }
                                v5Var2.e();
                                zzgbVar.zzI((int) v5Var2.Y());
                                d02.f8546a.z().q();
                                zzgbVar.zzal(73000L);
                                zzgbVar.zzak(d02.f8546a.c().a());
                                zzgbVar.zzag(z6);
                                if (d02.f8546a.z().B(str2, b3.B0)) {
                                }
                                zzfz zzfzVar22 = zzfzVar;
                                zzfzVar22.zza(zzgbVar);
                                v5Var2.C(zzgbVar.zzd());
                                v5Var2.z(zzgbVar.zzc());
                                d02.f8317b.W().p(v5Var2);
                                d02.f8317b.W().o();
                                return d02.f8317b.g0().O(((zzga) zzfzVar22.zzaE()).zzbv());
                            } catch (SecurityException e6) {
                                d02.f8546a.b().q().b("Resettable device id encryption failed", e6.getMessage());
                                bArr = new byte[0];
                                u9Var3 = d02.f8317b;
                                u9Var3.W().f0();
                                return bArr;
                            }
                        }
                    }
                    return d02.f8317b.g0().O(((zzga) zzfzVar22.zzaE()).zzbv());
                } catch (IOException e7) {
                    d02.f8546a.b().r().c("Data loss. Failed to bundle and serialize. appId", m3.z(str), e7);
                    return str2;
                }
                if (hVar.i(g.ANALYTICS_STORAGE)) {
                    zzt.zzE(d7.e((String) t1.e.m(R.e0()), Long.toString(zzawVar.f8903g)));
                }
                if (!TextUtils.isEmpty(R.h0())) {
                }
                String d032 = R.d0();
                c02 = d02.f8317b.W().c0(d032);
                it = c02.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                if (z9Var != null) {
                }
                z9 z9Var22 = new z9(d032, "auto", "_lte", d02.f8546a.c().a(), 0L);
                c02.add(z9Var22);
                d02.f8317b.W().x(z9Var22);
                g02 = d02.f8317b.g0();
                g02.f8546a.b().v().a("Checking account type status for ad personalization signals");
                if (!g02.f8546a.A().s()) {
                }
                z6 = true;
                zzgl[] zzglVarArr22 = new zzgl[c02.size()];
                while (i6 < c02.size()) {
                }
                zzgbVar.zzj(Arrays.asList(zzglVarArr22));
                n3 b822 = n3.b(zzawVar);
                d02.f8546a.N().z(b822.f8459d, d02.f8317b.W().Q(str3));
                d02.f8546a.N().A(b822, d02.f8546a.z().n(str3));
                Bundle bundle22 = b822.f8459d;
                bundle22.putLong("_c", 1L);
                d02.f8546a.b().q().a("Marking in-app purchase as real-time");
                bundle22.putLong("_r", 1L);
                bundle22.putString("_o", zzawVar.f8902f);
                if (d02.f8546a.N().T(zzgbVar.zzap())) {
                }
                V = d02.f8317b.W().V(str3, zzawVar.f8900b);
                if (V == null) {
                }
                r rVar22 = c7;
                d02.f8317b.W().q(rVar22);
                q qVar22 = new q(d02.f8546a, zzawVar.f8902f, str, zzawVar.f8900b, zzawVar.f8903g, j6, bundle22);
                zze = zzfs.zze();
                zze.zzm(qVar22.f8563d);
                zze.zzi(qVar22.f8561b);
                zze.zzl(qVar22.f8564e);
                sVar = new s(qVar22.f8565f);
                while (sVar.hasNext()) {
                }
                zzgbVar.zzk(zze);
                zzgd zza222 = zzgf.zza();
                zzft zza322 = zzfu.zza();
                zza322.zza(rVar22.f8589c);
                zza322.zzb(zzawVar.f8900b);
                zza222.zza(zza322);
                zzgbVar.zzaa(zza222);
                zzgbVar.zzf(d02.f8317b.T().m(v5Var2.d0(), Collections.EMPTY_LIST, zzgbVar.zzat(), Long.valueOf(zze.zzc()), Long.valueOf(zze.zzc())));
                if (zze.zzq()) {
                }
                X = v5Var2.X();
                if (X != 0) {
                }
                Z = v5Var2.Z();
                if (Z != 0) {
                }
                b7 = v5Var2.b();
                zzoz.zzc();
                if (d02.f8546a.z().B(str2, b3.f8101t0)) {
                }
                v5Var2.e();
                zzgbVar.zzI((int) v5Var2.Y());
                d02.f8546a.z().q();
                zzgbVar.zzal(73000L);
                zzgbVar.zzak(d02.f8546a.c().a());
                zzgbVar.zzag(z6);
                if (d02.f8546a.z().B(str2, b3.B0)) {
                }
                zzfz zzfzVar222 = zzfzVar;
                zzfzVar222.zza(zzgbVar);
                v5Var2.C(zzgbVar.zzd());
                v5Var2.z(zzgbVar.zzc());
                d02.f8317b.W().p(v5Var2);
                d02.f8317b.W().o();
            } catch (SecurityException e8) {
                d02.f8546a.b().q().b("app instance id encryption failed", e8.getMessage());
                bArr = new byte[0];
                u9Var3 = d02.f8317b;
                u9Var3.W().f0();
                return bArr;
            }
            hVar = V2;
            d02.f8546a.A().k();
            zzt.zzN(Build.MODEL);
            d02.f8546a.A().k();
            zzt.zzY(Build.VERSION.RELEASE);
            zzt.zzaj((int) d02.f8546a.A().p());
            zzt.zzan(d02.f8546a.A().q());
        } finally {
            d02.f8317b.W().f0();
        }
    }
}
