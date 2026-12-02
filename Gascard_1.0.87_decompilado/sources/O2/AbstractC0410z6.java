package O2;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.z6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0410z6 {
    public static String a(AbstractC0880h abstractC0880h) {
        StringBuilder sb = new StringBuilder(abstractC0880h.size());
        for (int i6 = 0; i6 < abstractC0880h.size(); i6++) {
            byte d6 = abstractC0880h.d(i6);
            if (d6 != 34) {
                if (d6 != 39) {
                    if (d6 != 92) {
                        switch (d6) {
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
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
                                if (d6 >= 32 && d6 <= 126) {
                                    sb.append((char) d6);
                                    break;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((d6 >>> 6) & 3) + 48));
                                    sb.append((char) (((d6 >>> 3) & 7) + 48));
                                    sb.append((char) ((d6 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }
}
