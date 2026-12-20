package ha;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f28743a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final f f28744b;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        f28744b = new f("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + (PolyshapeWriter.KEY_ARG_START + "(\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)" + PolyshapeWriter.KEY_ARG_END) + ")[pP][+-]?(\\p{Digit}+)" + PolyshapeWriter.KEY_ARG_END) + ")[fFdD]?))[\\x00-\\x20]*");
    }

    private g() {
    }
}
