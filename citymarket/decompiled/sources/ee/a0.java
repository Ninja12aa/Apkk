package ee;

import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes3.dex */
class a0 implements y {

    /* renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f27407a;

    public a0() {
        XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
        this.f27407a = newInstance;
        newInstance.setNamespaceAware(true);
    }

    @Override // ee.y
    public g a(InputStream inputStream) {
        XmlPullParser newPullParser = this.f27407a.newPullParser();
        if (inputStream != null) {
            newPullParser.setInput(inputStream, null);
        }
        return new b0(newPullParser);
    }
}
