package E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends C.c {

    /* renamed from: a, reason: collision with root package name */
    public final int f774a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final b f775b = b.IMAGE_FORMAT;

    @Override // C.c
    public final b a() {
        return this.f775b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ImageFormatFeature(imageCaptureOutputFormat=");
        int i6 = this.f774a;
        if (i6 != 0) {
            if (i6 != 1) {
                str = "UNDEFINED(" + i6 + ')';
            } else {
                str = "JPEG_R";
            }
        } else {
            str = "JPEG";
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
