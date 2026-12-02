package androidx.media;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Arrays;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f6071a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f6072b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f6073c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f6074d = -1;

    public final boolean equals(Object obj) {
        int i6;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f6072b == audioAttributesImplBase.f6072b) {
            int i7 = this.f6073c;
            int i8 = audioAttributesImplBase.f6073c;
            int i9 = audioAttributesImplBase.f6074d;
            if (i9 != -1) {
                i6 = i9;
            } else {
                int i10 = audioAttributesImplBase.f6071a;
                int i11 = AudioAttributesCompat.f6067b;
                if ((i8 & 1) == 1) {
                    i6 = 7;
                } else {
                    i6 = 4;
                    if ((i8 & 4) == 4) {
                        i6 = 6;
                    } else {
                        switch (i10) {
                            case 2:
                                i6 = 0;
                                break;
                            case 3:
                                i6 = 8;
                                break;
                            case 4:
                                break;
                            case 5:
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                            case 9:
                            case 10:
                                i6 = 5;
                                break;
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                i6 = 2;
                                break;
                            case 11:
                                i6 = 10;
                                break;
                            case 12:
                            default:
                                i6 = 3;
                                break;
                            case 13:
                                i6 = 1;
                                break;
                        }
                    }
                }
            }
            if (i6 == 6) {
                i8 |= 4;
            } else if (i6 == 7) {
                i8 |= 1;
            }
            if (i7 == (i8 & 273) && this.f6071a == audioAttributesImplBase.f6071a && this.f6074d == i9) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6072b), Integer.valueOf(this.f6073c), Integer.valueOf(this.f6071a), Integer.valueOf(this.f6074d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f6074d != -1) {
            sb.append(" stream=");
            sb.append(this.f6074d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i6 = this.f6071a;
        int i7 = AudioAttributesCompat.f6067b;
        switch (i6) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 15:
            default:
                str = AbstractC0025m0.i(i6, "unknown usage ");
                break;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f6072b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f6073c).toUpperCase());
        return sb.toString();
    }
}
