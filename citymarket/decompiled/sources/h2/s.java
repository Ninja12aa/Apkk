package h2;

import com.google.maps.android.data.kml.KmlPolygon;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.text.ParseException;
import java.util.Locale;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContextFactory;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.io.ShapeReader;
import org.locationtech.spatial4j.io.ShapeWriter;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.jts.JtsShapeFactory;

/* loaded from: classes.dex */
public final class s implements Serializable, s6.i {

    /* renamed from: g, reason: collision with root package name */
    private static String f28528g = "GEOMETRYCOLLECTION EMPTY";

    /* renamed from: h, reason: collision with root package name */
    private static String f28529h = "LINESTRING( 0 0,0 1)";

    /* renamed from: i, reason: collision with root package name */
    private static String f28530i = "POLYGON((0 0, 0 1, 1 0,0 0))";

    /* renamed from: j, reason: collision with root package name */
    private static String f28531j = "GEOMETRYCOLLECTION ()";

    /* renamed from: a, reason: collision with root package name */
    private Shape f28532a;

    /* renamed from: b, reason: collision with root package name */
    private String f28533b;

    /* renamed from: c, reason: collision with root package name */
    private int f28534c;

    /* renamed from: d, reason: collision with root package name */
    private int f28535d;

    /* renamed from: e, reason: collision with root package name */
    private SpatialContext f28536e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f28537f;

    public s() {
        this(f28528g);
    }

    public static boolean g(s sVar) {
        return sVar.f() == null || sVar.j().equals("");
    }

    @Override // s6.i
    public Object GetJSONObject() {
        return i();
    }

    public void a(String str) {
        this.f28534c = 0;
        this.f28533b = "";
        if (!str.contains("type")) {
            b(str);
            return;
        }
        if (str.contains(KmlPolygon.GEOMETRY_TYPE)) {
            this.f28537f = true;
            e();
        }
        h(this.f28536e.getFormats().getGeoJsonReader(), str);
    }

    public void b(String str) {
        String str2;
        this.f28534c = 0;
        this.f28533b = "";
        if (str.contains(";")) {
            String[] split = str.split(";", 2);
            String str3 = split[0];
            str2 = split[1];
            this.f28535d = str3.contains("=") ? Integer.parseInt(str3.split("=", 2)[1]) : 4326;
        } else {
            str2 = str.isEmpty() ? f28528g : str;
        }
        if (str2.contains("POLYGON")) {
            this.f28537f = true;
            e();
        }
        h(this.f28536e.getFormats().getWktReader(), str2);
        if (this.f28534c == 0 || !str.contains(",")) {
            return;
        }
        String[] split2 = str.split(",", 2);
        double parseDouble = Double.parseDouble(split2[0].trim());
        double parseDouble2 = Double.parseDouble(split2[1].trim());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("POINT(");
        Locale locale = Locale.ROOT;
        sb2.append(String.format(locale, "%.8f", Double.valueOf(parseDouble2)));
        sb2.append(" ");
        sb2.append(String.format(locale, "%.8f", Double.valueOf(parseDouble)));
        sb2.append(")");
        h(this.f28536e.getFormats().getWktReader(), sb2.toString());
    }

    public Double c() {
        Shape shape = this.f28532a;
        return Double.valueOf((shape == null || !(shape instanceof Point)) ? 0.0d : ((Point) shape).getY());
    }

    public Double d() {
        Shape shape = this.f28532a;
        return Double.valueOf((shape == null || !(shape instanceof Point)) ? 0.0d : ((Point) shape).getX());
    }

    public void e() {
        JtsSpatialContextFactory jtsSpatialContextFactory = new JtsSpatialContextFactory();
        jtsSpatialContextFactory.shapeFactoryClass = JtsShapeFactory.class;
        jtsSpatialContextFactory.geo = false;
        this.f28536e = jtsSpatialContextFactory.newSpatialContext();
    }

    public Shape f() {
        return this.f28532a;
    }

    @Override // s6.i
    public boolean fromJSonString(String str) {
        b(str);
        return this.f28534c == 0;
    }

    public int h(ShapeReader shapeReader, String str) {
        this.f28534c = 0;
        try {
            this.f28532a = shapeReader.read(str);
        } catch (IOException | ParseException | InvalidShapeException e10) {
            this.f28532a = null;
            this.f28534c = 1;
            this.f28533b = e10.toString();
        }
        return this.f28534c;
    }

    public String i() {
        return j();
    }

    public String j() {
        return k("");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r0.equals(h2.s.f28530i) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String k(String str) {
        String str2;
        ShapeWriter wktWriter = this.f28536e.getFormats().getWktWriter();
        StringWriter stringWriter = new StringWriter();
        try {
            Shape shape = this.f28532a;
            if (shape != null) {
                wktWriter.write(stringWriter, shape);
                str2 = stringWriter.toString();
                if (!str2.equals(f28528g)) {
                    if (!str2.equals(f28531j)) {
                        if (!str2.equals(f28529h)) {
                        }
                    }
                }
            }
            str2 = str;
            stringWriter.close();
            return str2;
        } catch (IOException unused) {
            return str;
        }
    }

    public String toString() {
        return j();
    }

    public s(String str) {
        this(str, "wkt");
    }

    public s(String str, String str2) {
        this.f28537f = false;
        this.f28536e = SpatialContext.GEO;
        if (str2.equals("wkt")) {
            b(str);
        } else {
            a(str);
        }
    }
}
