package p234oc;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileScannerUtilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y {
    public static final Map<String, Object> a(Barcode.Email email) {
        return I.h(new Pair("address", email.getAddress()), new Pair("body", email.getBody()), new Pair("subject", email.getSubject()), new Pair(S0.f24292a, Integer.valueOf(email.getType())));
    }

    public static final Map<String, Object> b(Barcode.Phone phone) {
        return I.h(new Pair("number", phone.getNumber()), new Pair(S0.f24292a, Integer.valueOf(phone.getType())));
    }

    @NotNull
    public static final Map<String, Object> c(@NotNull Barcode barcode) {
        Map mapH;
        Map mapH2;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(barcode, "<this>");
        Barcode.CalendarEvent calendarEvent = barcode.getCalendarEvent();
        if (calendarEvent != null) {
            Pair pair = new Pair("description", calendarEvent.getDescription());
            Barcode.CalendarDateTime end = calendarEvent.getEnd();
            Pair pair2 = new Pair("end", end != null ? end.getRawValue() : null);
            Pair pair3 = new Pair("location", calendarEvent.getLocation());
            Pair pair4 = new Pair("organizer", calendarEvent.getOrganizer());
            Barcode.CalendarDateTime start = calendarEvent.getStart();
            mapH = I.h(pair, pair2, pair3, pair4, new Pair("start", start != null ? start.getRawValue() : null), new Pair("status", calendarEvent.getStatus()), new Pair("summary", calendarEvent.getSummary()));
        } else {
            mapH = null;
        }
        Pair pair5 = new Pair("calendarEvent", mapH);
        Barcode.ContactInfo contactInfo = barcode.getContactInfo();
        if (contactInfo != null) {
            List<Barcode.Address> addresses = contactInfo.getAddresses();
            Intrinsics.checkNotNullExpressionValue(addresses, "getAddresses(...)");
            List<Barcode.Address> list = addresses;
            ArrayList arrayList2 = new ArrayList(q.m(list, 10));
            for (Barcode.Address address : list) {
                Intrinsics.c(address);
                String[] addressLines = address.getAddressLines();
                Intrinsics.checkNotNullExpressionValue(addressLines, "getAddressLines(...)");
                ArrayList arrayList3 = new ArrayList(addressLines.length);
                for (String str : addressLines) {
                    arrayList3.add(str.toString());
                }
                arrayList2.add(I.h(new Pair("addressLines", arrayList3), new Pair(S0.f24292a, Integer.valueOf(address.getType()))));
            }
            Pair pair6 = new Pair("addresses", arrayList2);
            List<Barcode.Email> emails = contactInfo.getEmails();
            Intrinsics.checkNotNullExpressionValue(emails, "getEmails(...)");
            List<Barcode.Email> list2 = emails;
            ArrayList arrayList4 = new ArrayList(q.m(list2, 10));
            for (Barcode.Email email : list2) {
                Intrinsics.c(email);
                arrayList4.add(a(email));
            }
            Pair pair7 = new Pair("emails", arrayList4);
            Barcode.PersonName name = contactInfo.getName();
            Pair pair8 = new Pair(Constants.NAME, name != null ? I.h(new Pair("first", name.getFirst()), new Pair("formattedName", name.getFormattedName()), new Pair("last", name.getLast()), new Pair("middle", name.getMiddle()), new Pair("prefix", name.getPrefix()), new Pair("pronunciation", name.getPronunciation()), new Pair("suffix", name.getSuffix())) : null);
            Pair pair9 = new Pair("organization", contactInfo.getOrganization());
            List<Barcode.Phone> phones = contactInfo.getPhones();
            Intrinsics.checkNotNullExpressionValue(phones, "getPhones(...)");
            List<Barcode.Phone> list3 = phones;
            ArrayList arrayList5 = new ArrayList(q.m(list3, 10));
            for (Barcode.Phone phone : list3) {
                Intrinsics.c(phone);
                arrayList5.add(b(phone));
            }
            mapH2 = I.h(pair6, pair7, pair8, pair9, new Pair("phones", arrayList5), new Pair("title", contactInfo.getTitle()), new Pair("urls", contactInfo.getUrls()));
        } else {
            mapH2 = null;
        }
        Pair pair10 = new Pair("contactInfo", mapH2);
        Point[] cornerPoints = barcode.getCornerPoints();
        if (cornerPoints != null) {
            arrayList = new ArrayList(cornerPoints.length);
            for (Point point : cornerPoints) {
                Intrinsics.c(point);
                arrayList.add(I.h(new Pair("x", Double.valueOf(point.x)), new Pair("y", Double.valueOf(point.y))));
            }
        } else {
            arrayList = null;
        }
        Pair pair11 = new Pair("corners", arrayList);
        Pair pair12 = new Pair("displayValue", barcode.getDisplayValue());
        Barcode.DriverLicense driverLicense = barcode.getDriverLicense();
        Pair pair13 = new Pair("driverLicense", driverLicense != null ? I.h(new Pair("addressCity", driverLicense.getAddressCity()), new Pair("addressState", driverLicense.getAddressState()), new Pair("addressStreet", driverLicense.getAddressStreet()), new Pair("addressZip", driverLicense.getAddressZip()), new Pair("birthDate", driverLicense.getBirthDate()), new Pair("documentType", driverLicense.getDocumentType()), new Pair("expiryDate", driverLicense.getExpiryDate()), new Pair("firstName", driverLicense.getFirstName()), new Pair("gender", driverLicense.getGender()), new Pair("issueDate", driverLicense.getIssueDate()), new Pair("issuingCountry", driverLicense.getIssuingCountry()), new Pair("lastName", driverLicense.getLastName()), new Pair("licenseNumber", driverLicense.getLicenseNumber()), new Pair("middleName", driverLicense.getMiddleName())) : null);
        Barcode.Email email2 = barcode.getEmail();
        Pair pair14 = new Pair("email", email2 != null ? a(email2) : null);
        Pair pair15 = new Pair("format", Integer.valueOf(barcode.getFormat()));
        Barcode.GeoPoint geoPoint = barcode.getGeoPoint();
        Pair pair16 = new Pair("geoPoint", geoPoint != null ? I.h(new Pair("latitude", Double.valueOf(geoPoint.getLat())), new Pair("longitude", Double.valueOf(geoPoint.getLng()))) : null);
        Barcode.Phone phone2 = barcode.getPhone();
        Pair pair17 = new Pair("phone", phone2 != null ? b(phone2) : null);
        Pair pair18 = new Pair("rawBytes", barcode.getRawBytes());
        Pair pair19 = new Pair("rawValue", barcode.getRawValue());
        Rect boundingBox = barcode.getBoundingBox();
        Pair pair20 = new Pair("size", boundingBox != null ? (boundingBox.left > boundingBox.right || boundingBox.top > boundingBox.bottom) ? I.f() : I.h(new Pair("width", Double.valueOf(boundingBox.width())), new Pair("height", Double.valueOf(boundingBox.height()))) : null);
        Barcode.Sms sms = barcode.getSms();
        Pair pair21 = new Pair("sms", sms != null ? I.h(new Pair("message", sms.getMessage()), new Pair("phoneNumber", sms.getPhoneNumber())) : null);
        Pair pair22 = new Pair(S0.f24292a, Integer.valueOf(barcode.getValueType()));
        Barcode.UrlBookmark url = barcode.getUrl();
        Pair pair23 = new Pair("url", url != null ? I.h(new Pair("title", url.getTitle()), new Pair("url", url.getUrl())) : null);
        Barcode.WiFi wifi = barcode.getWifi();
        return I.h(pair5, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, new Pair("wifi", wifi != null ? I.h(new Pair("encryptionType", Integer.valueOf(wifi.getEncryptionType())), new Pair("password", wifi.getPassword()), new Pair("ssid", wifi.getSsid())) : null));
    }
}
