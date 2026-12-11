package e0;

import a0.AbstractC0599a;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import c0.InterfaceC0710C;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import v0.e;

/* renamed from: e0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279b implements InterfaceC0710C {

    /* renamed from: S, reason: collision with root package name */
    public final InterfaceC0710C f8514S;

    /* renamed from: T, reason: collision with root package name */
    public final Range f8515T;

    /* renamed from: U, reason: collision with root package name */
    public final Range f8516U;

    /* renamed from: V, reason: collision with root package name */
    public final HashSet f8517V;

    public C1279b(InterfaceC0710C interfaceC0710C) {
        HashSet hashSet = new HashSet();
        this.f8517V = hashSet;
        this.f8514S = interfaceC0710C;
        int c6 = interfaceC0710C.c();
        this.f8515T = Range.create(Integer.valueOf(c6), Integer.valueOf(((int) Math.ceil(4096.0d / c6)) * c6));
        int i5 = interfaceC0710C.i();
        this.f8516U = Range.create(Integer.valueOf(i5), Integer.valueOf(((int) Math.ceil(2160.0d / i5)) * i5));
        List list = MediaCodecInfoReportIncorrectInfoQuirk.f5562a;
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.f5562a.contains(Build.MODEL.toLowerCase(Locale.US)) ? Collections.singleton(new Size(1920, 1080)) : Collections.EMPTY_SET);
    }

    public static InterfaceC0710C b(InterfaceC0710C interfaceC0710C, Size size) {
        if (!(interfaceC0710C instanceof C1279b)) {
            if (AbstractC0599a.f5117a.c(MediaCodecInfoReportIncorrectInfoQuirk.class) == null) {
                if (size != null && !interfaceC0710C.a(size.getWidth(), size.getHeight())) {
                    B5.a.h("VideoEncoderInfoWrapper", "Detected that the device does not support a size " + size + " that should be valid in widths/heights = " + interfaceC0710C.j() + "/" + interfaceC0710C.p());
                }
            }
            interfaceC0710C = new C1279b(interfaceC0710C);
        }
        if (size != null && (interfaceC0710C instanceof C1279b)) {
            ((C1279b) interfaceC0710C).f8517V.add(size);
        }
        return interfaceC0710C;
    }

    @Override // c0.InterfaceC0710C
    public final int c() {
        return this.f8514S.c();
    }

    @Override // c0.InterfaceC0710C
    public final Range d() {
        return this.f8514S.d();
    }

    @Override // c0.InterfaceC0710C
    public final Range e(int i5) {
        Integer valueOf = Integer.valueOf(i5);
        Range range = this.f8516U;
        boolean contains = range.contains((Range) valueOf);
        InterfaceC0710C interfaceC0710C = this.f8514S;
        e.b(contains && i5 % interfaceC0710C.i() == 0, "Not supported height: " + i5 + " which is not in " + range + " or can not be divided by alignment " + interfaceC0710C.i());
        return this.f8515T;
    }

    @Override // c0.InterfaceC0710C
    public final Range h(int i5) {
        Integer valueOf = Integer.valueOf(i5);
        Range range = this.f8515T;
        boolean contains = range.contains((Range) valueOf);
        InterfaceC0710C interfaceC0710C = this.f8514S;
        e.b(contains && i5 % interfaceC0710C.c() == 0, "Not supported width: " + i5 + " which is not in " + range + " or can not be divided by alignment " + interfaceC0710C.c());
        return this.f8516U;
    }

    @Override // c0.InterfaceC0710C
    public final int i() {
        return this.f8514S.i();
    }

    @Override // c0.InterfaceC0710C
    public final Range j() {
        return this.f8515T;
    }

    @Override // c0.InterfaceC0710C
    public final boolean l(int i5, int i6) {
        InterfaceC0710C interfaceC0710C = this.f8514S;
        if (interfaceC0710C.l(i5, i6)) {
            return true;
        }
        Iterator it = this.f8517V.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getWidth() == i5 && size.getHeight() == i6) {
                return true;
            }
        }
        if (this.f8515T.contains((Range) Integer.valueOf(i5))) {
            return this.f8516U.contains((Range) Integer.valueOf(i6)) && i5 % interfaceC0710C.c() == 0 && i6 % interfaceC0710C.i() == 0;
        }
        return false;
    }

    @Override // c0.InterfaceC0710C
    public final boolean m() {
        return this.f8514S.m();
    }

    @Override // c0.InterfaceC0710C
    public final Range p() {
        return this.f8516U;
    }
}
