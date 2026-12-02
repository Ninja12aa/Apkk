package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Shader f2703a;

    /* renamed from: b, reason: collision with root package name */
    private final ColorStateList f2704b;

    /* renamed from: c, reason: collision with root package name */
    private int f2705c;

    private d(Shader shader, ColorStateList colorStateList, int i6) {
        this.f2703a = shader;
        this.f2704b = colorStateList;
        this.f2705c = i6;
    }

    private static d a(Resources resources, int i6, Resources.Theme theme) {
        int next;
        XmlResourceParser xml = resources.getXml(i6);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xml.getName();
            name.getClass();
            if (!name.equals("gradient")) {
                if (name.equals("selector")) {
                    return c(c.b(resources, xml, asAttributeSet, theme));
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
            }
            return d(e.b(resources, xml, asAttributeSet, theme));
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d b(int i6) {
        return new d(null, null, i6);
    }

    static d c(ColorStateList colorStateList) {
        return new d(null, colorStateList, colorStateList.getDefaultColor());
    }

    static d d(Shader shader) {
        return new d(shader, null, 0);
    }

    public static d g(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, i6, theme);
        } catch (Exception e6) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e6);
            return null;
        }
    }

    public int e() {
        return this.f2705c;
    }

    public Shader f() {
        return this.f2703a;
    }

    public boolean h() {
        if (this.f2703a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        ColorStateList colorStateList;
        if (this.f2703a == null && (colorStateList = this.f2704b) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public boolean j(int[] iArr) {
        if (i()) {
            ColorStateList colorStateList = this.f2704b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f2705c) {
                this.f2705c = colorForState;
                return true;
            }
            return false;
        }
        return false;
    }

    public void k(int i6) {
        this.f2705c = i6;
    }

    public boolean l() {
        if (!h() && this.f2705c == 0) {
            return false;
        }
        return true;
    }
}
