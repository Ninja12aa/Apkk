package androidx.media;

import android.support.v4.media.session.a;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f6209a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f6210b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f6211c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f6212d = -1;

    public final boolean equals(Object obj) {
        int i5;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f6210b == audioAttributesImplBase.f6210b) {
            int i6 = this.f6211c;
            int i7 = audioAttributesImplBase.f6211c;
            int i8 = audioAttributesImplBase.f6212d;
            if (i8 == -1) {
                int i9 = audioAttributesImplBase.f6209a;
                int i10 = AudioAttributesCompat.f6205b;
                if ((i7 & 1) != 1) {
                    if ((i7 & 4) != 4) {
                        switch (i9) {
                            case 2:
                                i5 = 0;
                                break;
                            case 3:
                                i5 = 8;
                                break;
                            case 4:
                                i5 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i5 = 5;
                                break;
                            case 6:
                                i5 = 2;
                                break;
                            case 11:
                                i5 = 10;
                                break;
                            case 12:
                            default:
                                i5 = 3;
                                break;
                            case 13:
                                i5 = 1;
                                break;
                        }
                    } else {
                        i5 = 6;
                    }
                } else {
                    i5 = 7;
                }
            } else {
                i5 = i8;
            }
            if (i5 == 6) {
                i7 |= 4;
            } else if (i5 == 7) {
                i7 |= 1;
            }
            if (i6 == (i7 & 273) && this.f6209a == audioAttributesImplBase.f6209a && this.f6212d == i8) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6210b), Integer.valueOf(this.f6211c), Integer.valueOf(this.f6209a), Integer.valueOf(this.f6212d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f6212d != -1) {
            sb.append(" stream=");
            sb.append(this.f6212d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i5 = this.f6209a;
        int i6 = AudioAttributesCompat.f6205b;
        switch (i5) {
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
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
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
                str = a.l(i5, "unknown usage ");
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f6210b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f6211c).toUpperCase());
        return sb.toString();
    }
}
