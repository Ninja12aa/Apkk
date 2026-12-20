package com.google.android.gms.internal.places;

import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
final class zzdo {
    static String zzd(zzw zzwVar) {
        String str;
        zzdn zzdnVar = new zzdn(zzwVar);
        StringBuilder sb2 = new StringBuilder(zzdnVar.size());
        for (int i10 = 0; i10 < zzdnVar.size(); i10++) {
            int zzi = zzdnVar.zzi(i10);
            if (zzi == 34) {
                str = "\\\"";
            } else if (zzi == 39) {
                str = "\\'";
            } else if (zzi != 92) {
                switch (zzi) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (zzi < 32 || zzi > 126) {
                            sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb2.append((char) (((zzi >>> 6) & 3) + 48));
                            sb2.append((char) (((zzi >>> 3) & 7) + 48));
                            zzi = (zzi & 7) + 48;
                        }
                        sb2.append((char) zzi);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }
}
