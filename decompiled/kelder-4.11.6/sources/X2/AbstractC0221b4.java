package X2;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5;

/* renamed from: X2.b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0221b4 {
    public static String a(AbstractC1096j5 abstractC1096j5) {
        StringBuilder sb = new StringBuilder(abstractC1096j5.c());
        for (int i5 = 0; i5 < abstractC1096j5.c(); i5++) {
            byte a3 = abstractC1096j5.a(i5);
            if (a3 == 34) {
                sb.append("\\\"");
            } else if (a3 == 39) {
                sb.append("\\'");
            } else if (a3 != 92) {
                switch (a3) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (a3 < 32 || a3 > 126) {
                            sb.append('\\');
                            sb.append((char) (((a3 >>> 6) & 3) + 48));
                            sb.append((char) (((a3 >>> 3) & 7) + 48));
                            sb.append((char) ((a3 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) a3);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
