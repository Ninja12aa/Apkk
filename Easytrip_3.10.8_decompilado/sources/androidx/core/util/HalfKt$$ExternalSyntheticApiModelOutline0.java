package androidx.core.util;

import android.content.ClipData;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.Insets;
import android.location.GnssMeasurementsEvent$Callback;
import android.location.GnssStatus;
import android.location.LocationRequest;
import android.os.LocaleList;
import android.os.OutcomeReceiver;
import android.os.ProfilingManager;
import android.text.PrecomputedText;
import android.text.TextPaint;
import android.view.ContentInfo;
import android.view.PointerIcon;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class HalfKt$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ float m(GnssStatus gnssStatus, int i) {
        return gnssStatus.getCn0DbHz(i);
    }

    public static /* bridge */ /* synthetic */ int m(GnssStatus gnssStatus) {
        return gnssStatus.hashCode();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ int m3729m(GnssStatus gnssStatus, int i) {
        return gnssStatus.getSvid(i);
    }

    public static /* bridge */ /* synthetic */ ImageDecoder$OnHeaderDecodedListener m(Object obj) {
        return (ImageDecoder$OnHeaderDecodedListener) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ GnssMeasurementsEvent$Callback m3736m(Object obj) {
        return (GnssMeasurementsEvent$Callback) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ GnssStatus m3737m(Object obj) {
        return (GnssStatus) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ LocationRequest m3738m(Object obj) {
        return (LocationRequest) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ LocaleList m3741m(Object obj) {
        return (LocaleList) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ OutcomeReceiver m3742m(Object obj) {
        return (OutcomeReceiver) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ ProfilingManager m3743m(Object obj) {
        return (ProfilingManager) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ PrecomputedText.Params.Builder m3744m(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ PrecomputedText m3745m(Object obj) {
        return (PrecomputedText) obj;
    }

    public static /* synthetic */ ContentInfo.Builder m(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ ContentInfo.Builder m3748m(ContentInfo contentInfo) {
        return new ContentInfo.Builder(contentInfo);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ ContentInfo m3749m(Object obj) {
        return (ContentInfo) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ PointerIcon m3750m(Object obj) {
        return (PointerIcon) obj;
    }

    public static /* synthetic */ WindowInsetsAnimation.Bounds m(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsetsAnimation m(int i, Interpolator interpolator, long j) {
        return new WindowInsetsAnimation(i, interpolator, j);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m3752m() {
        return GnssMeasurementsEvent$Callback.class;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m3755m() {
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m3757m(GnssStatus gnssStatus, int i) {
        return gnssStatus.usedInFix(i);
    }

    public static /* bridge */ /* synthetic */ boolean m(GnssStatus gnssStatus, Object obj) {
        return gnssStatus.equals(obj);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m3758m(Object obj) {
        return obj instanceof PrecomputedText;
    }

    public static /* bridge */ /* synthetic */ float m$1(GnssStatus gnssStatus, int i) {
        return gnssStatus.getAzimuthDegrees(i);
    }

    public static /* bridge */ /* synthetic */ int m$1(GnssStatus gnssStatus) {
        return gnssStatus.getSatelliteCount();
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ int m3760m$1(GnssStatus gnssStatus, int i) {
        return gnssStatus.getConstellationType(i);
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m3761m$1() {
        return ProfilingManager.class;
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m3762m$1() {
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m3763m$1(GnssStatus gnssStatus, int i) {
        return gnssStatus.hasEphemerisData(i);
    }

    public static /* bridge */ /* synthetic */ float m$2(GnssStatus gnssStatus, int i) {
        return gnssStatus.getElevationDegrees(i);
    }

    /* renamed from: m$2, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m3764m$2(GnssStatus gnssStatus, int i) {
        return gnssStatus.hasAlmanacData(i);
    }
}
