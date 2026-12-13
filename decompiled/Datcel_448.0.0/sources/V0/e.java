package V0;

import C0.C0010c;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;
import v0.C1361d;
import v0.C1372o;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements w4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f6929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f6930b;

    public /* synthetic */ e(p pVar, j jVar) {
        this.f6929a = pVar;
        this.f6930b = jVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r9.f818a != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    @Override // w4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        int i9;
        C0010c c0010c;
        boolean isAvailable;
        boolean isEnabled;
        boolean canBeSpatialized;
        char c3;
        C1372o c1372o = (C1372o) obj;
        p pVar = this.f6929a;
        pVar.getClass();
        if (this.f6930b.f6971x && (((bool = pVar.f7014j) == null || !bool.booleanValue()) && (i9 = c1372o.f16949F) != -1 && i9 > 2)) {
            String str = c1372o.f16970n;
            if (str != null) {
                switch (str.hashCode()) {
                    case -2123537834:
                        if (str.equals("audio/eac3-joc")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 187078296:
                        if (str.equals("audio/ac3")) {
                            c3 = 1;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 187078297:
                        if (str.equals("audio/ac4")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1504578661:
                        if (str.equals("audio/eac3")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                switch (c3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        if (Build.VERSION.SDK_INT >= 32) {
                            C0010c c0010c2 = pVar.f7012h;
                            if (c0010c2 != null) {
                                break;
                            }
                        }
                        break;
                    default:
                        if (Build.VERSION.SDK_INT >= 32 && (c0010c = pVar.f7012h) != null && c0010c.f818a) {
                            Spatializer spatializer = (Spatializer) c0010c.f819b;
                            spatializer.getClass();
                            isAvailable = V.c.c(spatializer).isAvailable();
                            if (isAvailable) {
                                Spatializer spatializer2 = (Spatializer) pVar.f7012h.f819b;
                                spatializer2.getClass();
                                isEnabled = V.c.c(spatializer2).isEnabled();
                                if (isEnabled) {
                                    C0010c c0010c3 = pVar.f7012h;
                                    C1361d c1361d = pVar.f7013i;
                                    c0010c3.getClass();
                                    boolean equals = Objects.equals(str, "audio/eac3-joc");
                                    int i10 = c1372o.f16949F;
                                    if (equals) {
                                        if (i10 == 16) {
                                            i10 = 12;
                                        }
                                    } else if (Objects.equals(str, "audio/iamf")) {
                                        if (i10 == -1) {
                                            i10 = 6;
                                        }
                                    } else if (Objects.equals(str, "audio/ac4") && (i10 == 18 || i10 == 21)) {
                                        i10 = 24;
                                    }
                                    int q4 = AbstractC1527v.q(i10);
                                    if (q4 == 0) {
                                        canBeSpatialized = false;
                                    } else {
                                        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(q4);
                                        int i11 = c1372o.f16950G;
                                        if (i11 != -1) {
                                            channelMask.setSampleRate(i11);
                                        }
                                        Spatializer spatializer3 = (Spatializer) c0010c3.f819b;
                                        spatializer3.getClass();
                                        canBeSpatialized = V.c.c(spatializer3).canBeSpatialized((AudioAttributes) c1361d.a().f16873a, channelMask.build());
                                    }
                                    if (canBeSpatialized) {
                                    }
                                }
                            }
                        }
                        return false;
                }
            }
            if (Build.VERSION.SDK_INT >= 32) {
                Spatializer spatializer4 = (Spatializer) c0010c.f819b;
                spatializer4.getClass();
                isAvailable = V.c.c(spatializer4).isAvailable();
                if (isAvailable) {
                }
            }
            return false;
        }
        return true;
    }
}
