package androidx.media;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import h.e;
import java.util.Arrays;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f9134a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f9135b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f9136c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f9137d = -1;

    @Override // androidx.media.AudioAttributesImpl
    public final int a() {
        int i9 = this.f9137d;
        return i9 != -1 ? i9 : AudioAttributesCompat.c(this.f9136c, this.f9134a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public final Object b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f9135b == audioAttributesImplBase.f9135b) {
            int i9 = this.f9136c;
            int i10 = audioAttributesImplBase.f9136c;
            int a2 = audioAttributesImplBase.a();
            if (a2 == 6) {
                i10 |= 4;
            } else if (a2 == 7) {
                i10 |= 1;
            }
            if (i9 == (i10 & 273) && this.f9134a == audioAttributesImplBase.f9134a && this.f9137d == audioAttributesImplBase.f9137d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9135b), Integer.valueOf(this.f9136c), Integer.valueOf(this.f9134a), Integer.valueOf(this.f9137d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f9137d != -1) {
            sb.append(" stream=");
            sb.append(this.f9137d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i9 = this.f9134a;
        int i10 = AudioAttributesCompat.f9130b;
        switch (i9) {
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
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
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
                str = e.i(i9, "unknown usage ");
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f9135b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f9136c).toUpperCase());
        return sb.toString();
    }
}
