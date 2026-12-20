package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15359d;

    public AudioAttributesImplBase() {
        this.f15356a = 0;
        this.f15357b = 0;
        this.f15358c = 0;
        this.f15359d = -1;
    }

    public AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f15357b = i10;
        this.f15358c = i11;
        this.f15356a = i12;
        this.f15359d = i13;
    }

    @Override // androidx.media.AudioAttributesImpl
    public final Object a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f15357b == audioAttributesImplBase.f15357b) {
            int i10 = this.f15358c;
            int i11 = audioAttributesImplBase.f15358c;
            int i12 = audioAttributesImplBase.f15359d;
            if (i12 == -1) {
                int i13 = audioAttributesImplBase.f15356a;
                int i14 = AudioAttributesCompat.f15350b;
                if ((i11 & 1) != 1) {
                    if ((i11 & 4) != 4) {
                        switch (i13) {
                            case 2:
                                i12 = 0;
                                break;
                            case 3:
                                i12 = 8;
                                break;
                            case 4:
                                i12 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i12 = 5;
                                break;
                            case 6:
                                i12 = 2;
                                break;
                            case 11:
                                i12 = 10;
                                break;
                            case 12:
                            default:
                                i12 = 3;
                                break;
                            case 13:
                                i12 = 1;
                                break;
                        }
                    } else {
                        i12 = 6;
                    }
                } else {
                    i12 = 7;
                }
            }
            if (i12 == 6) {
                i11 |= 4;
            } else if (i12 == 7) {
                i11 |= 1;
            }
            if (i10 == (i11 & 273) && this.f15356a == audioAttributesImplBase.f15356a && this.f15359d == audioAttributesImplBase.f15359d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15357b), Integer.valueOf(this.f15358c), Integer.valueOf(this.f15356a), Integer.valueOf(this.f15359d)});
    }

    public final String toString() {
        String strK;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f15359d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f15359d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i10 = this.f15356a;
        int i11 = AudioAttributesCompat.f15350b;
        switch (i10) {
            case 0:
                strK = "USAGE_UNKNOWN";
                break;
            case 1:
                strK = "USAGE_MEDIA";
                break;
            case 2:
                strK = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strK = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strK = "USAGE_ALARM";
                break;
            case 5:
                strK = "USAGE_NOTIFICATION";
                break;
            case 6:
                strK = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strK = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strK = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strK = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strK = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strK = "USAGE_GAME";
                break;
            case 15:
            default:
                strK = Dc.a.k(i10, "unknown usage ");
                break;
            case 16:
                strK = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strK);
        sb2.append(" content=");
        sb2.append(this.f15357b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f15358c).toUpperCase());
        return sb2.toString();
    }
}
