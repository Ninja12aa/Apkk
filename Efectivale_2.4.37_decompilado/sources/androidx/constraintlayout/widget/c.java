package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f2199a;

    /* renamed from: b, reason: collision with root package name */
    int f2200b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f2201c = -1;

    /* renamed from: d, reason: collision with root package name */
    private SparseArray f2202d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    private SparseArray f2203e = new SparseArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2204a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f2205b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f2206c;

        /* renamed from: d, reason: collision with root package name */
        d f2207d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f2206c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.g7) {
                    this.f2204a = obtainStyledAttributes.getResourceId(index, this.f2204a);
                } else if (index == h.h7) {
                    this.f2206c = obtainStyledAttributes.getResourceId(index, this.f2206c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2206c);
                    context.getResources().getResourceName(this.f2206c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f2207d = dVar;
                        dVar.e(context, this.f2206c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2205b.add(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        float f2208a;

        /* renamed from: b, reason: collision with root package name */
        float f2209b;

        /* renamed from: c, reason: collision with root package name */
        float f2210c;

        /* renamed from: d, reason: collision with root package name */
        float f2211d;

        /* renamed from: e, reason: collision with root package name */
        int f2212e;

        /* renamed from: f, reason: collision with root package name */
        d f2213f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f2208a = Float.NaN;
            this.f2209b = Float.NaN;
            this.f2210c = Float.NaN;
            this.f2211d = Float.NaN;
            this.f2212e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.D7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.E7) {
                    this.f2212e = obtainStyledAttributes.getResourceId(index, this.f2212e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2212e);
                    context.getResources().getResourceName(this.f2212e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f2213f = dVar;
                        dVar.e(context, this.f2212e);
                    }
                } else if (index == h.F7) {
                    this.f2211d = obtainStyledAttributes.getDimension(index, this.f2211d);
                } else if (index == h.G7) {
                    this.f2209b = obtainStyledAttributes.getDimension(index, this.f2209b);
                } else if (index == h.H7) {
                    this.f2210c = obtainStyledAttributes.getDimension(index, this.f2210c);
                } else if (index == h.I7) {
                    this.f2208a = obtainStyledAttributes.getDimension(index, this.f2208a);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f2199a = constraintLayout;
        a(context, i6);
    }

    private void a(Context context, int i6) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    b(context, xml);
                                    break;
                                } else {
                                    break;
                                }
                            case 80204913:
                                if (name.equals("State")) {
                                    aVar = new a(context, xml);
                                    this.f2202d.put(aVar.f2204a, aVar);
                                    break;
                                } else {
                                    break;
                                }
                            case 1382829617:
                                str = "StateSet";
                                break;
                            case 1657696882:
                                str = "layoutDescription";
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    b bVar = new b(context, xml);
                                    if (aVar != null) {
                                        aVar.a(bVar);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                        }
                        name.equals(str);
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        int i6;
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            String attributeName = xmlPullParser.getAttributeName(i7);
            String attributeValue = xmlPullParser.getAttributeValue(i7);
            if (attributeName != null && attributeValue != null && OSOutcomeConstants.OUTCOME_ID.equals(attributeName)) {
                if (attributeValue.contains("/")) {
                    i6 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), OSOutcomeConstants.OUTCOME_ID, context.getPackageName());
                } else {
                    i6 = -1;
                }
                if (i6 == -1) {
                    if (attributeValue.length() > 1) {
                        i6 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.l(context, xmlPullParser);
                this.f2203e.put(i6, dVar);
                return;
            }
        }
    }

    public void c(e eVar) {
    }
}
