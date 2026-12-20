package p364x;

import O.C0955f;
import O.C0956g;
import O.C0957h;
import O.M;
import O.N;
import O.i0;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.core.h0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p396z.c;

/* JADX INFO: compiled from: EncoderProfilesProviderAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\b\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lx/u;", "LO/M;", "", "cameraIdString", "LO/i0;", "cameraQuirks", "<init>", "(Ljava/lang/String;LO/i0;)V", "a", "b", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u implements M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f37279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i0 f37280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f37283f;

    /* JADX INFO: compiled from: EncoderProfilesProviderAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/u$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f37284a = new a();

        private a() {
        }

        @Nullable
        public static EncoderProfiles a(int i10, @NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            return CamcorderProfile.getAll(cameraId, i10);
        }
    }

    /* JADX INFO: compiled from: EncoderProfilesProviderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx/u$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public u(@NotNull String cameraIdString, @NotNull i0 cameraQuirks) {
        boolean z10;
        int i10;
        Intrinsics.checkNotNullParameter(cameraIdString, "cameraIdString");
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        this.f37279b = cameraIdString;
        this.f37280c = cameraQuirks;
        this.f37283f = new LinkedHashMap();
        try {
            i10 = Integer.parseInt(cameraIdString);
            z10 = true;
        } catch (NumberFormatException unused) {
            h0.f("EncoderProfilesProviderAdapter", "Camera id is not an integer:  " + this.f37279b + ", unable to create EncoderProfilesProviderAdapter.");
            z10 = false;
            i10 = -1;
        }
        this.f37281d = z10;
        this.f37282e = i10;
    }

    @Override // O.M
    public final boolean a(int i10) {
        return this.f37281d && b(i10) != null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00a8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.M
    @Nullable
    public final N b(int i10) {
        CamcorderProfile camcorderProfile;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        String str2;
        C0956g c0956gB;
        boolean zContains;
        C0956g c0956gA;
        C0956g c0956gA2;
        N n10 = null;
        if (!this.f37281d) {
            return null;
        }
        int i16 = this.f37282e;
        if (!CamcorderProfile.hasProfile(i16, i10)) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.f37283f;
        if (linkedHashMap.containsKey(Integer.valueOf(i10))) {
            return (N) linkedHashMap.get(Integer.valueOf(i10));
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 31) {
            a.f37284a.getClass();
            EncoderProfiles encoderProfilesA = a.a(i10, this.f37279b);
            if (encoderProfilesA == null) {
                c0956gB = 0;
            } else {
                c.f38130a.getClass();
                if (c.a(InvalidVideoProfilesQuirk.class) != null) {
                    h0.a("EncoderProfilesProviderAdapter", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
                } else {
                    try {
                        if (i17 >= 33) {
                            c0956gA2 = P.b.a(encoderProfilesA);
                        } else {
                            if (i17 < 31) {
                                throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i17 + ". Version 31 or higher required.");
                            }
                            c0956gA = P.a.a(encoderProfilesA);
                        }
                    } catch (NullPointerException e10) {
                        h0.g("EncoderProfilesProviderAdapter", "Failed to create EncoderProfilesProxy, EncoderProfiles might contain invalid video profiles. Use CamcorderProfile instead.", e10);
                        camcorderProfile = CamcorderProfile.get(i16, i10);
                        if (camcorderProfile != null) {
                            i11 = Build.VERSION.SDK_INT;
                            if (i11 >= 31) {
                                h0.f("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i11 + "instead. CamcorderProfile is deprecated on API 31.");
                            }
                            int i18 = camcorderProfile.duration;
                            int i19 = camcorderProfile.fileFormat;
                            ArrayList arrayList = new ArrayList();
                            i12 = camcorderProfile.audioCodec;
                            switch (i12) {
                                case 1:
                                    str = "audio/3gpp";
                                    break;
                                case 2:
                                    str = "audio/amr-wb";
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    str = "audio/mp4a-latm";
                                    break;
                                case 6:
                                    str = "audio/vorbis";
                                    break;
                                case 7:
                                    str = "audio/opus";
                                    break;
                                default:
                                    str = "audio/none";
                                    break;
                            }
                            String str3 = str;
                            int i20 = camcorderProfile.audioBitRate;
                            int i21 = camcorderProfile.audioSampleRate;
                            int i22 = camcorderProfile.audioChannels;
                            if (i12 != 3) {
                                i14 = 5;
                                if (i12 != 4) {
                                    if (i12 != 5) {
                                        i14 = -1;
                                    } else {
                                        i13 = 39;
                                    }
                                }
                                arrayList.add(new C0955f(i12, str3, i20, i21, i22, i14));
                                ArrayList arrayList2 = new ArrayList();
                                i15 = camcorderProfile.videoCodec;
                                switch (i15) {
                                    case 1:
                                        str2 = "video/3gpp";
                                        break;
                                    case 2:
                                        str2 = "video/avc";
                                        break;
                                    case 3:
                                        str2 = "video/mp4v-es";
                                        break;
                                    case 4:
                                        str2 = "video/x-vnd.on2.vp8";
                                        break;
                                    case 5:
                                        str2 = "video/hevc";
                                        break;
                                    case 6:
                                        str2 = "video/x-vnd.on2.vp9";
                                        break;
                                    case 7:
                                        str2 = "video/dolby-vision";
                                        break;
                                    case 8:
                                        str2 = "video/av01";
                                        break;
                                    default:
                                        str2 = "video/none";
                                        break;
                                }
                                arrayList2.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                                c0956gB = N.b.b(i18, i19, arrayList, arrayList2);
                            } else {
                                i13 = 2;
                            }
                            i14 = i13;
                            arrayList.add(new C0955f(i12, str3, i20, i21, i22, i14));
                            ArrayList arrayList3 = new ArrayList();
                            i15 = camcorderProfile.videoCodec;
                            switch (i15) {
                                case 1:
                                    str2 = "video/3gpp";
                                    break;
                                case 2:
                                    str2 = "video/avc";
                                    break;
                                case 3:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 4:
                                    str2 = "video/x-vnd.on2.vp8";
                                    break;
                                case 5:
                                    str2 = "video/hevc";
                                    break;
                                case 6:
                                    str2 = "video/x-vnd.on2.vp9";
                                    break;
                                case 7:
                                    str2 = "video/dolby-vision";
                                    break;
                                case 8:
                                    str2 = "video/av01";
                                    break;
                                default:
                                    str2 = "video/none";
                                    break;
                            }
                            arrayList3.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                            c0956gB = N.b.b(i18, i19, arrayList, arrayList3);
                        } else {
                            c0956gB = 0;
                        }
                    }
                }
                try {
                    camcorderProfile = CamcorderProfile.get(i16, i10);
                } catch (RuntimeException e11) {
                    h0.g("EncoderProfilesProviderAdapter", "Unable to get CamcorderProfile by quality: " + i10, e11);
                    camcorderProfile = null;
                }
                if (camcorderProfile != null) {
                    i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 31) {
                        h0.f("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i11 + "instead. CamcorderProfile is deprecated on API 31.");
                    }
                    int i110 = camcorderProfile.duration;
                    int i111 = camcorderProfile.fileFormat;
                    ArrayList arrayList4 = new ArrayList();
                    i12 = camcorderProfile.audioCodec;
                    switch (i12) {
                        case 1:
                            str = "audio/3gpp";
                            break;
                        case 2:
                            str = "audio/amr-wb";
                            break;
                        case 3:
                        case 4:
                        case 5:
                            str = "audio/mp4a-latm";
                            break;
                        case 6:
                            str = "audio/vorbis";
                            break;
                        case 7:
                            str = "audio/opus";
                            break;
                        default:
                            str = "audio/none";
                            break;
                    }
                    String str4 = str;
                    int i23 = camcorderProfile.audioBitRate;
                    int i24 = camcorderProfile.audioSampleRate;
                    int i25 = camcorderProfile.audioChannels;
                    if (i12 != 3) {
                        i14 = 5;
                        if (i12 != 4) {
                            if (i12 != 5) {
                                i14 = -1;
                            } else {
                                i13 = 39;
                            }
                        }
                        arrayList4.add(new C0955f(i12, str4, i23, i24, i25, i14));
                        ArrayList arrayList5 = new ArrayList();
                        i15 = camcorderProfile.videoCodec;
                        switch (i15) {
                            case 1:
                                str2 = "video/3gpp";
                                break;
                            case 2:
                                str2 = "video/avc";
                                break;
                            case 3:
                                str2 = "video/mp4v-es";
                                break;
                            case 4:
                                str2 = "video/x-vnd.on2.vp8";
                                break;
                            case 5:
                                str2 = "video/hevc";
                                break;
                            case 6:
                                str2 = "video/x-vnd.on2.vp9";
                                break;
                            case 7:
                                str2 = "video/dolby-vision";
                                break;
                            case 8:
                                str2 = "video/av01";
                                break;
                            default:
                                str2 = "video/none";
                                break;
                        }
                        arrayList5.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                        c0956gB = N.b.b(i110, i111, arrayList4, arrayList5);
                    } else {
                        i13 = 2;
                    }
                    i14 = i13;
                    arrayList4.add(new C0955f(i12, str4, i23, i24, i25, i14));
                    ArrayList arrayList6 = new ArrayList();
                    i15 = camcorderProfile.videoCodec;
                    switch (i15) {
                        case 1:
                            str2 = "video/3gpp";
                            break;
                        case 2:
                            str2 = "video/avc";
                            break;
                        case 3:
                            str2 = "video/mp4v-es";
                            break;
                        case 4:
                            str2 = "video/x-vnd.on2.vp8";
                            break;
                        case 5:
                            str2 = "video/hevc";
                            break;
                        case 6:
                            str2 = "video/x-vnd.on2.vp9";
                            break;
                        case 7:
                            str2 = "video/dolby-vision";
                            break;
                        case 8:
                            str2 = "video/av01";
                            break;
                        default:
                            str2 = "video/none";
                            break;
                    }
                    arrayList6.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                    c0956gB = N.b.b(i110, i111, arrayList4, arrayList6);
                } else {
                    c0956gB = 0;
                }
            }
        } else {
            camcorderProfile = CamcorderProfile.get(i16, i10);
            if (camcorderProfile != null) {
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 31) {
                    h0.f("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i11 + "instead. CamcorderProfile is deprecated on API 31.");
                }
                int i112 = camcorderProfile.duration;
                int i113 = camcorderProfile.fileFormat;
                ArrayList arrayList7 = new ArrayList();
                i12 = camcorderProfile.audioCodec;
                switch (i12) {
                    case 1:
                        str = "audio/3gpp";
                        break;
                    case 2:
                        str = "audio/amr-wb";
                        break;
                    case 3:
                    case 4:
                    case 5:
                        str = "audio/mp4a-latm";
                        break;
                    case 6:
                        str = "audio/vorbis";
                        break;
                    case 7:
                        str = "audio/opus";
                        break;
                    default:
                        str = "audio/none";
                        break;
                }
                String str5 = str;
                int i26 = camcorderProfile.audioBitRate;
                int i27 = camcorderProfile.audioSampleRate;
                int i28 = camcorderProfile.audioChannels;
                if (i12 != 3) {
                    i14 = 5;
                    if (i12 != 4) {
                        if (i12 != 5) {
                            i14 = -1;
                        } else {
                            i13 = 39;
                        }
                    }
                    arrayList7.add(new C0955f(i12, str5, i26, i27, i28, i14));
                    ArrayList arrayList8 = new ArrayList();
                    i15 = camcorderProfile.videoCodec;
                    switch (i15) {
                        case 1:
                            str2 = "video/3gpp";
                            break;
                        case 2:
                            str2 = "video/avc";
                            break;
                        case 3:
                            str2 = "video/mp4v-es";
                            break;
                        case 4:
                            str2 = "video/x-vnd.on2.vp8";
                            break;
                        case 5:
                            str2 = "video/hevc";
                            break;
                        case 6:
                            str2 = "video/x-vnd.on2.vp9";
                            break;
                        case 7:
                            str2 = "video/dolby-vision";
                            break;
                        case 8:
                            str2 = "video/av01";
                            break;
                        default:
                            str2 = "video/none";
                            break;
                    }
                    arrayList8.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                    c0956gB = N.b.b(i112, i113, arrayList7, arrayList8);
                } else {
                    i13 = 2;
                }
                i14 = i13;
                arrayList7.add(new C0955f(i12, str5, i26, i27, i28, i14));
                ArrayList arrayList9 = new ArrayList();
                i15 = camcorderProfile.videoCodec;
                switch (i15) {
                    case 1:
                        str2 = "video/3gpp";
                        break;
                    case 2:
                        str2 = "video/avc";
                        break;
                    case 3:
                        str2 = "video/mp4v-es";
                        break;
                    case 4:
                        str2 = "video/x-vnd.on2.vp8";
                        break;
                    case 5:
                        str2 = "video/hevc";
                        break;
                    case 6:
                        str2 = "video/x-vnd.on2.vp9";
                        break;
                    case 7:
                        str2 = "video/dolby-vision";
                        break;
                    case 8:
                        str2 = "video/av01";
                        break;
                    default:
                        str2 = "video/none";
                        break;
                }
                arrayList9.add(new C0957h(i15, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                c0956gB = N.b.b(i112, i113, arrayList7, arrayList9);
            } else {
                c0956gB = 0;
            }
        }
        if (c0956gB != 0) {
            c0956gB = c0956gA;
            c0956gB = c0956gA2;
            CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f37280c.b(CamcorderProfileResolutionQuirk.class);
            if (camcorderProfileResolutionQuirk == null) {
                zContains = true;
            } else {
                List<N.c> list = c0956gB.f5355d;
                Intrinsics.checkNotNullExpressionValue(list, "getVideoProfiles(...)");
                if (list.isEmpty()) {
                    zContains = true;
                } else {
                    N.c cVar = list.get(0);
                    List listI0 = CollectionsKt.i0((List) camcorderProfileResolutionQuirk.f11595c.getValue());
                    cVar.getClass();
                    zContains = listI0.contains(new Size(cVar.j(), cVar.g()));
                }
            }
            if (!zContains) {
                List<Integer> QUALITY_HIGH_TO_LOW = M.f5305a;
                if (i10 == 0) {
                    Intrinsics.checkNotNullExpressionValue(QUALITY_HIGH_TO_LOW, "QUALITY_HIGH_TO_LOW");
                    for (int iF = p.f(QUALITY_HIGH_TO_LOW); -1 < iF; iF--) {
                        Integer num = QUALITY_HIGH_TO_LOW.get(iF);
                        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                        N nB = b(num.intValue());
                        if (nB != null) {
                            n10 = nB;
                        }
                    }
                } else if (i10 == 1) {
                    for (Integer num2 : QUALITY_HIGH_TO_LOW) {
                        Intrinsics.c(num2);
                        N nB2 = b(num2.intValue());
                        if (nB2 != null) {
                            n10 = nB2;
                        }
                    }
                }
                c0956gB = n10;
            }
        }
        c0956gB = c0956gA;
        c0956gB = c0956gA2;
        linkedHashMap.put(Integer.valueOf(i10), c0956gB);
        return c0956gB;
    }
}
