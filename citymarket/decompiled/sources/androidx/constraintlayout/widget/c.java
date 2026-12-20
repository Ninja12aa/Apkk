package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.medallia.digital.mobilesdk.o2;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f2311a;

    /* renamed from: b, reason: collision with root package name */
    d f2312b;

    /* renamed from: c, reason: collision with root package name */
    int f2313c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f2314d = -1;

    /* renamed from: e, reason: collision with root package name */
    private SparseArray f2315e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    private SparseArray f2316f = new SparseArray();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2317a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f2318b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f2319c;

        /* renamed from: d, reason: collision with root package name */
        d f2320d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f2319c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), g.f2503q4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == g.f2509r4) {
                    this.f2317a = obtainStyledAttributes.getResourceId(index, this.f2317a);
                } else if (index == g.f2515s4) {
                    this.f2319c = obtainStyledAttributes.getResourceId(index, this.f2319c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2319c);
                    context.getResources().getResourceName(this.f2319c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f2320d = dVar;
                        dVar.f(context, this.f2319c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2318b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f2318b.size(); i10++) {
                if (((b) this.f2318b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        float f2321a;

        /* renamed from: b, reason: collision with root package name */
        float f2322b;

        /* renamed from: c, reason: collision with root package name */
        float f2323c;

        /* renamed from: d, reason: collision with root package name */
        float f2324d;

        /* renamed from: e, reason: collision with root package name */
        int f2325e;

        /* renamed from: f, reason: collision with root package name */
        d f2326f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f2321a = Float.NaN;
            this.f2322b = Float.NaN;
            this.f2323c = Float.NaN;
            this.f2324d = Float.NaN;
            this.f2325e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), g.M4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == g.N4) {
                    this.f2325e = obtainStyledAttributes.getResourceId(index, this.f2325e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2325e);
                    context.getResources().getResourceName(this.f2325e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f2326f = dVar;
                        dVar.f(context, this.f2325e);
                    }
                } else if (index == g.O4) {
                    this.f2324d = obtainStyledAttributes.getDimension(index, this.f2324d);
                } else if (index == g.P4) {
                    this.f2322b = obtainStyledAttributes.getDimension(index, this.f2322b);
                } else if (index == g.Q4) {
                    this.f2323c = obtainStyledAttributes.getDimension(index, this.f2323c);
                } else if (index == g.R4) {
                    this.f2321a = obtainStyledAttributes.getDimension(index, this.f2321a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f2321a) && f10 < this.f2321a) {
                return false;
            }
            if (!Float.isNaN(this.f2322b) && f11 < this.f2322b) {
                return false;
            }
            if (Float.isNaN(this.f2323c) || f10 <= this.f2323c) {
                return Float.isNaN(this.f2324d) || f11 <= this.f2324d;
            }
            return false;
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f2311a = constraintLayout;
        a(context, i10);
    }

    private void a(Context context, int i10) {
        char c10;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    if (c10 != 0 && c10 != 1) {
                        if (c10 == 2) {
                            aVar = new a(context, xml);
                            this.f2315e.put(aVar.f2317a, aVar);
                        } else if (c10 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (c10 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if ("id".equals(xmlPullParser.getAttributeName(i10))) {
                String attributeValue = xmlPullParser.getAttributeValue(i10);
                int identifier = attributeValue.contains(o2.f23978c) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.m(context, xmlPullParser);
                this.f2316f.put(identifier, dVar);
                return;
            }
        }
    }

    public void c(e eVar) {
    }

    public void d(int i10, float f10, float f11) {
        int b10;
        int i11 = this.f2313c;
        if (i11 == i10) {
            a aVar = (a) (i10 == -1 ? this.f2315e.valueAt(0) : this.f2315e.get(i11));
            int i12 = this.f2314d;
            if ((i12 == -1 || !((b) aVar.f2318b.get(i12)).a(f10, f11)) && this.f2314d != (b10 = aVar.b(f10, f11))) {
                d dVar = b10 == -1 ? this.f2312b : ((b) aVar.f2318b.get(b10)).f2326f;
                if (b10 != -1) {
                    int i13 = ((b) aVar.f2318b.get(b10)).f2325e;
                }
                if (dVar == null) {
                    return;
                }
                this.f2314d = b10;
                dVar.c(this.f2311a);
                return;
            }
            return;
        }
        this.f2313c = i10;
        a aVar2 = (a) this.f2315e.get(i10);
        int b11 = aVar2.b(f10, f11);
        d dVar2 = b11 == -1 ? aVar2.f2320d : ((b) aVar2.f2318b.get(b11)).f2326f;
        if (b11 != -1) {
            int i14 = ((b) aVar2.f2318b.get(b11)).f2325e;
        }
        if (dVar2 != null) {
            this.f2314d = b11;
            dVar2.c(this.f2311a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
    }
}
