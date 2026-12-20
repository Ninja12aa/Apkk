package com.google.android.gms.internal.measurement;

import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends M0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f17262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StringBuilder f17263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17264f;

    public A(C1652g0 c1652g0, Object[] objArr, StringBuilder sb2) {
        super(c1652g0);
        this.f17264f = 0;
        this.f17262d = objArr;
        this.f17263e = sb2;
    }

    public static void b(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(G.a(obj));
        sb2.append(']');
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    public final void a(Object obj, zzaba zzabaVar, C c10) {
        String simpleName;
        boolean zIsValidCodePoint;
        int iOrdinal = zzabaVar.zzc().ordinal();
        StringBuilder sb2 = this.f17263e;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                b(sb2, obj, zzabaVar.zze());
                return;
            }
        }
        int iOrdinal2 = zzabaVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (c10.c()) {
                    sb2.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && c10.b().equals(c10)) {
                        Number number = (Number) obj;
                        Locale locale = G.f17415a;
                        boolean zE = c10.e();
                        long jLongValue = number.longValue();
                        if (number instanceof Long) {
                            G.b(sb2, jLongValue, zE);
                            return;
                        }
                        if (number instanceof Integer) {
                            G.b(sb2, KeyboardMap.kValueMask & jLongValue, zE);
                            return;
                        }
                        if (number instanceof Byte) {
                            G.b(sb2, 255 & jLongValue, zE);
                            return;
                        }
                        if (number instanceof Short) {
                            G.b(sb2, WebSocketProtocol.PAYLOAD_SHORT_MAX & jLongValue, zE);
                            return;
                        } else {
                            if (!(number instanceof BigInteger)) {
                                throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
                            }
                            String string = ((BigInteger) number).toString(16);
                            if (zE) {
                                string = string.toUpperCase(G.f17415a);
                            }
                            sb2.append(string);
                            return;
                        }
                    }
                } else if (c10.c()) {
                    sb2.append(obj);
                    return;
                }
            } else if (c10.c()) {
                if (obj instanceof Character) {
                    sb2.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb2.append((char) iIntValue);
                    return;
                } else {
                    sb2.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else {
            if (obj instanceof Formattable) {
                Formattable formattable = (Formattable) obj;
                Locale locale2 = G.f17415a;
                int i10 = c10.f17317a;
                int i11 = i10 & 162;
                if (i11 != 0) {
                    i11 = ((i10 & 32) == 0 ? 0 : 1) | ((i10 & 128) != 0 ? 2 : 0) | ((i10 & 2) == 0 ? 0 : 4);
                }
                int length = sb2.length();
                Formatter formatter = new Formatter(sb2, G.f17415a);
                try {
                    formattable.formatTo(formatter, i11, c10.f17318b, c10.f17319c);
                    return;
                } catch (RuntimeException e10) {
                    sb2.setLength(length);
                    try {
                        Appendable appendableOut = formatter.out();
                        try {
                            simpleName = e10.toString();
                        } catch (RuntimeException e11) {
                            simpleName = e11.getClass().getSimpleName();
                        }
                        appendableOut.append(G.c(formattable, simpleName));
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
            if (c10.c()) {
                sb2.append(G.a(obj));
                return;
            }
        }
        String strZze = zzabaVar.zze();
        if (!c10.c()) {
            int iZzb = zzabaVar.zzb();
            if (c10.e()) {
                iZzb &= 65503;
            }
            StringBuilder sb3 = new StringBuilder("%");
            c10.f(sb3);
            sb3.append((char) iZzb);
            strZze = sb3.toString();
        }
        sb2.append(String.format(G.f17415a, strZze, obj));
    }
}
