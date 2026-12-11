package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: Y2.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0583y2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0583y2 f4978a = new C0583y2();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4981b = AbstractC0020i.p(1, FieldDescriptor.builder("systemInfo"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4984c = AbstractC0020i.p(2, FieldDescriptor.builder(Constants.EVENT_NAME));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4987d = AbstractC0020i.p(37, FieldDescriptor.builder("isThickClient"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4990e = AbstractC0020i.p(61, FieldDescriptor.builder("clientType"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f4993f = AbstractC0020i.p(3, FieldDescriptor.builder("modelDownloadLogEvent"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f4996g = AbstractC0020i.p(20, FieldDescriptor.builder("customModelLoadLogEvent"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f4999h = AbstractC0020i.p(4, FieldDescriptor.builder("customModelInferenceLogEvent"));

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f5002i = AbstractC0020i.p(29, FieldDescriptor.builder("customModelCreateLogEvent"));
    public static final FieldDescriptor j = AbstractC0020i.p(5, FieldDescriptor.builder("onDeviceFaceDetectionLogEvent"));

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f5007k = AbstractC0020i.p(59, FieldDescriptor.builder("onDeviceFaceLoadLogEvent"));

    /* renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f5010l = AbstractC0020i.p(6, FieldDescriptor.builder("onDeviceTextDetectionLogEvent"));

    /* renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f5013m = AbstractC0020i.p(79, FieldDescriptor.builder("onDeviceTextDetectionLoadLogEvent"));

    /* renamed from: n, reason: collision with root package name */
    public static final FieldDescriptor f5015n = FieldDescriptor.builder("onDeviceBarcodeDetectionLogEvent").withProperty(new G(7)).build();

    /* renamed from: o, reason: collision with root package name */
    public static final FieldDescriptor f5018o = AbstractC0020i.p(58, FieldDescriptor.builder("onDeviceBarcodeLoadLogEvent"));

    /* renamed from: p, reason: collision with root package name */
    public static final FieldDescriptor f5021p = AbstractC0020i.p(48, FieldDescriptor.builder("onDeviceImageLabelCreateLogEvent"));

    /* renamed from: q, reason: collision with root package name */
    public static final FieldDescriptor f5023q = AbstractC0020i.p(49, FieldDescriptor.builder("onDeviceImageLabelLoadLogEvent"));

    /* renamed from: r, reason: collision with root package name */
    public static final FieldDescriptor f5025r = AbstractC0020i.p(18, FieldDescriptor.builder("onDeviceImageLabelDetectionLogEvent"));

    /* renamed from: s, reason: collision with root package name */
    public static final FieldDescriptor f5028s = AbstractC0020i.p(26, FieldDescriptor.builder("onDeviceObjectCreateLogEvent"));

    /* renamed from: t, reason: collision with root package name */
    public static final FieldDescriptor f5030t = AbstractC0020i.p(27, FieldDescriptor.builder("onDeviceObjectLoadLogEvent"));

    /* renamed from: u, reason: collision with root package name */
    public static final FieldDescriptor f5033u = AbstractC0020i.p(28, FieldDescriptor.builder("onDeviceObjectInferenceLogEvent"));

    /* renamed from: v, reason: collision with root package name */
    public static final FieldDescriptor f5035v = AbstractC0020i.p(44, FieldDescriptor.builder("onDevicePoseDetectionLogEvent"));

    /* renamed from: w, reason: collision with root package name */
    public static final FieldDescriptor f5037w = AbstractC0020i.p(45, FieldDescriptor.builder("onDeviceSegmentationLogEvent"));

    /* renamed from: x, reason: collision with root package name */
    public static final FieldDescriptor f5040x = AbstractC0020i.p(19, FieldDescriptor.builder("onDeviceSmartReplyLogEvent"));

    /* renamed from: y, reason: collision with root package name */
    public static final FieldDescriptor f5043y = AbstractC0020i.p(21, FieldDescriptor.builder("onDeviceLanguageIdentificationLogEvent"));

    /* renamed from: z, reason: collision with root package name */
    public static final FieldDescriptor f5045z = AbstractC0020i.p(22, FieldDescriptor.builder("onDeviceTranslationLogEvent"));

    /* renamed from: A, reason: collision with root package name */
    public static final FieldDescriptor f4928A = FieldDescriptor.builder("cloudFaceDetectionLogEvent").withProperty(new G(8)).build();

    /* renamed from: B, reason: collision with root package name */
    public static final FieldDescriptor f4930B = AbstractC0020i.p(9, FieldDescriptor.builder("cloudCropHintDetectionLogEvent"));

    /* renamed from: C, reason: collision with root package name */
    public static final FieldDescriptor f4931C = AbstractC0020i.p(10, FieldDescriptor.builder("cloudDocumentTextDetectionLogEvent"));

    /* renamed from: D, reason: collision with root package name */
    public static final FieldDescriptor f4933D = AbstractC0020i.p(11, FieldDescriptor.builder("cloudImagePropertiesDetectionLogEvent"));

    /* renamed from: E, reason: collision with root package name */
    public static final FieldDescriptor f4935E = AbstractC0020i.p(12, FieldDescriptor.builder("cloudImageLabelDetectionLogEvent"));

    /* renamed from: F, reason: collision with root package name */
    public static final FieldDescriptor f4937F = AbstractC0020i.p(13, FieldDescriptor.builder("cloudLandmarkDetectionLogEvent"));

    /* renamed from: G, reason: collision with root package name */
    public static final FieldDescriptor f4939G = AbstractC0020i.p(14, FieldDescriptor.builder("cloudLogoDetectionLogEvent"));

    /* renamed from: H, reason: collision with root package name */
    public static final FieldDescriptor f4941H = AbstractC0020i.p(15, FieldDescriptor.builder("cloudSafeSearchDetectionLogEvent"));

    /* renamed from: I, reason: collision with root package name */
    public static final FieldDescriptor f4943I = AbstractC0020i.p(16, FieldDescriptor.builder("cloudTextDetectionLogEvent"));

    /* renamed from: J, reason: collision with root package name */
    public static final FieldDescriptor f4945J = AbstractC0020i.p(17, FieldDescriptor.builder("cloudWebSearchDetectionLogEvent"));

    /* renamed from: K, reason: collision with root package name */
    public static final FieldDescriptor f4947K = AbstractC0020i.p(23, FieldDescriptor.builder("automlImageLabelingCreateLogEvent"));

    /* renamed from: L, reason: collision with root package name */
    public static final FieldDescriptor f4949L = AbstractC0020i.p(24, FieldDescriptor.builder("automlImageLabelingLoadLogEvent"));

    /* renamed from: M, reason: collision with root package name */
    public static final FieldDescriptor f4951M = AbstractC0020i.p(25, FieldDescriptor.builder("automlImageLabelingInferenceLogEvent"));

    /* renamed from: N, reason: collision with root package name */
    public static final FieldDescriptor f4953N = FieldDescriptor.builder("isModelDownloadedLogEvent").withProperty(new G(39)).build();

    /* renamed from: O, reason: collision with root package name */
    public static final FieldDescriptor f4955O = AbstractC0020i.p(40, FieldDescriptor.builder("deleteModelLogEvent"));

    /* renamed from: P, reason: collision with root package name */
    public static final FieldDescriptor f4957P = AbstractC0020i.p(30, FieldDescriptor.builder("aggregatedAutomlImageLabelingInferenceLogEvent"));

    /* renamed from: Q, reason: collision with root package name */
    public static final FieldDescriptor f4959Q = AbstractC0020i.p(31, FieldDescriptor.builder("aggregatedCustomModelInferenceLogEvent"));

    /* renamed from: R, reason: collision with root package name */
    public static final FieldDescriptor f4961R = AbstractC0020i.p(32, FieldDescriptor.builder("aggregatedOnDeviceFaceDetectionLogEvent"));

    /* renamed from: S, reason: collision with root package name */
    public static final FieldDescriptor f4963S = AbstractC0020i.p(33, FieldDescriptor.builder("aggregatedOnDeviceBarcodeDetectionLogEvent"));

    /* renamed from: T, reason: collision with root package name */
    public static final FieldDescriptor f4965T = AbstractC0020i.p(34, FieldDescriptor.builder("aggregatedOnDeviceImageLabelDetectionLogEvent"));

    /* renamed from: U, reason: collision with root package name */
    public static final FieldDescriptor f4967U = AbstractC0020i.p(35, FieldDescriptor.builder("aggregatedOnDeviceObjectInferenceLogEvent"));

    /* renamed from: V, reason: collision with root package name */
    public static final FieldDescriptor f4969V = AbstractC0020i.p(36, FieldDescriptor.builder("aggregatedOnDeviceTextDetectionLogEvent"));

    /* renamed from: W, reason: collision with root package name */
    public static final FieldDescriptor f4970W = AbstractC0020i.p(46, FieldDescriptor.builder("aggregatedOnDevicePoseDetectionLogEvent"));

    /* renamed from: X, reason: collision with root package name */
    public static final FieldDescriptor f4972X = AbstractC0020i.p(47, FieldDescriptor.builder("aggregatedOnDeviceSegmentationLogEvent"));

    /* renamed from: Y, reason: collision with root package name */
    public static final FieldDescriptor f4974Y = AbstractC0020i.p(69, FieldDescriptor.builder("pipelineAccelerationInferenceEvents"));

    /* renamed from: Z, reason: collision with root package name */
    public static final FieldDescriptor f4976Z = AbstractC0020i.p(42, FieldDescriptor.builder("remoteConfigLogEvent"));

    /* renamed from: a0, reason: collision with root package name */
    public static final FieldDescriptor f4979a0 = FieldDescriptor.builder("inputImageConstructionLogEvent").withProperty(new G(50)).build();

    /* renamed from: b0, reason: collision with root package name */
    public static final FieldDescriptor f4982b0 = AbstractC0020i.p(51, FieldDescriptor.builder("leakedHandleEvent"));

    /* renamed from: c0, reason: collision with root package name */
    public static final FieldDescriptor f4985c0 = AbstractC0020i.p(52, FieldDescriptor.builder("cameraSourceLogEvent"));

    /* renamed from: d0, reason: collision with root package name */
    public static final FieldDescriptor f4988d0 = AbstractC0020i.p(53, FieldDescriptor.builder("imageLabelOptionalModuleLogEvent"));

    /* renamed from: e0, reason: collision with root package name */
    public static final FieldDescriptor f4991e0 = AbstractC0020i.p(54, FieldDescriptor.builder("languageIdentificationOptionalModuleLogEvent"));

    /* renamed from: f0, reason: collision with root package name */
    public static final FieldDescriptor f4994f0 = AbstractC0020i.p(60, FieldDescriptor.builder("faceDetectionOptionalModuleLogEvent"));

    /* renamed from: g0, reason: collision with root package name */
    public static final FieldDescriptor f4997g0 = AbstractC0020i.p(85, FieldDescriptor.builder("documentDetectionOptionalModuleLogEvent"));

    /* renamed from: h0, reason: collision with root package name */
    public static final FieldDescriptor f5000h0 = AbstractC0020i.p(86, FieldDescriptor.builder("documentCroppingOptionalModuleLogEvent"));

    /* renamed from: i0, reason: collision with root package name */
    public static final FieldDescriptor f5003i0 = AbstractC0020i.p(87, FieldDescriptor.builder("documentEnhancementOptionalModuleLogEvent"));

    /* renamed from: j0, reason: collision with root package name */
    public static final FieldDescriptor f5005j0 = AbstractC0020i.p(55, FieldDescriptor.builder("nlClassifierOptionalModuleLogEvent"));

    /* renamed from: k0, reason: collision with root package name */
    public static final FieldDescriptor f5008k0 = AbstractC0020i.p(56, FieldDescriptor.builder("nlClassifierClientLibraryLogEvent"));

    /* renamed from: l0, reason: collision with root package name */
    public static final FieldDescriptor f5011l0 = AbstractC0020i.p(57, FieldDescriptor.builder("accelerationAllowlistLogEvent"));
    public static final FieldDescriptor m0 = AbstractC0020i.p(62, FieldDescriptor.builder("toxicityDetectionCreateEvent"));

    /* renamed from: n0, reason: collision with root package name */
    public static final FieldDescriptor f5016n0 = FieldDescriptor.builder("toxicityDetectionLoadEvent").withProperty(new G(63)).build();

    /* renamed from: o0, reason: collision with root package name */
    public static final FieldDescriptor f5019o0 = AbstractC0020i.p(64, FieldDescriptor.builder("toxicityDetectionInferenceEvent"));
    public static final FieldDescriptor p0 = AbstractC0020i.p(65, FieldDescriptor.builder("barcodeDetectionOptionalModuleLogEvent"));
    public static final FieldDescriptor q0 = AbstractC0020i.p(66, FieldDescriptor.builder("customImageLabelOptionalModuleLogEvent"));

    /* renamed from: r0, reason: collision with root package name */
    public static final FieldDescriptor f5026r0 = AbstractC0020i.p(67, FieldDescriptor.builder("codeScannerScanApiEvent"));

    /* renamed from: s0, reason: collision with root package name */
    public static final FieldDescriptor f5029s0 = AbstractC0020i.p(68, FieldDescriptor.builder("codeScannerOptionalModuleEvent"));

    /* renamed from: t0, reason: collision with root package name */
    public static final FieldDescriptor f5031t0 = AbstractC0020i.p(70, FieldDescriptor.builder("onDeviceExplicitContentCreateLogEvent"));

    /* renamed from: u0, reason: collision with root package name */
    public static final FieldDescriptor f5034u0 = AbstractC0020i.p(71, FieldDescriptor.builder("onDeviceExplicitContentLoadLogEvent"));

    /* renamed from: v0, reason: collision with root package name */
    public static final FieldDescriptor f5036v0 = AbstractC0020i.p(72, FieldDescriptor.builder("onDeviceExplicitContentInferenceLogEvent"));

    /* renamed from: w0, reason: collision with root package name */
    public static final FieldDescriptor f5038w0 = AbstractC0020i.p(73, FieldDescriptor.builder("aggregatedOnDeviceExplicitContentLogEvent"));

    /* renamed from: x0, reason: collision with root package name */
    public static final FieldDescriptor f5041x0 = AbstractC0020i.p(74, FieldDescriptor.builder("onDeviceFaceMeshCreateLogEvent"));

    /* renamed from: y0, reason: collision with root package name */
    public static final FieldDescriptor f5044y0 = AbstractC0020i.p(75, FieldDescriptor.builder("onDeviceFaceMeshLoadLogEvent"));

    /* renamed from: z0, reason: collision with root package name */
    public static final FieldDescriptor f5046z0 = AbstractC0020i.p(76, FieldDescriptor.builder("onDeviceFaceMeshLogEvent"));

    /* renamed from: A0, reason: collision with root package name */
    public static final FieldDescriptor f4929A0 = FieldDescriptor.builder("aggregatedOnDeviceFaceMeshLogEvent").withProperty(new G(77)).build();
    public static final FieldDescriptor B0 = AbstractC0020i.p(78, FieldDescriptor.builder("smartReplyOptionalModuleLogEvent"));

    /* renamed from: C0, reason: collision with root package name */
    public static final FieldDescriptor f4932C0 = AbstractC0020i.p(80, FieldDescriptor.builder("textDetectionOptionalModuleLogEvent"));

    /* renamed from: D0, reason: collision with root package name */
    public static final FieldDescriptor f4934D0 = AbstractC0020i.p(81, FieldDescriptor.builder("onDeviceImageQualityAnalysisCreateLogEvent"));

    /* renamed from: E0, reason: collision with root package name */
    public static final FieldDescriptor f4936E0 = AbstractC0020i.p(82, FieldDescriptor.builder("onDeviceImageQualityAnalysisLoadLogEvent"));

    /* renamed from: F0, reason: collision with root package name */
    public static final FieldDescriptor f4938F0 = AbstractC0020i.p(83, FieldDescriptor.builder("onDeviceImageQualityAnalysisLogEvent"));

    /* renamed from: G0, reason: collision with root package name */
    public static final FieldDescriptor f4940G0 = AbstractC0020i.p(84, FieldDescriptor.builder("aggregatedOnDeviceImageQualityAnalysisLogEvent"));

    /* renamed from: H0, reason: collision with root package name */
    public static final FieldDescriptor f4942H0 = AbstractC0020i.p(88, FieldDescriptor.builder("imageQualityAnalysisOptionalModuleLogEvent"));

    /* renamed from: I0, reason: collision with root package name */
    public static final FieldDescriptor f4944I0 = AbstractC0020i.p(89, FieldDescriptor.builder("imageCaptioningOptionalModuleLogEvent"));

    /* renamed from: J0, reason: collision with root package name */
    public static final FieldDescriptor f4946J0 = AbstractC0020i.p(90, FieldDescriptor.builder("onDeviceImageCaptioningCreateLogEvent"));

    /* renamed from: K0, reason: collision with root package name */
    public static final FieldDescriptor f4948K0 = AbstractC0020i.p(91, FieldDescriptor.builder("onDeviceImageCaptioningLoadLogEvent"));

    /* renamed from: L0, reason: collision with root package name */
    public static final FieldDescriptor f4950L0 = AbstractC0020i.p(92, FieldDescriptor.builder("onDeviceImageCaptioningInferenceLogEvent"));

    /* renamed from: M0, reason: collision with root package name */
    public static final FieldDescriptor f4952M0 = AbstractC0020i.p(93, FieldDescriptor.builder("aggregatedOnDeviceImageCaptioningInferenceLogEvent"));

    /* renamed from: N0, reason: collision with root package name */
    public static final FieldDescriptor f4954N0 = FieldDescriptor.builder("onDeviceDocumentDetectionCreateLogEvent").withProperty(new G(94)).build();

    /* renamed from: O0, reason: collision with root package name */
    public static final FieldDescriptor f4956O0 = AbstractC0020i.p(95, FieldDescriptor.builder("onDeviceDocumentDetectionLoadLogEvent"));

    /* renamed from: P0, reason: collision with root package name */
    public static final FieldDescriptor f4958P0 = AbstractC0020i.p(96, FieldDescriptor.builder("onDeviceDocumentDetectionLogEvent"));

    /* renamed from: Q0, reason: collision with root package name */
    public static final FieldDescriptor f4960Q0 = AbstractC0020i.p(97, FieldDescriptor.builder("aggregatedOnDeviceDocumentDetectionLogEvent"));

    /* renamed from: R0, reason: collision with root package name */
    public static final FieldDescriptor f4962R0 = AbstractC0020i.p(98, FieldDescriptor.builder("onDeviceDocumentCroppingCreateLogEvent"));

    /* renamed from: S0, reason: collision with root package name */
    public static final FieldDescriptor f4964S0 = AbstractC0020i.p(99, FieldDescriptor.builder("onDeviceDocumentCroppingLoadLogEvent"));

    /* renamed from: T0, reason: collision with root package name */
    public static final FieldDescriptor f4966T0 = AbstractC0020i.p(100, FieldDescriptor.builder("onDeviceDocumentCroppingLogEvent"));

    /* renamed from: U0, reason: collision with root package name */
    public static final FieldDescriptor f4968U0 = AbstractC0020i.p(101, FieldDescriptor.builder("aggregatedOnDeviceDocumentCroppingLogEvent"));
    public static final FieldDescriptor V0 = AbstractC0020i.p(102, FieldDescriptor.builder("onDeviceDocumentEnhancementCreateLogEvent"));

    /* renamed from: W0, reason: collision with root package name */
    public static final FieldDescriptor f4971W0 = AbstractC0020i.p(103, FieldDescriptor.builder("onDeviceDocumentEnhancementLoadLogEvent"));

    /* renamed from: X0, reason: collision with root package name */
    public static final FieldDescriptor f4973X0 = AbstractC0020i.p(104, FieldDescriptor.builder("onDeviceDocumentEnhancementLogEvent"));

    /* renamed from: Y0, reason: collision with root package name */
    public static final FieldDescriptor f4975Y0 = AbstractC0020i.p(105, FieldDescriptor.builder("aggregatedOnDeviceDocumentEnhancementLogEvent"));

    /* renamed from: Z0, reason: collision with root package name */
    public static final FieldDescriptor f4977Z0 = AbstractC0020i.p(106, FieldDescriptor.builder("scannerAutoZoomEvent"));

    /* renamed from: a1, reason: collision with root package name */
    public static final FieldDescriptor f4980a1 = FieldDescriptor.builder("lowLightAutoExposureComputationEvent").withProperty(new G(107)).build();

    /* renamed from: b1, reason: collision with root package name */
    public static final FieldDescriptor f4983b1 = AbstractC0020i.p(108, FieldDescriptor.builder("lowLightFrameProcessEvent"));

    /* renamed from: c1, reason: collision with root package name */
    public static final FieldDescriptor f4986c1 = AbstractC0020i.p(109, FieldDescriptor.builder("lowLightSceneDetectionEvent"));

    /* renamed from: d1, reason: collision with root package name */
    public static final FieldDescriptor f4989d1 = AbstractC0020i.p(110, FieldDescriptor.builder("onDeviceStainRemovalLogEvent"));

    /* renamed from: e1, reason: collision with root package name */
    public static final FieldDescriptor f4992e1 = AbstractC0020i.p(111, FieldDescriptor.builder("aggregatedOnDeviceStainRemovalLogEvent"));

    /* renamed from: f1, reason: collision with root package name */
    public static final FieldDescriptor f4995f1 = AbstractC0020i.p(112, FieldDescriptor.builder("stainRemovalOptionalModuleLogEvent"));

    /* renamed from: g1, reason: collision with root package name */
    public static final FieldDescriptor f4998g1 = AbstractC0020i.p(113, FieldDescriptor.builder("onDeviceShadowRemovalLogEvent"));

    /* renamed from: h1, reason: collision with root package name */
    public static final FieldDescriptor f5001h1 = AbstractC0020i.p(114, FieldDescriptor.builder("aggregatedOnDeviceShadowRemovalLogEvent"));

    /* renamed from: i1, reason: collision with root package name */
    public static final FieldDescriptor f5004i1 = AbstractC0020i.p(115, FieldDescriptor.builder("shadowRemovalOptionalModuleLogEvent"));

    /* renamed from: j1, reason: collision with root package name */
    public static final FieldDescriptor f5006j1 = AbstractC0020i.p(116, FieldDescriptor.builder("onDeviceDigitalInkSegmentationLogEvent"));

    /* renamed from: k1, reason: collision with root package name */
    public static final FieldDescriptor f5009k1 = AbstractC0020i.p(117, FieldDescriptor.builder("onDeviceDocumentScannerStartLogEvent"));

    /* renamed from: l1, reason: collision with root package name */
    public static final FieldDescriptor f5012l1 = AbstractC0020i.p(118, FieldDescriptor.builder("onDeviceDocumentScannerFinishLogEvent"));

    /* renamed from: m1, reason: collision with root package name */
    public static final FieldDescriptor f5014m1 = AbstractC0020i.p(119, FieldDescriptor.builder("onDeviceDocumentScannerUiStartLogEvent"));

    /* renamed from: n1, reason: collision with root package name */
    public static final FieldDescriptor f5017n1 = FieldDescriptor.builder("onDeviceDocumentScannerUiFinishLogEvent").withProperty(new G(120)).build();

    /* renamed from: o1, reason: collision with root package name */
    public static final FieldDescriptor f5020o1 = AbstractC0020i.p(121, FieldDescriptor.builder("documentScannerUiOptionalModuleSessionStartLogEvent"));

    /* renamed from: p1, reason: collision with root package name */
    public static final FieldDescriptor f5022p1 = AbstractC0020i.p(122, FieldDescriptor.builder("documentScannerUiOptionalModuleSessionFinishLogEvent"));

    /* renamed from: q1, reason: collision with root package name */
    public static final FieldDescriptor f5024q1 = AbstractC0020i.p(123, FieldDescriptor.builder("onDeviceDocumentScannerUiCreateLogEvent"));

    /* renamed from: r1, reason: collision with root package name */
    public static final FieldDescriptor f5027r1 = AbstractC0020i.p(124, FieldDescriptor.builder("onDeviceSubjectSegmentationCreateLogEvent"));
    public static final FieldDescriptor s1 = AbstractC0020i.p(125, FieldDescriptor.builder("onDeviceSubjectSegmentationLoadLogEvent"));

    /* renamed from: t1, reason: collision with root package name */
    public static final FieldDescriptor f5032t1 = AbstractC0020i.p(126, FieldDescriptor.builder("onDeviceSubjectSegmentationInferenceLogEvent"));
    public static final FieldDescriptor u1 = AbstractC0020i.p(127, FieldDescriptor.builder("aggregatedOnDeviceSubjectSegmentationLogEvent"));
    public static final FieldDescriptor v1 = AbstractC0020i.p(128, FieldDescriptor.builder("subjectSegmentationOptionalModuleLogEvent"));

    /* renamed from: w1, reason: collision with root package name */
    public static final FieldDescriptor f5039w1 = AbstractC0020i.p(129, FieldDescriptor.builder("documentScannerUiModuleScreenViewEvent"));

    /* renamed from: x1, reason: collision with root package name */
    public static final FieldDescriptor f5042x1 = AbstractC0020i.p(130, FieldDescriptor.builder("documentScannerUiModuleScreenClickEvent"));
    public static final FieldDescriptor y1 = AbstractC0020i.p(131, FieldDescriptor.builder("documentScannerUiModuleScreenErrorEvent"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C5 c52 = (C5) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4981b, c52.f4454a);
        objectEncoderContext2.add(f4984c, c52.f4455b);
        objectEncoderContext2.add(f4987d, (Object) null);
        objectEncoderContext2.add(f4990e, c52.f4456c);
        objectEncoderContext2.add(f4993f, (Object) null);
        objectEncoderContext2.add(f4996g, (Object) null);
        objectEncoderContext2.add(f4999h, (Object) null);
        objectEncoderContext2.add(f5002i, (Object) null);
        objectEncoderContext2.add(j, (Object) null);
        objectEncoderContext2.add(f5007k, (Object) null);
        objectEncoderContext2.add(f5010l, c52.f4457d);
        objectEncoderContext2.add(f5013m, c52.f4458e);
        objectEncoderContext2.add(f5015n, (Object) null);
        objectEncoderContext2.add(f5018o, (Object) null);
        objectEncoderContext2.add(f5021p, (Object) null);
        objectEncoderContext2.add(f5023q, (Object) null);
        objectEncoderContext2.add(f5025r, (Object) null);
        objectEncoderContext2.add(f5028s, (Object) null);
        objectEncoderContext2.add(f5030t, (Object) null);
        objectEncoderContext2.add(f5033u, (Object) null);
        objectEncoderContext2.add(f5035v, (Object) null);
        objectEncoderContext2.add(f5037w, (Object) null);
        objectEncoderContext2.add(f5040x, (Object) null);
        objectEncoderContext2.add(f5043y, (Object) null);
        objectEncoderContext2.add(f5045z, (Object) null);
        objectEncoderContext2.add(f4928A, (Object) null);
        objectEncoderContext2.add(f4930B, (Object) null);
        objectEncoderContext2.add(f4931C, (Object) null);
        objectEncoderContext2.add(f4933D, (Object) null);
        objectEncoderContext2.add(f4935E, (Object) null);
        objectEncoderContext2.add(f4937F, (Object) null);
        objectEncoderContext2.add(f4939G, (Object) null);
        objectEncoderContext2.add(f4941H, (Object) null);
        objectEncoderContext2.add(f4943I, (Object) null);
        objectEncoderContext2.add(f4945J, (Object) null);
        objectEncoderContext2.add(f4947K, (Object) null);
        objectEncoderContext2.add(f4949L, (Object) null);
        objectEncoderContext2.add(f4951M, (Object) null);
        objectEncoderContext2.add(f4953N, (Object) null);
        objectEncoderContext2.add(f4955O, (Object) null);
        objectEncoderContext2.add(f4957P, (Object) null);
        objectEncoderContext2.add(f4959Q, (Object) null);
        objectEncoderContext2.add(f4961R, (Object) null);
        objectEncoderContext2.add(f4963S, (Object) null);
        objectEncoderContext2.add(f4965T, (Object) null);
        objectEncoderContext2.add(f4967U, (Object) null);
        objectEncoderContext2.add(f4969V, c52.f4459f);
        objectEncoderContext2.add(f4970W, (Object) null);
        objectEncoderContext2.add(f4972X, (Object) null);
        objectEncoderContext2.add(f4974Y, (Object) null);
        objectEncoderContext2.add(f4976Z, (Object) null);
        objectEncoderContext2.add(f4979a0, (Object) null);
        objectEncoderContext2.add(f4982b0, (Object) null);
        objectEncoderContext2.add(f4985c0, (Object) null);
        objectEncoderContext2.add(f4988d0, (Object) null);
        objectEncoderContext2.add(f4991e0, (Object) null);
        objectEncoderContext2.add(f4994f0, (Object) null);
        objectEncoderContext2.add(f4997g0, (Object) null);
        objectEncoderContext2.add(f5000h0, (Object) null);
        objectEncoderContext2.add(f5003i0, (Object) null);
        objectEncoderContext2.add(f5005j0, (Object) null);
        objectEncoderContext2.add(f5008k0, (Object) null);
        objectEncoderContext2.add(f5011l0, (Object) null);
        objectEncoderContext2.add(m0, (Object) null);
        objectEncoderContext2.add(f5016n0, (Object) null);
        objectEncoderContext2.add(f5019o0, (Object) null);
        objectEncoderContext2.add(p0, (Object) null);
        objectEncoderContext2.add(q0, (Object) null);
        objectEncoderContext2.add(f5026r0, (Object) null);
        objectEncoderContext2.add(f5029s0, (Object) null);
        objectEncoderContext2.add(f5031t0, (Object) null);
        objectEncoderContext2.add(f5034u0, (Object) null);
        objectEncoderContext2.add(f5036v0, (Object) null);
        objectEncoderContext2.add(f5038w0, (Object) null);
        objectEncoderContext2.add(f5041x0, (Object) null);
        objectEncoderContext2.add(f5044y0, (Object) null);
        objectEncoderContext2.add(f5046z0, (Object) null);
        objectEncoderContext2.add(f4929A0, (Object) null);
        objectEncoderContext2.add(B0, (Object) null);
        objectEncoderContext2.add(f4932C0, (Object) null);
        objectEncoderContext2.add(f4934D0, (Object) null);
        objectEncoderContext2.add(f4936E0, (Object) null);
        objectEncoderContext2.add(f4938F0, (Object) null);
        objectEncoderContext2.add(f4940G0, (Object) null);
        objectEncoderContext2.add(f4942H0, (Object) null);
        objectEncoderContext2.add(f4944I0, (Object) null);
        objectEncoderContext2.add(f4946J0, (Object) null);
        objectEncoderContext2.add(f4948K0, (Object) null);
        objectEncoderContext2.add(f4950L0, (Object) null);
        objectEncoderContext2.add(f4952M0, (Object) null);
        objectEncoderContext2.add(f4954N0, (Object) null);
        objectEncoderContext2.add(f4956O0, (Object) null);
        objectEncoderContext2.add(f4958P0, (Object) null);
        objectEncoderContext2.add(f4960Q0, (Object) null);
        objectEncoderContext2.add(f4962R0, (Object) null);
        objectEncoderContext2.add(f4964S0, (Object) null);
        objectEncoderContext2.add(f4966T0, (Object) null);
        objectEncoderContext2.add(f4968U0, (Object) null);
        objectEncoderContext2.add(V0, (Object) null);
        objectEncoderContext2.add(f4971W0, (Object) null);
        objectEncoderContext2.add(f4973X0, (Object) null);
        objectEncoderContext2.add(f4975Y0, (Object) null);
        objectEncoderContext2.add(f4977Z0, (Object) null);
        objectEncoderContext2.add(f4980a1, (Object) null);
        objectEncoderContext2.add(f4983b1, (Object) null);
        objectEncoderContext2.add(f4986c1, (Object) null);
        objectEncoderContext2.add(f4989d1, (Object) null);
        objectEncoderContext2.add(f4992e1, (Object) null);
        objectEncoderContext2.add(f4995f1, (Object) null);
        objectEncoderContext2.add(f4998g1, (Object) null);
        objectEncoderContext2.add(f5001h1, (Object) null);
        objectEncoderContext2.add(f5004i1, (Object) null);
        objectEncoderContext2.add(f5006j1, (Object) null);
        objectEncoderContext2.add(f5009k1, (Object) null);
        objectEncoderContext2.add(f5012l1, (Object) null);
        objectEncoderContext2.add(f5014m1, (Object) null);
        objectEncoderContext2.add(f5017n1, (Object) null);
        objectEncoderContext2.add(f5020o1, (Object) null);
        objectEncoderContext2.add(f5022p1, (Object) null);
        objectEncoderContext2.add(f5024q1, (Object) null);
        objectEncoderContext2.add(f5027r1, (Object) null);
        objectEncoderContext2.add(s1, (Object) null);
        objectEncoderContext2.add(f5032t1, (Object) null);
        objectEncoderContext2.add(u1, (Object) null);
        objectEncoderContext2.add(v1, (Object) null);
        objectEncoderContext2.add(f5039w1, (Object) null);
        objectEncoderContext2.add(f5042x1, (Object) null);
        objectEncoderContext2.add(y1, (Object) null);
    }
}
