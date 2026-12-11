package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: X2.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254h1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0254h1 f3884a = new C0254h1();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f3886b = AbstractC0020i.g(1, FieldDescriptor.builder("systemInfo"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f3888c = AbstractC0020i.g(2, FieldDescriptor.builder(Constants.EVENT_NAME));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f3890d = AbstractC0020i.g(37, FieldDescriptor.builder("isThickClient"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f3892e = AbstractC0020i.g(61, FieldDescriptor.builder("clientType"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f3894f = AbstractC0020i.g(3, FieldDescriptor.builder("modelDownloadLogEvent"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f3896g = AbstractC0020i.g(20, FieldDescriptor.builder("customModelLoadLogEvent"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f3898h = AbstractC0020i.g(4, FieldDescriptor.builder("customModelInferenceLogEvent"));

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f3900i = AbstractC0020i.g(29, FieldDescriptor.builder("customModelCreateLogEvent"));
    public static final FieldDescriptor j = AbstractC0020i.g(5, FieldDescriptor.builder("onDeviceFaceDetectionLogEvent"));

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f3903k = AbstractC0020i.g(59, FieldDescriptor.builder("onDeviceFaceLoadLogEvent"));

    /* renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f3905l = AbstractC0020i.g(6, FieldDescriptor.builder("onDeviceTextDetectionLogEvent"));

    /* renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f3907m = AbstractC0020i.g(79, FieldDescriptor.builder("onDeviceTextDetectionLoadLogEvent"));

    /* renamed from: n, reason: collision with root package name */
    public static final FieldDescriptor f3908n = FieldDescriptor.builder("onDeviceBarcodeDetectionLogEvent").withProperty(new C0210a(7)).build();

    /* renamed from: o, reason: collision with root package name */
    public static final FieldDescriptor f3910o = AbstractC0020i.g(58, FieldDescriptor.builder("onDeviceBarcodeLoadLogEvent"));

    /* renamed from: p, reason: collision with root package name */
    public static final FieldDescriptor f3912p = AbstractC0020i.g(48, FieldDescriptor.builder("onDeviceImageLabelCreateLogEvent"));

    /* renamed from: q, reason: collision with root package name */
    public static final FieldDescriptor f3913q = AbstractC0020i.g(49, FieldDescriptor.builder("onDeviceImageLabelLoadLogEvent"));

    /* renamed from: r, reason: collision with root package name */
    public static final FieldDescriptor f3914r = AbstractC0020i.g(18, FieldDescriptor.builder("onDeviceImageLabelDetectionLogEvent"));

    /* renamed from: s, reason: collision with root package name */
    public static final FieldDescriptor f3916s = AbstractC0020i.g(26, FieldDescriptor.builder("onDeviceObjectCreateLogEvent"));

    /* renamed from: t, reason: collision with root package name */
    public static final FieldDescriptor f3918t = AbstractC0020i.g(27, FieldDescriptor.builder("onDeviceObjectLoadLogEvent"));

    /* renamed from: u, reason: collision with root package name */
    public static final FieldDescriptor f3920u = AbstractC0020i.g(28, FieldDescriptor.builder("onDeviceObjectInferenceLogEvent"));

    /* renamed from: v, reason: collision with root package name */
    public static final FieldDescriptor f3922v = AbstractC0020i.g(44, FieldDescriptor.builder("onDevicePoseDetectionLogEvent"));

    /* renamed from: w, reason: collision with root package name */
    public static final FieldDescriptor f3924w = AbstractC0020i.g(45, FieldDescriptor.builder("onDeviceSegmentationLogEvent"));

    /* renamed from: x, reason: collision with root package name */
    public static final FieldDescriptor f3926x = AbstractC0020i.g(19, FieldDescriptor.builder("onDeviceSmartReplyLogEvent"));

    /* renamed from: y, reason: collision with root package name */
    public static final FieldDescriptor f3928y = AbstractC0020i.g(21, FieldDescriptor.builder("onDeviceLanguageIdentificationLogEvent"));

    /* renamed from: z, reason: collision with root package name */
    public static final FieldDescriptor f3930z = AbstractC0020i.g(22, FieldDescriptor.builder("onDeviceTranslationLogEvent"));

    /* renamed from: A, reason: collision with root package name */
    public static final FieldDescriptor f3846A = FieldDescriptor.builder("cloudFaceDetectionLogEvent").withProperty(new C0210a(8)).build();

    /* renamed from: B, reason: collision with root package name */
    public static final FieldDescriptor f3848B = AbstractC0020i.g(9, FieldDescriptor.builder("cloudCropHintDetectionLogEvent"));

    /* renamed from: C, reason: collision with root package name */
    public static final FieldDescriptor f3849C = AbstractC0020i.g(10, FieldDescriptor.builder("cloudDocumentTextDetectionLogEvent"));

    /* renamed from: D, reason: collision with root package name */
    public static final FieldDescriptor f3851D = AbstractC0020i.g(11, FieldDescriptor.builder("cloudImagePropertiesDetectionLogEvent"));

    /* renamed from: E, reason: collision with root package name */
    public static final FieldDescriptor f3853E = AbstractC0020i.g(12, FieldDescriptor.builder("cloudImageLabelDetectionLogEvent"));

    /* renamed from: F, reason: collision with root package name */
    public static final FieldDescriptor f3855F = AbstractC0020i.g(13, FieldDescriptor.builder("cloudLandmarkDetectionLogEvent"));

    /* renamed from: G, reason: collision with root package name */
    public static final FieldDescriptor f3857G = AbstractC0020i.g(14, FieldDescriptor.builder("cloudLogoDetectionLogEvent"));

    /* renamed from: H, reason: collision with root package name */
    public static final FieldDescriptor f3859H = AbstractC0020i.g(15, FieldDescriptor.builder("cloudSafeSearchDetectionLogEvent"));

    /* renamed from: I, reason: collision with root package name */
    public static final FieldDescriptor f3861I = AbstractC0020i.g(16, FieldDescriptor.builder("cloudTextDetectionLogEvent"));

    /* renamed from: J, reason: collision with root package name */
    public static final FieldDescriptor f3863J = AbstractC0020i.g(17, FieldDescriptor.builder("cloudWebSearchDetectionLogEvent"));

    /* renamed from: K, reason: collision with root package name */
    public static final FieldDescriptor f3865K = AbstractC0020i.g(23, FieldDescriptor.builder("automlImageLabelingCreateLogEvent"));

    /* renamed from: L, reason: collision with root package name */
    public static final FieldDescriptor f3867L = AbstractC0020i.g(24, FieldDescriptor.builder("automlImageLabelingLoadLogEvent"));

    /* renamed from: M, reason: collision with root package name */
    public static final FieldDescriptor f3869M = AbstractC0020i.g(25, FieldDescriptor.builder("automlImageLabelingInferenceLogEvent"));

    /* renamed from: N, reason: collision with root package name */
    public static final FieldDescriptor f3871N = FieldDescriptor.builder("isModelDownloadedLogEvent").withProperty(new C0210a(39)).build();

    /* renamed from: O, reason: collision with root package name */
    public static final FieldDescriptor f3872O = AbstractC0020i.g(40, FieldDescriptor.builder("deleteModelLogEvent"));

    /* renamed from: P, reason: collision with root package name */
    public static final FieldDescriptor f3873P = AbstractC0020i.g(30, FieldDescriptor.builder("aggregatedAutomlImageLabelingInferenceLogEvent"));

    /* renamed from: Q, reason: collision with root package name */
    public static final FieldDescriptor f3874Q = AbstractC0020i.g(31, FieldDescriptor.builder("aggregatedCustomModelInferenceLogEvent"));

    /* renamed from: R, reason: collision with root package name */
    public static final FieldDescriptor f3875R = AbstractC0020i.g(32, FieldDescriptor.builder("aggregatedOnDeviceFaceDetectionLogEvent"));

    /* renamed from: S, reason: collision with root package name */
    public static final FieldDescriptor f3876S = AbstractC0020i.g(33, FieldDescriptor.builder("aggregatedOnDeviceBarcodeDetectionLogEvent"));

    /* renamed from: T, reason: collision with root package name */
    public static final FieldDescriptor f3877T = AbstractC0020i.g(34, FieldDescriptor.builder("aggregatedOnDeviceImageLabelDetectionLogEvent"));

    /* renamed from: U, reason: collision with root package name */
    public static final FieldDescriptor f3878U = AbstractC0020i.g(35, FieldDescriptor.builder("aggregatedOnDeviceObjectInferenceLogEvent"));

    /* renamed from: V, reason: collision with root package name */
    public static final FieldDescriptor f3879V = AbstractC0020i.g(36, FieldDescriptor.builder("aggregatedOnDeviceTextDetectionLogEvent"));

    /* renamed from: W, reason: collision with root package name */
    public static final FieldDescriptor f3880W = AbstractC0020i.g(46, FieldDescriptor.builder("aggregatedOnDevicePoseDetectionLogEvent"));

    /* renamed from: X, reason: collision with root package name */
    public static final FieldDescriptor f3881X = AbstractC0020i.g(47, FieldDescriptor.builder("aggregatedOnDeviceSegmentationLogEvent"));

    /* renamed from: Y, reason: collision with root package name */
    public static final FieldDescriptor f3882Y = AbstractC0020i.g(69, FieldDescriptor.builder("pipelineAccelerationInferenceEvents"));

    /* renamed from: Z, reason: collision with root package name */
    public static final FieldDescriptor f3883Z = AbstractC0020i.g(42, FieldDescriptor.builder("remoteConfigLogEvent"));

    /* renamed from: a0, reason: collision with root package name */
    public static final FieldDescriptor f3885a0 = FieldDescriptor.builder("inputImageConstructionLogEvent").withProperty(new C0210a(50)).build();

    /* renamed from: b0, reason: collision with root package name */
    public static final FieldDescriptor f3887b0 = AbstractC0020i.g(51, FieldDescriptor.builder("leakedHandleEvent"));

    /* renamed from: c0, reason: collision with root package name */
    public static final FieldDescriptor f3889c0 = AbstractC0020i.g(52, FieldDescriptor.builder("cameraSourceLogEvent"));

    /* renamed from: d0, reason: collision with root package name */
    public static final FieldDescriptor f3891d0 = AbstractC0020i.g(53, FieldDescriptor.builder("imageLabelOptionalModuleLogEvent"));

    /* renamed from: e0, reason: collision with root package name */
    public static final FieldDescriptor f3893e0 = AbstractC0020i.g(54, FieldDescriptor.builder("languageIdentificationOptionalModuleLogEvent"));

    /* renamed from: f0, reason: collision with root package name */
    public static final FieldDescriptor f3895f0 = AbstractC0020i.g(60, FieldDescriptor.builder("faceDetectionOptionalModuleLogEvent"));

    /* renamed from: g0, reason: collision with root package name */
    public static final FieldDescriptor f3897g0 = AbstractC0020i.g(85, FieldDescriptor.builder("documentDetectionOptionalModuleLogEvent"));

    /* renamed from: h0, reason: collision with root package name */
    public static final FieldDescriptor f3899h0 = AbstractC0020i.g(86, FieldDescriptor.builder("documentCroppingOptionalModuleLogEvent"));

    /* renamed from: i0, reason: collision with root package name */
    public static final FieldDescriptor f3901i0 = AbstractC0020i.g(87, FieldDescriptor.builder("documentEnhancementOptionalModuleLogEvent"));

    /* renamed from: j0, reason: collision with root package name */
    public static final FieldDescriptor f3902j0 = AbstractC0020i.g(55, FieldDescriptor.builder("nlClassifierOptionalModuleLogEvent"));

    /* renamed from: k0, reason: collision with root package name */
    public static final FieldDescriptor f3904k0 = AbstractC0020i.g(56, FieldDescriptor.builder("nlClassifierClientLibraryLogEvent"));

    /* renamed from: l0, reason: collision with root package name */
    public static final FieldDescriptor f3906l0 = AbstractC0020i.g(57, FieldDescriptor.builder("accelerationAllowlistLogEvent"));
    public static final FieldDescriptor m0 = AbstractC0020i.g(62, FieldDescriptor.builder("toxicityDetectionCreateEvent"));

    /* renamed from: n0, reason: collision with root package name */
    public static final FieldDescriptor f3909n0 = FieldDescriptor.builder("toxicityDetectionLoadEvent").withProperty(new C0210a(63)).build();

    /* renamed from: o0, reason: collision with root package name */
    public static final FieldDescriptor f3911o0 = AbstractC0020i.g(64, FieldDescriptor.builder("toxicityDetectionInferenceEvent"));
    public static final FieldDescriptor p0 = AbstractC0020i.g(65, FieldDescriptor.builder("barcodeDetectionOptionalModuleLogEvent"));
    public static final FieldDescriptor q0 = AbstractC0020i.g(66, FieldDescriptor.builder("customImageLabelOptionalModuleLogEvent"));

    /* renamed from: r0, reason: collision with root package name */
    public static final FieldDescriptor f3915r0 = AbstractC0020i.g(67, FieldDescriptor.builder("codeScannerScanApiEvent"));

    /* renamed from: s0, reason: collision with root package name */
    public static final FieldDescriptor f3917s0 = AbstractC0020i.g(68, FieldDescriptor.builder("codeScannerOptionalModuleEvent"));

    /* renamed from: t0, reason: collision with root package name */
    public static final FieldDescriptor f3919t0 = AbstractC0020i.g(70, FieldDescriptor.builder("onDeviceExplicitContentCreateLogEvent"));

    /* renamed from: u0, reason: collision with root package name */
    public static final FieldDescriptor f3921u0 = AbstractC0020i.g(71, FieldDescriptor.builder("onDeviceExplicitContentLoadLogEvent"));

    /* renamed from: v0, reason: collision with root package name */
    public static final FieldDescriptor f3923v0 = AbstractC0020i.g(72, FieldDescriptor.builder("onDeviceExplicitContentInferenceLogEvent"));

    /* renamed from: w0, reason: collision with root package name */
    public static final FieldDescriptor f3925w0 = AbstractC0020i.g(73, FieldDescriptor.builder("aggregatedOnDeviceExplicitContentLogEvent"));

    /* renamed from: x0, reason: collision with root package name */
    public static final FieldDescriptor f3927x0 = AbstractC0020i.g(74, FieldDescriptor.builder("onDeviceFaceMeshCreateLogEvent"));

    /* renamed from: y0, reason: collision with root package name */
    public static final FieldDescriptor f3929y0 = AbstractC0020i.g(75, FieldDescriptor.builder("onDeviceFaceMeshLoadLogEvent"));

    /* renamed from: z0, reason: collision with root package name */
    public static final FieldDescriptor f3931z0 = AbstractC0020i.g(76, FieldDescriptor.builder("onDeviceFaceMeshLogEvent"));

    /* renamed from: A0, reason: collision with root package name */
    public static final FieldDescriptor f3847A0 = FieldDescriptor.builder("aggregatedOnDeviceFaceMeshLogEvent").withProperty(new C0210a(77)).build();
    public static final FieldDescriptor B0 = AbstractC0020i.g(78, FieldDescriptor.builder("smartReplyOptionalModuleLogEvent"));

    /* renamed from: C0, reason: collision with root package name */
    public static final FieldDescriptor f3850C0 = AbstractC0020i.g(80, FieldDescriptor.builder("textDetectionOptionalModuleLogEvent"));

    /* renamed from: D0, reason: collision with root package name */
    public static final FieldDescriptor f3852D0 = AbstractC0020i.g(81, FieldDescriptor.builder("onDeviceImageQualityAnalysisCreateLogEvent"));

    /* renamed from: E0, reason: collision with root package name */
    public static final FieldDescriptor f3854E0 = AbstractC0020i.g(82, FieldDescriptor.builder("onDeviceImageQualityAnalysisLoadLogEvent"));

    /* renamed from: F0, reason: collision with root package name */
    public static final FieldDescriptor f3856F0 = AbstractC0020i.g(83, FieldDescriptor.builder("onDeviceImageQualityAnalysisLogEvent"));

    /* renamed from: G0, reason: collision with root package name */
    public static final FieldDescriptor f3858G0 = AbstractC0020i.g(84, FieldDescriptor.builder("aggregatedOnDeviceImageQualityAnalysisLogEvent"));

    /* renamed from: H0, reason: collision with root package name */
    public static final FieldDescriptor f3860H0 = AbstractC0020i.g(88, FieldDescriptor.builder("imageQualityAnalysisOptionalModuleLogEvent"));

    /* renamed from: I0, reason: collision with root package name */
    public static final FieldDescriptor f3862I0 = AbstractC0020i.g(89, FieldDescriptor.builder("imageCaptioningOptionalModuleLogEvent"));

    /* renamed from: J0, reason: collision with root package name */
    public static final FieldDescriptor f3864J0 = AbstractC0020i.g(90, FieldDescriptor.builder("onDeviceImageCaptioningCreateLogEvent"));

    /* renamed from: K0, reason: collision with root package name */
    public static final FieldDescriptor f3866K0 = AbstractC0020i.g(91, FieldDescriptor.builder("onDeviceImageCaptioningLoadLogEvent"));

    /* renamed from: L0, reason: collision with root package name */
    public static final FieldDescriptor f3868L0 = AbstractC0020i.g(92, FieldDescriptor.builder("onDeviceImageCaptioningInferenceLogEvent"));

    /* renamed from: M0, reason: collision with root package name */
    public static final FieldDescriptor f3870M0 = AbstractC0020i.g(93, FieldDescriptor.builder("aggregatedOnDeviceImageCaptioningInferenceLogEvent"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0286m3 c0286m3 = (C0286m3) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f3886b, c0286m3.f3966a);
        objectEncoderContext2.add(f3888c, c0286m3.f3967b);
        objectEncoderContext2.add(f3890d, (Object) null);
        objectEncoderContext2.add(f3892e, (Object) null);
        objectEncoderContext2.add(f3894f, (Object) null);
        objectEncoderContext2.add(f3896g, (Object) null);
        objectEncoderContext2.add(f3898h, (Object) null);
        objectEncoderContext2.add(f3900i, (Object) null);
        objectEncoderContext2.add(j, (Object) null);
        objectEncoderContext2.add(f3903k, (Object) null);
        objectEncoderContext2.add(f3905l, (Object) null);
        objectEncoderContext2.add(f3907m, (Object) null);
        objectEncoderContext2.add(f3908n, (Object) null);
        objectEncoderContext2.add(f3910o, (Object) null);
        objectEncoderContext2.add(f3912p, (Object) null);
        objectEncoderContext2.add(f3913q, (Object) null);
        objectEncoderContext2.add(f3914r, (Object) null);
        objectEncoderContext2.add(f3916s, (Object) null);
        objectEncoderContext2.add(f3918t, (Object) null);
        objectEncoderContext2.add(f3920u, (Object) null);
        objectEncoderContext2.add(f3922v, (Object) null);
        objectEncoderContext2.add(f3924w, (Object) null);
        objectEncoderContext2.add(f3926x, (Object) null);
        objectEncoderContext2.add(f3928y, (Object) null);
        objectEncoderContext2.add(f3930z, (Object) null);
        objectEncoderContext2.add(f3846A, (Object) null);
        objectEncoderContext2.add(f3848B, (Object) null);
        objectEncoderContext2.add(f3849C, (Object) null);
        objectEncoderContext2.add(f3851D, (Object) null);
        objectEncoderContext2.add(f3853E, (Object) null);
        objectEncoderContext2.add(f3855F, (Object) null);
        objectEncoderContext2.add(f3857G, (Object) null);
        objectEncoderContext2.add(f3859H, (Object) null);
        objectEncoderContext2.add(f3861I, (Object) null);
        objectEncoderContext2.add(f3863J, (Object) null);
        objectEncoderContext2.add(f3865K, (Object) null);
        objectEncoderContext2.add(f3867L, (Object) null);
        objectEncoderContext2.add(f3869M, (Object) null);
        objectEncoderContext2.add(f3871N, (Object) null);
        objectEncoderContext2.add(f3872O, (Object) null);
        objectEncoderContext2.add(f3873P, (Object) null);
        objectEncoderContext2.add(f3874Q, (Object) null);
        objectEncoderContext2.add(f3875R, (Object) null);
        objectEncoderContext2.add(f3876S, (Object) null);
        objectEncoderContext2.add(f3877T, (Object) null);
        objectEncoderContext2.add(f3878U, (Object) null);
        objectEncoderContext2.add(f3879V, (Object) null);
        objectEncoderContext2.add(f3880W, (Object) null);
        objectEncoderContext2.add(f3881X, (Object) null);
        objectEncoderContext2.add(f3882Y, (Object) null);
        objectEncoderContext2.add(f3883Z, (Object) null);
        objectEncoderContext2.add(f3885a0, c0286m3.f3968c);
        objectEncoderContext2.add(f3887b0, (Object) null);
        objectEncoderContext2.add(f3889c0, (Object) null);
        objectEncoderContext2.add(f3891d0, (Object) null);
        objectEncoderContext2.add(f3893e0, (Object) null);
        objectEncoderContext2.add(f3895f0, (Object) null);
        objectEncoderContext2.add(f3897g0, (Object) null);
        objectEncoderContext2.add(f3899h0, (Object) null);
        objectEncoderContext2.add(f3901i0, (Object) null);
        objectEncoderContext2.add(f3902j0, (Object) null);
        objectEncoderContext2.add(f3904k0, (Object) null);
        objectEncoderContext2.add(f3906l0, (Object) null);
        objectEncoderContext2.add(m0, (Object) null);
        objectEncoderContext2.add(f3909n0, (Object) null);
        objectEncoderContext2.add(f3911o0, (Object) null);
        objectEncoderContext2.add(p0, (Object) null);
        objectEncoderContext2.add(q0, (Object) null);
        objectEncoderContext2.add(f3915r0, (Object) null);
        objectEncoderContext2.add(f3917s0, (Object) null);
        objectEncoderContext2.add(f3919t0, (Object) null);
        objectEncoderContext2.add(f3921u0, (Object) null);
        objectEncoderContext2.add(f3923v0, (Object) null);
        objectEncoderContext2.add(f3925w0, (Object) null);
        objectEncoderContext2.add(f3927x0, (Object) null);
        objectEncoderContext2.add(f3929y0, (Object) null);
        objectEncoderContext2.add(f3931z0, (Object) null);
        objectEncoderContext2.add(f3847A0, (Object) null);
        objectEncoderContext2.add(B0, (Object) null);
        objectEncoderContext2.add(f3850C0, (Object) null);
        objectEncoderContext2.add(f3852D0, (Object) null);
        objectEncoderContext2.add(f3854E0, (Object) null);
        objectEncoderContext2.add(f3856F0, (Object) null);
        objectEncoderContext2.add(f3858G0, (Object) null);
        objectEncoderContext2.add(f3860H0, (Object) null);
        objectEncoderContext2.add(f3862I0, (Object) null);
        objectEncoderContext2.add(f3864J0, (Object) null);
        objectEncoderContext2.add(f3866K0, (Object) null);
        objectEncoderContext2.add(f3868L0, (Object) null);
        objectEncoderContext2.add(f3870M0, (Object) null);
    }
}
