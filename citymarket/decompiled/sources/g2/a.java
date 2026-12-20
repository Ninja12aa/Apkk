package g2;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Double f28016a;

    /* renamed from: b, reason: collision with root package name */
    private Double f28017b;

    /* renamed from: c, reason: collision with root package name */
    private Double f28018c;

    public a(Double d10, Double d11, Double d12) {
        this.f28016a = d10;
        this.f28017b = d11;
        this.f28018c = d12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        sb2.append("");
        sb2.append(this.f28016a);
        sb2.append(",");
        sb2.append(this.f28017b);
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(sb3);
        if (this.f28018c != null) {
            str = "," + this.f28018c;
        }
        sb4.append(str);
        return sb4.toString() + " ";
    }

    public a(String str) {
        String[] split = str.split("(?<!\\\\),");
        this.f28016a = Double.valueOf(Double.parseDouble(split[0]));
        this.f28017b = Double.valueOf(Double.parseDouble(split[1]));
        this.f28018c = split.length > 2 ? Double.valueOf(Double.parseDouble(split[2])) : null;
    }
}
