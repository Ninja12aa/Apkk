package S3;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3047a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3048b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3049c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3050d;

    public c(String str, String str2, String str3, boolean z2) {
        this.f3047a = str;
        this.f3048b = str2;
        this.f3049c = str3;
        this.f3050d = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f3047a.equals(cVar.f3047a) && this.f3048b.equals(cVar.f3048b) && this.f3049c.equals(cVar.f3049c) && this.f3050d == cVar.f3050d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f3047a.hashCode() ^ 1000003) * 1000003) ^ this.f3048b.hashCode()) * 1000003) ^ this.f3049c.hashCode()) * 1000003) ^ (true != this.f3050d ? 1237 : 1231);
    }

    public final String toString() {
        return "VkpTextRecognizerOptions{configLabel=" + this.f3047a + ", modelDir=" + this.f3048b + ", languageHint=" + this.f3049c + ", enableLowLatencyInBackground=" + this.f3050d + "}";
    }
}
