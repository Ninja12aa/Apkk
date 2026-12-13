package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final float f1685a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1686b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1687c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1688d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1689e;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f1685a = Float.NaN;
        this.f1686b = Float.NaN;
        this.f1687c = Float.NaN;
        this.f1688d = Float.NaN;
        this.f1689e = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f1787i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f1689e);
                this.f1689e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f1688d = obtainStyledAttributes.getDimension(index, this.f1688d);
            } else if (index == 2) {
                this.f1686b = obtainStyledAttributes.getDimension(index, this.f1686b);
            } else if (index == 3) {
                this.f1687c = obtainStyledAttributes.getDimension(index, this.f1687c);
            } else if (index == 4) {
                this.f1685a = obtainStyledAttributes.getDimension(index, this.f1685a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }
}
