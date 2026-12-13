package C0;

import java.util.Locale;
import y0.AbstractC1527v;

/* renamed from: C0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0014g {

    /* renamed from: a, reason: collision with root package name */
    public int f870a;

    /* renamed from: b, reason: collision with root package name */
    public int f871b;

    /* renamed from: c, reason: collision with root package name */
    public int f872c;

    /* renamed from: d, reason: collision with root package name */
    public int f873d;

    /* renamed from: e, reason: collision with root package name */
    public int f874e;

    /* renamed from: f, reason: collision with root package name */
    public int f875f;

    /* renamed from: g, reason: collision with root package name */
    public int f876g;

    /* renamed from: h, reason: collision with root package name */
    public int f877h;

    /* renamed from: i, reason: collision with root package name */
    public int f878i;

    /* renamed from: j, reason: collision with root package name */
    public int f879j;

    /* renamed from: k, reason: collision with root package name */
    public long f880k;
    public int l;

    public final String toString() {
        int i9 = this.f870a;
        int i10 = this.f871b;
        int i11 = this.f872c;
        int i12 = this.f873d;
        int i13 = this.f874e;
        int i14 = this.f875f;
        int i15 = this.f876g;
        int i16 = this.f877h;
        int i17 = this.f878i;
        int i18 = this.f879j;
        long j9 = this.f880k;
        int i19 = this.l;
        String str = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        StringBuilder o8 = B2.v.o("DecoderCounters {\n decoderInits=", i9, ",\n decoderReleases=", i10, "\n queuedInputBuffers=");
        o8.append(i11);
        o8.append("\n skippedInputBuffers=");
        o8.append(i12);
        o8.append("\n renderedOutputBuffers=");
        o8.append(i13);
        o8.append("\n skippedOutputBuffers=");
        o8.append(i14);
        o8.append("\n droppedBuffers=");
        o8.append(i15);
        o8.append("\n droppedInputBuffers=");
        o8.append(i16);
        o8.append("\n maxConsecutiveDroppedBuffers=");
        o8.append(i17);
        o8.append("\n droppedToKeyframeEvents=");
        o8.append(i18);
        o8.append("\n totalVideoFrameProcessingOffsetUs=");
        o8.append(j9);
        o8.append("\n videoFrameProcessingOffsetCount=");
        o8.append(i19);
        o8.append("\n}");
        return o8.toString();
    }
}
