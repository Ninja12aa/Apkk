package org.apache.tika.mime;

import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.detect.Detector;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public class ProbabilisticMimeDetectionSelector implements Detector {
    private static final float DEFAULT_EXTENSION_TRUST = 0.8f;
    private static final float DEFAULT_MAGIC_TRUST = 0.9f;
    private static final float DEFAULT_META_TRUST = 0.8f;
    private static final long serialVersionUID = 224589862960269260L;
    private final float changeRate;
    private float extension_neg;
    private float extension_trust;
    private float magic_neg;
    private float magic_trust;
    private float meta_neg;
    private float meta_trust;
    private final MimeTypes mimeTypes;
    private float priorExtensionFileType;
    private float priorMagicFileType;
    private float priorMetaFileType;
    private final MediaType rootMediaType;
    private float threshold;

    public static class Builder {
        private float extension_neg;
        private float extension_trust;
        private float magic_neg;
        private float magic_trust;
        private float meta_neg;
        private float meta_trust;
        private float priorExtensionFileType;
        private float priorMagicFileType;
        private float priorMetaFileType;
        private float threshold;

        public ProbabilisticMimeDetectionSelector build2() {
            return new ProbabilisticMimeDetectionSelector(this);
        }

        public synchronized Builder extension_neg(float f9) {
            this.extension_neg = f9;
            return this;
        }

        public synchronized Builder extension_trust(float f9) {
            this.extension_trust = f9;
            return this;
        }

        public synchronized Builder magic_neg(float f9) {
            this.magic_neg = f9;
            return this;
        }

        public synchronized Builder magic_trust(float f9) {
            this.magic_trust = f9;
            return this;
        }

        public synchronized Builder meta_neg(float f9) {
            this.meta_neg = f9;
            return this;
        }

        public synchronized Builder meta_trust(float f9) {
            this.meta_trust = f9;
            return this;
        }

        public synchronized Builder priorExtensionFileType(float f9) {
            this.priorExtensionFileType = f9;
            return this;
        }

        public synchronized Builder priorMagicFileType(float f9) {
            this.priorMagicFileType = f9;
            return this;
        }

        public synchronized Builder priorMetaFileType(float f9) {
            this.priorMetaFileType = f9;
            return this;
        }

        public synchronized Builder threshold(float f9) {
            this.threshold = f9;
            return this;
        }
    }

    public ProbabilisticMimeDetectionSelector() {
        this(MimeTypes.getDefaultMimeTypes(), null);
    }

    private MediaType applyProbilities(List<MimeType> list, MimeType mimeType, MimeType mimeType2) {
        MediaType mediaType;
        float[] fArr;
        List<MimeType> list2 = list;
        MimeType mimeType3 = mimeType;
        MediaType type = mimeType3 == null ? null : mimeType3.getType();
        MediaType type2 = mimeType2 != null ? mimeType2.getType() : null;
        int size = list2.size();
        float f9 = this.magic_trust;
        float f10 = this.magic_neg;
        float f11 = this.extension_trust;
        float f12 = this.extension_neg;
        float f13 = this.meta_trust;
        float f14 = this.meta_neg;
        if (type == null || type.compareTo(this.rootMediaType) == 0) {
            f11 = 1.0f;
            f12 = 1.0f;
        }
        if (type2 == null || type2.compareTo(this.rootMediaType) == 0) {
            f13 = 1.0f;
            f14 = 1.0f;
        }
        MediaType mediaType2 = this.rootMediaType;
        float f15 = -1.0f;
        if (!list2.isEmpty()) {
            int i9 = 0;
            MediaType mediaType3 = type2;
            while (i9 < size) {
                MediaType type3 = list2.get(i9).getType();
                int i10 = size;
                MediaTypeRegistry mediaTypeRegistry = this.mimeTypes.getMediaTypeRegistry();
                float f16 = f9;
                if (type3 == null || !type3.equals(this.rootMediaType)) {
                    if (type != null) {
                        if (type.equals(type3) || mediaTypeRegistry.isSpecializationOf(type, type3)) {
                            list2.set(i9, mimeType3);
                        } else if (mediaTypeRegistry.isSpecializationOf(type3, type)) {
                            type = type3;
                        }
                    }
                    if (mediaType3 != null) {
                        if (mediaType3.equals(type3) || mediaTypeRegistry.isSpecializationOf(mediaType3, type3)) {
                            list2.set(i9, mimeType2);
                        } else if (mediaTypeRegistry.isSpecializationOf(type3, mediaType3)) {
                            mediaType3 = type3;
                        }
                    }
                    f9 = f16;
                    mediaType = mediaType3;
                } else {
                    f9 = 1.0f;
                    f10 = 1.0f;
                    mediaType = mediaType3;
                }
                float[] fArr2 = new float[3];
                float[] fArr3 = new float[3];
                float[] fArr4 = new float[3];
                MediaType type4 = list2.get(i9).getType();
                if (i9 > 0) {
                    float f17 = this.changeRate;
                    f10 = (f17 + 1.0f) * f10;
                    f9 = (1.0f - f17) * f9;
                }
                if (type4 == null || f9 == 1.0f) {
                    fArr2[0] = 0.1f;
                } else {
                    fArr3[0] = f9;
                    fArr4[0] = f10;
                    if (mediaType == null || f13 == 1.0f) {
                        fArr3[1] = 1.0f;
                        fArr4[1] = 1.0f;
                    } else if (type4.equals(mediaType)) {
                        fArr3[1] = f13;
                        fArr4[1] = f14;
                    } else {
                        fArr3[1] = 1.0f - f13;
                        fArr4[1] = 1.0f - f14;
                    }
                    if (type == null || f11 == 1.0f) {
                        fArr3[2] = 1.0f;
                        fArr4[2] = 1.0f;
                    } else if (type4.equals(type)) {
                        fArr3[2] = f11;
                        fArr4[2] = f12;
                    } else {
                        fArr3[2] = 1.0f - f11;
                        fArr4[2] = 1.0f - f12;
                    }
                }
                float[] fArr5 = new float[3];
                float[] fArr6 = new float[3];
                if (mimeType2 == null || f13 == 1.0f) {
                    fArr2[1] = 0.1f;
                } else {
                    fArr5[1] = f13;
                    fArr6[1] = f14;
                    if (type4 == null || f9 == 1.0f) {
                        fArr5[0] = 1.0f;
                        fArr6[0] = 1.0f;
                    } else if (mediaType.equals(type4)) {
                        fArr5[0] = f9;
                        fArr6[0] = f10;
                    } else {
                        fArr5[0] = 1.0f - f9;
                        fArr6[0] = 1.0f - f10;
                    }
                    if (type == null || f11 == 1.0f) {
                        fArr5[2] = 1.0f;
                        fArr6[2] = 1.0f;
                    } else if (mediaType.equals(type)) {
                        fArr5[2] = f11;
                        fArr6[2] = f12;
                    } else {
                        fArr5[2] = 1.0f - f11;
                        fArr6[2] = 1.0f - f12;
                    }
                }
                float[] fArr7 = new float[3];
                float[] fArr8 = new float[3];
                if (type == null || f11 == 1.0f) {
                    fArr2[2] = 0.1f;
                } else {
                    fArr7[2] = f11;
                    fArr8[2] = f12;
                    if (type4 == null || f9 == 1.0f) {
                        fArr7[0] = 1.0f;
                        fArr8[0] = 1.0f;
                    } else if (type4.equals(type)) {
                        fArr7[0] = f9;
                        fArr8[0] = f10;
                    } else {
                        fArr7[0] = 1.0f - f9;
                        fArr8[0] = 1.0f - f10;
                    }
                    if (mediaType == null || f13 == 1.0f) {
                        fArr7[1] = 1.0f;
                        fArr8[1] = 1.0f;
                    } else if (mediaType.equals(type)) {
                        fArr7[1] = f13;
                        fArr8[1] = f14;
                    } else {
                        fArr7[1] = 1.0f - f13;
                        fArr8[1] = 1.0f - f14;
                    }
                }
                float f18 = this.priorMagicFileType;
                float f19 = 1.0f - f18;
                if (fArr2[0] == 0.0f) {
                    float f20 = f18;
                    fArr = fArr8;
                    for (int i11 = 0; i11 < 3; i11++) {
                        float f21 = fArr3[i11];
                        f20 *= f21;
                        if (f21 != 1.0f) {
                            f19 *= fArr4[i11];
                        }
                    }
                    fArr2[0] = f20 / (f20 + f19);
                } else {
                    fArr = fArr8;
                }
                float f22 = fArr2[0];
                if (f15 < f22) {
                    f15 = f22;
                    mediaType2 = type4;
                }
                float f23 = this.priorMetaFileType;
                float f24 = 1.0f - f23;
                if (fArr2[1] == 0.0f) {
                    float f25 = f23;
                    for (int i12 = 0; i12 < 3; i12++) {
                        float f26 = fArr5[i12];
                        f25 *= f26;
                        if (f26 != 1.0f) {
                            f24 *= fArr6[i12];
                        }
                    }
                    fArr2[1] = f25 / (f25 + f24);
                }
                float f27 = fArr2[1];
                if (f15 < f27) {
                    f15 = f27;
                    mediaType2 = mediaType;
                }
                float f28 = this.priorExtensionFileType;
                float f29 = 1.0f - f28;
                if (fArr2[2] == 0.0f) {
                    float f30 = f28;
                    for (int i13 = 0; i13 < 3; i13++) {
                        float f31 = fArr7[i13];
                        f30 *= f31;
                        if (f31 != 1.0f) {
                            f29 *= fArr[i13];
                        }
                    }
                    fArr2[2] = f30 / (f30 + f29);
                }
                float f32 = fArr2[2];
                if (f15 < f32) {
                    f15 = f32;
                    mediaType2 = type;
                }
                i9++;
                list2 = list;
                mimeType3 = mimeType;
                size = i10;
                mediaType3 = mediaType;
            }
        }
        return f15 < this.threshold ? this.rootMediaType : mediaType2;
    }

    private void initializeDefaultProbabilityParameters() {
        this.priorMagicFileType = 0.5f;
        this.priorExtensionFileType = 0.5f;
        this.priorMetaFileType = 0.5f;
        this.magic_trust = DEFAULT_MAGIC_TRUST;
        this.extension_trust = 0.8f;
        this.meta_trust = 0.8f;
        this.magic_neg = 0.100000024f;
        this.extension_neg = 0.19999999f;
        this.meta_neg = 0.19999999f;
        this.threshold = 0.5001f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // org.apache.tika.detect.Detector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaType detect(InputStream inputStream, Metadata metadata) {
        MimeType mimeType;
        int lastIndexOf;
        String str;
        ArrayList arrayList = new ArrayList();
        if (inputStream != null) {
            inputStream.mark(this.mimeTypes.getMinLength());
            try {
                arrayList.addAll(this.mimeTypes.getMimeType(this.mimeTypes.readMagicHeader(inputStream)));
            } finally {
                inputStream.reset();
            }
        }
        String str2 = metadata.get(TikaCoreProperties.RESOURCE_NAME_KEY);
        MimeType mimeType2 = null;
        if (str2 != null) {
            try {
                String path = new URI(str2).getPath();
                str2 = (path == null || (lastIndexOf = path.lastIndexOf(47) + 1) >= path.length()) ? null : path.substring(lastIndexOf);
            } catch (URISyntaxException unused) {
            }
            if (str2 != null) {
                mimeType = this.mimeTypes.getMimeType(str2);
                str = metadata.get(HttpHeaders.CONTENT_TYPE);
                if (str != null) {
                    try {
                        mimeType2 = this.mimeTypes.forName(str);
                    } catch (MimeTypeException unused2) {
                    }
                }
                return applyProbilities(arrayList, mimeType, mimeType2);
            }
        }
        mimeType = null;
        str = metadata.get(HttpHeaders.CONTENT_TYPE);
        if (str != null) {
        }
        return applyProbilities(arrayList, mimeType, mimeType2);
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.mimeTypes.getMediaTypeRegistry();
    }

    public ProbabilisticMimeDetectionSelector(Builder builder) {
        this(MimeTypes.getDefaultMimeTypes(), builder);
    }

    public ProbabilisticMimeDetectionSelector(MimeTypes mimeTypes) {
        this(mimeTypes, null);
    }

    public ProbabilisticMimeDetectionSelector(MimeTypes mimeTypes, Builder builder) {
        this.mimeTypes = mimeTypes;
        this.rootMediaType = MediaType.OCTET_STREAM;
        initializeDefaultProbabilityParameters();
        this.changeRate = 0.1f;
        if (builder != null) {
            this.priorMagicFileType = builder.priorMagicFileType == 0.0f ? this.priorMagicFileType : builder.priorMagicFileType;
            this.priorExtensionFileType = builder.priorExtensionFileType == 0.0f ? this.priorExtensionFileType : builder.priorExtensionFileType;
            this.priorMetaFileType = builder.priorMetaFileType == 0.0f ? this.priorMetaFileType : builder.priorMetaFileType;
            this.magic_trust = builder.magic_trust == 0.0f ? this.magic_trust : builder.extension_neg;
            this.extension_trust = builder.extension_trust == 0.0f ? this.extension_trust : builder.extension_trust;
            this.meta_trust = builder.meta_trust == 0.0f ? this.meta_trust : builder.meta_trust;
            this.magic_neg = builder.magic_neg == 0.0f ? this.magic_neg : builder.magic_neg;
            this.extension_neg = builder.extension_neg == 0.0f ? this.extension_neg : builder.extension_neg;
            this.meta_neg = builder.meta_neg == 0.0f ? this.meta_neg : builder.meta_neg;
            this.threshold = builder.threshold == 0.0f ? this.threshold : builder.threshold;
        }
    }
}
